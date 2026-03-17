package com.gratchet.assignment6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.view.WindowCompat
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.compose.material3.TextButton
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation

/**
 * This project covers concepts from Chapter 9 lessons:
 * - "Introduction to Navigation" - for setting up basic navigation structure
 * - "Passing Arguments" - for passing user data between screens
 * - "Managing the Back Stack" - for controlling navigation flow
 * - "Navigation UI Components" - for creating user interface elements
 * - "Organizing Navigation with Multiple Files" - for project structure
 *
 * Students should review these lessons before starting:
 * - Introduction to Navigation lesson for basic navigation setup
 * - Passing Arguments lesson for data transfer between screens
 * - Managing the Back Stack lesson for navigation control
 * - Navigation UI Components lesson for UI design
 * - Organizing Navigation with Multiple Files lesson for project organization
 */

/**
 * MainActivity is the entry point of the application.
 * It sets up the basic window configuration and initializes the Compose UI with navigation.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Configure the window to use light status bar icons
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true

        // Set up the Compose UI with navigation
        setContent {
            MaterialTheme {
                Surface {
                    LoginApp()
                }
            }
        }
    }
}

/**
 * Main navigation app that handles the login flow
 */
@Composable
fun LoginApp() {
    // The LoginApp composable uses NavHost and rememberNavController(). Explain the primary purpose
    // of NavHost and NavController in defining the overall navigation structure of an Android Compose application.
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            LoginScreen(onLoginSuccess = { userName ->
                navController.navigate("welcome/$userName") {
                    launchSingleTop = true
                }
            })
        }
        // The LoginApp defines routes like "welcome/{userName}" and "profile/{userName}". Explain
        // the mechanism used to pass the userName data from the LoginScreen to WelcomeScreen and
        // ProfileScreen. Specifically, reference how arguments are defined in the route pattern
        // and retrieved in the target composable as discussed in the "Passing Arguments" lesson.
        composable(
            route = "welcome/{userName}",
            arguments = listOf(navArgument("userName") {type = NavType.StringType})
        ) { backStackEntry ->
            val userName = backStackEntry.arguments?.getString("userName")
            WelcomeScreen(
                userName = userName!!,
                onViewProfile = {
                    navController.navigate("profile/$userName")
                },
                onLogout = {
                    navController.navigate("login")
                }
            )
        }
        composable(
            route = "profile/{userName}",
            arguments = listOf(navArgument("userName") {type = NavType.StringType})
        ) { backStackEntry ->
            val userName = backStackEntry.arguments?.getString("userName")
            ProfileScreen(
                userName = userName!!,
                onBackToWelcome = {
                    navController.navigate("welcome/$userName")
                }
            )
        }
    }
}
// The solution you are to create breaks down the UI into LoginScreen, WelcomeScreen, ProfileScreen.
// Discuss the advantages of organizing UI into distinct composable functions and potentially
// separate files for improved maintainability and readability, even if this specific project keeps them in one file.
/**
 * Login screen with validation using Chapter 7 concepts
 */
