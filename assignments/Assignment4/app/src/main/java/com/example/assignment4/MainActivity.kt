package com.example.assignment4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                ContactValidatorApp()
            }
        }
    }
}

@Composable
fun ContactValidatorApp() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .padding(top = 50.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Contact Information",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        ContactForm()
    }
}

@Composable
fun ContactForm() {
    // Show me your ContactForm function and point to where you declare your state variables for
    // form fields. Explain why you need separate variables for the input values and validation
    // states.  Or if you did not have separate variables, why not?
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var zipCode by remember { mutableStateOf("") }

    var isNameValid by remember { mutableStateOf(true) }
    var isEmailValid by remember { mutableStateOf(true) }
    var isPhoneValid by remember { mutableStateOf(true) }
    var isZipValid by remember { mutableStateOf(true) }

    var submittedInfo by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(
                horizontal = 8.dp,
                vertical = 8.dp
            ),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        NameField(name, isNameValid, onValueChange = {
            name = it
            isNameValid = !name.isEmpty()
        })

        EmailField(email, isEmailValid, onValueChange = {
            email = it
            isEmailValid = !email.isEmpty() && validateEmail(email)
        })

        PhoneField(phone, isPhoneValid, onValueChange = {
            phone = it
            isPhoneValid = !phone.isEmpty() && validatePhone(phone)
        })

        ZipCodeField(zipCode, isZipValid, onValueChange = {
            zipCode = it
            isZipValid = !zipCode.isEmpty() && validateZipCode(zipCode)
        })

        // Point to your Submit button and explain the enabled condition. What would happen if you
        // simplified the condition to just check if all fields are not empty without validation?

        // Point to your Submit button and explain how it gets the text to appear below it when clicked?
        Button(
            enabled = isNameValid && isEmailValid && isPhoneValid && isZipValid &&
                    !(name.isEmpty() || email.isEmpty() || phone.isEmpty() || zipCode.isEmpty()),
            onClick = {
                submittedInfo = "Name: $name\nEmail: $email\nPhone: $phone\nZIP Code: $zipCode"
                name = ""
                email = ""
                phone = ""
                zipCode = ""
                isNameValid = true
                isEmailValid = true
                isPhoneValid = true
                isZipValid = true
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Submit")
        }

        Text(submittedInfo)
    }
}

@Composable
fun NameField(
    name: String,
    isNameValid: Boolean,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = name,
        onValueChange = onValueChange,
        label = { Text("Full Name") },
        isError = !isNameValid,
        supportingText = {
            if (!isNameValid) {
                Text(
                    text = "Please enter your name",
                    color = Color.Red
                )
            }
        },
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun EmailField(
    email: String,
    isEmailValid: Boolean,
    onValueChange: (String) -> Unit
) {
    // Show me one of your input fields (like NameField or EmailField) and point to the error part.
    // Explain how it creates visual feedback for users
    OutlinedTextField(
        value = email,
        onValueChange = onValueChange,
        label = { Text("Email Address") },
        isError = !isEmailValid,
        supportingText = {
            if (!isEmailValid) {
                Text(
                    text = "Please enter a valid email address",
                    color = Color.Red
                )
            }
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Email,
            imeAction = ImeAction.Next
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun PhoneField(
    phone: String,
    isPhoneValid: Boolean,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = phone,
        onValueChange = onValueChange,
        label = { Text("Phone Number") },
        isError = !isPhoneValid,
        supportingText = {
            if (!isPhoneValid) {
                Text(
                    text = "Please enter a valid phone number (XXX-XXX-XXXX or XXX/XXX/XXXX)",
                    color = Color.Red
                )
            }
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Phone,
            imeAction = ImeAction.Next
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun ZipCodeField(
    zipCode: String,
    isZipValid: Boolean,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = zipCode,
        onValueChange = onValueChange,
        label = { Text("ZIP Code") },
        isError = !isZipValid,
        supportingText = {
            if (!isZipValid) {
                Text(
                    text = "Please enter a valid 5-digit ZIP code",
                    color = Color.Red
                )
            }
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = ImeAction.Done
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

// Point to your validateEmail function and explain the regex pattern you used. What would happen
// if you changed the pattern to something simpler like just checking for '@' and '.' characters?
// Why is the current pattern (shown in the starter script) more robust?
fun validateEmail(email: String) : Boolean {
    val emailRegex = """^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$""".toRegex()
    return emailRegex.matches(email)
}

fun validatePhone(phone: String) : Boolean {
    val phoneRegex = """^\d{3}[-/]\d{3}[-/]\d{4}$""".toRegex()
    return phoneRegex.matches(phone)
}

fun validateZipCode(zipCode: String) : Boolean {
    val zipCodeRegex = """^\d{5}$""".toRegex()
    return zipCodeRegex.matches(zipCode)
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ContactValidatorAppPreview() {
    ContactValidatorApp()
}