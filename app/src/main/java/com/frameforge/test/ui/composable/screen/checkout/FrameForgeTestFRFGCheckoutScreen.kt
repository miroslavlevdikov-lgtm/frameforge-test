package com.frameforge.test.ui.composable.screen.checkout

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import com.frameforge.test.R
import com.frameforge.test.data.entity.FrameForgeTestEntity
import com.frameforge.test.ui.state.FrameForgeTestFRFGDataUiState
import com.frameforge.test.ui.theme.EmeraldDeep
import com.frameforge.test.ui.theme.MintBackground
import com.frameforge.test.ui.viewmodel.FrameForgeTestFRFGCheckoutViewModel

@Composable
fun CheckoutScreen(
    serviceId: Int,
    modifier: Modifier = Modifier,
    viewModel: FrameForgeTestFRFGCheckoutViewModel = koinViewModel(),
    onNavigateToBookingsScreen: () -> Unit,
) {
    val focusManager = LocalFocusManager.current
    val bookingState by viewModel.orderState.collectAsStateWithLifecycle()
    val emailInvalidState by viewModel.emailInvalidState.collectAsStateWithLifecycle()
    val isButtonEnabled by remember { derivedStateOf { viewModel.customerFirstName.isNotEmpty() && viewModel.customerLastName.isNotEmpty() && viewModel.customerEmail.isNotEmpty() } }

    if (bookingState is FrameForgeTestFRFGDataUiState.Populated) {
        CheckoutDialog(booking = (bookingState as FrameForgeTestFRFGDataUiState.Populated<FrameForgeTestEntity>).data, onConfirm = onNavigateToBookingsScreen)
    }
    CheckoutContent(
        customerFirstName = viewModel.customerFirstName, customerLastName = viewModel.customerLastName,
        customerEmail = viewModel.customerEmail, isEmailInvalid = emailInvalidState, modifier = modifier,
        focusManager = focusManager, isButtonEnabled = isButtonEnabled,
        onFirstNameChanged = viewModel::updateCustomerFirstName, onLastNameChanged = viewModel::updateCustomerLastName,
        onEmailChanged = viewModel::updateCustomerEmail, onPlaceBookingButtonClick = { viewModel.placeBooking(serviceId) },
    )
}

@Composable
private fun CheckoutContent(
    customerFirstName: String, customerLastName: String, customerEmail: String, isEmailInvalid: Boolean,
    modifier: Modifier = Modifier, focusManager: FocusManager, isButtonEnabled: Boolean,
    onFirstNameChanged: (String) -> Unit, onLastNameChanged: (String) -> Unit,
    onEmailChanged: (String) -> Unit, onPlaceBookingButtonClick: () -> Unit,
) {
    Column(modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).verticalScroll(rememberScrollState()).padding(20.dp)) {
        Text("Schedule a Consultation", style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold, color = EmeraldDeep))
        Spacer(modifier = Modifier.height(6.dp))
        Text("Provide your contact details and our specialist will follow up to confirm your engagement window.",
            style = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurfaceVariant))
        Spacer(modifier = Modifier.height(28.dp))
        CheckoutTextField(input = customerFirstName, onInputChange = onFirstNameChanged, labelText = stringResource(R.string.checkout_text_field_first_name),
            modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next))
        Spacer(modifier = Modifier.height(14.dp))
        CheckoutTextField(input = customerLastName, onInputChange = onLastNameChanged, labelText = stringResource(R.string.checkout_text_field_last_name),
            modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next))
        Spacer(modifier = Modifier.height(14.dp))
        CheckoutTextField(input = customerEmail, onInputChange = onEmailChanged, labelText = stringResource(R.string.checkout_text_field_email),
            modifier = Modifier.fillMaxWidth(), isError = isEmailInvalid,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }))
        if (isEmailInvalid) Text("Please enter a valid email address", style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.error), modifier = Modifier.padding(top = 4.dp))
        Spacer(modifier = Modifier.height(32.dp))
        FilledTonalButton(
            onClick = onPlaceBookingButtonClick, enabled = isButtonEnabled,
            modifier = Modifier.fillMaxWidth().height(54.dp),
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = EmeraldDeep,
                contentColor = MintBackground,
                disabledContainerColor = MaterialTheme.colorScheme.outline,
                disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant
            )
        ) {
            Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(stringResource(R.string.button_confirm_booking_text), style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
fun CheckoutTextField(
    input: String, onInputChange: (String) -> Unit, labelText: String, modifier: Modifier = Modifier,
    enabled: Boolean = true, isError: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default, keyboardActions: KeyboardActions = KeyboardActions.Default,
) {
    OutlinedTextField(value = input, onValueChange = onInputChange, modifier = modifier, enabled = enabled,
        label = { Text(text = labelText, style = MaterialTheme.typography.titleSmall) },
        isError = isError, keyboardOptions = keyboardOptions, keyboardActions = keyboardActions, singleLine = true,
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = MaterialTheme.colorScheme.onSurface, unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
            focusedBorderColor = EmeraldDeep, unfocusedBorderColor = MaterialTheme.colorScheme.outline,
            focusedLabelColor = EmeraldDeep, unfocusedLabelColor = MaterialTheme.colorScheme.onSurfaceVariant, cursorColor = EmeraldDeep,
        ))
}