@Composable
fun LoginScreen(onLoginSuccess: (String) -> Unit) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    var nameError by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf(false) }
    var validEmailBool by remember { mutableStateOf(true) }
    var passwordError by remember { mutableStateOf(false) }
    var validPasswordBool by remember { mutableStateOf(true) }

    var passwordVisible by remember { mutableStateOf(false) }

    val validEmail = "student@wccnet.edu"
    val validPassword = "password123"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Student Login",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )

        Card(elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = {
                        name = it
                        nameError = name.isEmpty()
                    },
                    label = { Text("User Name") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = "Person Icon") },
                    isError = nameError,
                    supportingText = {
                        if (nameError) {
                            Text("Please enter a user name")
                        }
                    },
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )

                // For the email field either the email is of the wrong format, the incorrect email,
                // or is fine.  Show the code where you programed the logic so it knows what error
                // message to display based upon what is wrong.
                OutlinedTextField(
                    value = email,
                    onValueChange = {
                        email = it
                        emailError = !isValidEmail(email)
                    },
                    label = { Text("Email") },
                    leadingIcon = { Icon(Icons.Default.Email, contentDescription = "Email Icon") },
                    isError = emailError || !validEmailBool,
                    supportingText = {
                        if (emailError) {
                            Text("Please enter a valid email address")
                        } else if (!validEmailBool) {
                            Text("Incorrect email address")
                        }
                    },
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Next
                    )
                )

                OutlinedTextField(
                    value = password,
                    onValueChange = {
                        password = it
                        passwordError = password.isEmpty()
                    },
                    label = { Text("Password") },
                    leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "Lock Icon") },
                    trailingIcon = {
                        TextButton(onClick = { passwordVisible = !passwordVisible }) {
                            Text(if (passwordVisible) "Hide Password" else "Show Password")
                        }
                    },
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    isError = passwordError || !validPasswordBool,
                    supportingText = {
                        if (passwordError) {
                            Text("Please enter a password")
                        } else if (!validPasswordBool) {
                            Text("Incorrect password")
                        }
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        nameError = name.isEmpty()
                        emailError = !isValidEmail(email)
                        validEmailBool = email == validEmail
                        passwordError = password.isEmpty()
                        validPasswordBool = password == validPassword

                        if (name.isNotEmpty() && !emailError && validEmailBool && email.isNotEmpty() && !passwordError && validPasswordBool && password.isNotEmpty()) {
                            onLoginSuccess(name.trim())
                        }
                    }
                ) {
                    Text("Log In")
                }

                Text(
                    text = "Demo: $validEmail, $validPassword",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
        }
    }
}

/**
 * Welcome screen that displays after successful login
 */
@Composable
fun WelcomeScreen(
    userName: String,
    onViewProfile: () -> Unit,
    onLogout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Welcome!",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Hello, $userName!",
            style = MaterialTheme.typography.headlineMedium
        )

        // Although Top App Bar and Bottom Navigation Bar are discussed in navigation_ui.html, this
        // solution primarily uses buttons for navigation within the content area. Discuss a
        // scenario in a larger application where you might choose to implement a Bottom Navigation
        // Bar (as described in navigation_ui.html) as the primary navigation instead of simple
        // buttons, and what benefits it would offer.
        Button(
            onClick = onViewProfile
        ) {
            Text("View Profile")
        }

        Button(
            onClick = onLogout
        ) {
            Text("Log Out")
        }
    }
}

/**
 * Profile screen showing user information
 */
@Composable
fun ProfileScreen(
    userName: String,
    onBackToWelcome: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "User Profile",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )

        Card {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ProfileRow(label = "Name", value = userName)
                ProfileRow(label = "Email", value = "student@wccnet.edu")
                ProfileRow(label = "Student ID", value = "12345678")
                ProfileRow(label = "Major", value = "Computer Science")
                ProfileRow(label = "Year", value = "Junior")
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onBackToWelcome
        ) {
            Text("Back to Welcome")
        }
    }
}

/**
 * Helper composable for profile information rows
 */
@Composable
fun ProfileRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

/**
 * Email validation function using regex (Chapter 7: Regular Expressions)
 */
fun isValidEmail(email: String): Boolean {
    return email.matches("""^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$""".toRegex())
}

/**
 * Preview function for the login screen
 */
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoginScreenPreview() {
    MaterialTheme {
        LoginScreen(onLoginSuccess = {})
    }
}

/**
 * Preview function for the welcome screen
 */
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun WelcomeScreenPreview() {
    MaterialTheme {
        WelcomeScreen(
            userName = "John Doe",
            onViewProfile = {},
            onLogout = {}
        )
    }
}

/**
 * Preview function for the profile screen
 */
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ProfileScreenPreview() {
    MaterialTheme {
        ProfileScreen(
            userName = "John Doe",
            onBackToWelcome = {}
        )
    }
}