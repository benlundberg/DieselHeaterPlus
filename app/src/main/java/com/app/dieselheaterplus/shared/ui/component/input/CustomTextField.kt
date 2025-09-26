package com.app.dieselheaterplus.shared.ui.component.input

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.app.dieselheaterplus.shared.ui.model.UiTextFieldModel
import com.app.dieselheaterplus.features.theme.ui.component.AppTheme

@Composable
fun CustomTextField(
    model: UiTextFieldModel,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    onSubmit: (() -> Unit)? = null
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.xs)
    ) {
        model.label?.let {
            Text(
                text = it,
                style = AppTheme.typography.small
            )
        }
        OutlinedTextField(
            modifier = modifier,
            value = model.text,
            singleLine = true,
            onValueChange = {
                if (it.length <= (model.maxLength ?: Int.MAX_VALUE)) {
                    onValueChange(it)
                }
            },
            placeholder = model.placeholder?.let {
                {
                    Text(
                        text = it,
                        style = AppTheme.typography.default
                    )
                }
            },
            isError = model.hasError,
            keyboardOptions = model.keyboardOptions,
            textStyle = AppTheme.typography.default,
            colors = AppTheme.textFieldColors,
            keyboardActions = KeyboardActions(
                onDone = {
                    onSubmit?.invoke()
                },
                onSearch = {
                    onSubmit?.invoke()
                }
            ),
            leadingIcon = leadingIcon,
            trailingIcon = trailingIcon
        )

        AnimatedVisibility(visible = model.hasError) {
            Text(
                text = model.errorText ?: "",
                color = AppTheme.color.brickRed,
                style = AppTheme.typography.small,
                modifier = Modifier.padding(top = AppTheme.spacings.xxs)
            )
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun LightPreview() {
    AppTheme {
        Surface {
            Column(
                modifier = Modifier.padding(AppTheme.spacings.m),
                verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
            ) {
                CustomTextField(
                    model = UiTextFieldModel(
                        label = "Label",
                        placeholder = "Placeholder"
                    ),
                    onValueChange = {}
                )
                CustomTextField(
                    model = UiTextFieldModel(
                        label = "Label",
                        placeholder = "Placeholder",
                        errorText = "Error",
                        hasError = true
                    ),
                    onValueChange = {}
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun DarkPreview() {
    AppTheme(darkTheme = true) {
        Surface {
            Column(
                modifier = Modifier.padding(AppTheme.spacings.m),
                verticalArrangement = Arrangement.spacedBy(AppTheme.spacings.m)
            ) {
                CustomTextField(
                    model = UiTextFieldModel(
                        label = "Label",
                        placeholder = "Placeholder"
                    ),
                    onValueChange = {}
                )
                CustomTextField(
                    model = UiTextFieldModel(
                        label = "Label",
                        placeholder = "Placeholder",
                        errorText = "Error",
                        hasError = true
                    ),
                    onValueChange = {}
                )
            }
        }
    }
}