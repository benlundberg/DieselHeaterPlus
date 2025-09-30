package com.app.dieselheaterplus.features.dieselheater.add.ui

import app.cash.turbine.test
import com.app.dieselheaterplus.MainCoroutineRule
import com.app.dieselheaterplus.features.dieselheater.add.ui.error.AddHeaterUiExceptionHandler
import com.app.dieselheaterplus.features.dieselheater.add.ui.model.AddHeaterEvent
import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterRepository
import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterItem
import com.app.dieselheaterplus.shared.domain.CountryRepository
import com.app.dieselheaterplus.shared.domain.model.CountryItem
import com.app.dieselheaterplus.shared.domain.usecase.ValidatePhoneNumberUseCase
import com.app.dieselheaterplus.shared.ui.mapper.asUiModel
import com.app.dieselheaterplus.shared.ui.model.BaseEvent
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.Mock
import org.mockito.kotlin.whenever
import org.mockito.Mockito.verify
import org.mockito.junit.MockitoJUnitRunner
import org.mockito.kotlin.any
import org.mockito.kotlin.eq
import org.mockito.kotlin.never
import java.util.Locale

@ExperimentalCoroutinesApi
@RunWith(MockitoJUnitRunner::class)
class AddHeaterViewModelTest {

    @get:Rule
    val mainCoroutineRule = MainCoroutineRule()

    @Mock
    private lateinit var mockDieselHeaterRepository: DieselHeaterRepository

    @Mock
    private lateinit var mockValidatePhoneNumberUseCase: ValidatePhoneNumberUseCase

    @Mock
    private lateinit var mockAddHeaterUiExceptionHandler: AddHeaterUiExceptionHandler

    @Mock
    private lateinit var mockCountryRepository: CountryRepository

    private lateinit var viewModel: AddHeaterViewModel

    // Test data
    private val testCountryCode = "US"
    private val testDefaultPrefix = "+1"
    private val testCountries = listOf(
        CountryItem(countryCode = "US", prefix = "+1", countryName = "United States"),
        CountryItem(countryCode = "GB", prefix = "+44", countryName = "United Kingdom")
    )
    private val validPhoneNumber = "1234567890"
    private val invalidPhoneNumber = "123"
    private val validName = "My Heater"

    @Before
    fun setUp() {
        // Mock default Locale for consistent testing
        Locale.setDefault(Locale.US) // Assuming US is the default for testing

        // Mock repository responses needed for init
        whenever(mockCountryRepository.getCountryPrefix(testCountryCode)).thenReturn(testDefaultPrefix)
        whenever(mockCountryRepository.getCountries()).thenReturn(testCountries)

        // Stub LocalizedResources if your ViewModel uses it directly or indirectly in init
        // For simplicity, assuming R.string.error_phone_number.localized() can be handled directly if needed.
        // If LocalizedResources.init() is problematic, you might need to mock it or its dependencies.
        // Let's assume for now the init block doesn't directly cause issues with unmocked LocalizedResources.

        viewModel = AddHeaterViewModel(
            dieselHeaterRepository = mockDieselHeaterRepository,
            validatePhoneNumberUseCase = mockValidatePhoneNumberUseCase,
            addHeaterUiExceptionHandler = mockAddHeaterUiExceptionHandler,
            countryRepository = mockCountryRepository
        )
    }

    @After
    fun tearDown() {
        Locale.setDefault(Locale.getDefault()) // Reset to original default
    }

    @Test
    fun `init loads initial data and sets default prefix and countries`() = runTest {
        // Assertions are checked against the state after ViewModel initialization in setUp

        val expectedCountriesUi = testCountries.map {
            it.asUiModel()
        }

        viewModel.uiStateFlow.test {
            val initialState = awaitItem()
            Assert.assertEquals(testDefaultPrefix, initialState.phoneNumber.prefix)
            Assert.assertEquals(testCountryCode, initialState.phoneNumber.countryCode)
            Assert.assertEquals(expectedCountriesUi, initialState.countries)
            Assert.assertEquals(false, initialState.isLoading) // Initial loading should be false
            cancelAndConsumeRemainingEvents()
        }

        // Verify that the repository methods were called during init
        verify(mockCountryRepository).getCountryPrefix(testCountryCode)
        verify(mockCountryRepository).getCountries()
    }

    @Test
    fun `onPrefixChanged updates phone number prefix and country code in state`() = runTest {
        val newCountry = com.app.dieselheaterplus.shared.ui.model.UiCountryModel(
            countryCode = "GB",
            prefix = "+44",
            countryName = "United Kingdom"
        )

        viewModel.uiStateFlow.test {
            skipItems(1) // Skip initial state

            viewModel.onPrefixChanged(newCountry)

            val updatedState = awaitItem()
            Assert.assertEquals(newCountry.prefix, updatedState.phoneNumber.prefix)
            Assert.assertEquals(newCountry.countryCode, updatedState.phoneNumber.countryCode)
            cancelAndConsumeRemainingEvents()
        }
    }

    @Test
    fun `onNameChanged updates name in state`() = runTest {
        viewModel.uiStateFlow.test {
            skipItems(1) // Skip initial state

            viewModel.onNameChanged(validName)

            val updatedState = awaitItem()
            Assert.assertEquals(validName, updatedState.name.text)
            cancelAndConsumeRemainingEvents()
        }
    }

    @Test
    fun `onPhoneNumberChanged updates phone number text in state and resets error`() = runTest {
        // First, set an error to ensure it gets cleared
        viewModel.uiState.copy(phoneNumber = viewModel.uiState.phoneNumber.copy(hasError = true, errorText = "Some error"))

        viewModel.uiStateFlow.test {
            skipItems(1) // Skip initial state (and the manually set error state)

            viewModel.onPhoneNumberChanged(validPhoneNumber)

            val updatedState = awaitItem()
            Assert.assertEquals(validPhoneNumber, updatedState.phoneNumber.phoneNumber)
            Assert.assertEquals(false, updatedState.phoneNumber.hasError)
            Assert.assertNull(updatedState.phoneNumber.errorText)
            cancelAndConsumeRemainingEvents()
        }
    }

    @Test
    fun `onPhoneNumberSubmit with valid number saves heater and sends success event`() = runTest {
        // Mock validation to return true
        whenever(
            mockValidatePhoneNumberUseCase(
                phoneNumber = eq("${testDefaultPrefix}${validPhoneNumber}"),
                countryCode = eq(testCountryCode),
                onError = any() // Use any() for the lambda if its content doesn't matter for this test
            )
        ).thenReturn(true)

        // Arrange: Set up a valid name and phone number in the state
        viewModel.onNameChanged(validName)
        viewModel.onPhoneNumberChanged(validPhoneNumber)

        viewModel.onPhoneNumberSubmit()

        // Verify repository save was called
        val expectedHeaterItem = DieselHeaterItem(
            prefix = testDefaultPrefix,
            phoneNumber = validPhoneNumber,
            name = validName
        )
        verify(mockDieselHeaterRepository).saveDieselHeater(eq(expectedHeaterItem))

        // Verify success event was sent (using Turbine for SharedFlow)
        viewModel.eventsFlow.test {
            Assert.assertEquals(AddHeaterEvent.Success, awaitItem())
            cancelAndConsumeRemainingEvents()
        }
    }

    @Test
    fun `onPhoneNumberSubmit with invalid number sets error and does not save`() = runTest {
        // Arrange: Set up an invalid phone number in the state
        viewModel.onPhoneNumberChanged(invalidPhoneNumber)
        // Mock validation to return false
        whenever(
            mockValidatePhoneNumberUseCase.invoke(
                phoneNumber = eq("${testDefaultPrefix}${invalidPhoneNumber}"),
                countryCode = eq(testCountryCode),
                onError = any()
            )
        ).thenReturn(false)
        // Mock LocalizedResources.localized() if needed, or ensure it returns a predictable string
        // For simplicity, let's assume R.string.error_phone_number has a fixed test string or we mock it.
        // If using `LocalizedResources.localized()`, you'd need to handle its context dependency.
        // A simple way for testing is to ensure your `localized()` extension returns a known value in test.

        viewModel.uiStateFlow.test {
            skipItems(1) // Skip initial state

            viewModel.onPhoneNumberSubmit()

            val updatedState = awaitItem()
            Assert.assertTrue(updatedState.phoneNumber.hasError)
            Assert.assertNotNull(updatedState.phoneNumber.errorText) // Check if error text is set
            Assert.assertEquals(false, updatedState.isLoading) // Loading should not become true
            cancelAndConsumeRemainingEvents()
        }

        // Verify repository save was NOT called
        verify(mockDieselHeaterRepository, never()).saveDieselHeater(any())
    }

    @Test
    fun `onPhoneNumberSubmit when saveDieselHeater throws exception sends error event`() = runTest {
        // Arrange
        whenever(
            mockValidatePhoneNumberUseCase.invoke(any(), any(), any())
        ).thenReturn(true)

        viewModel.onNameChanged(validName)
        viewModel.onPhoneNumberChanged(validPhoneNumber)

        val exception = RuntimeException("Database error")
        // Mock repository to throw an exception
        whenever(mockDieselHeaterRepository.saveDieselHeater(any())).thenThrow(exception)

        val expectedErrorEvent = BaseEvent.ShowError("Handler error") // Assume handler returns this
        // Mock exception handler
        whenever(mockAddHeaterUiExceptionHandler.handleException(exception)).thenReturn(expectedErrorEvent)

        viewModel.onPhoneNumberSubmit()

        // Verify event was sent
        viewModel.eventsFlow.test {
            Assert.assertEquals(expectedErrorEvent, awaitItem())
            cancelAndConsumeRemainingEvents()
        }
    }
}