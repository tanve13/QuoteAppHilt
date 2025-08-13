package com.tanveer.quoteapphilt

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tanveer.quoteapphilt.data.QuoteRepository
import com.tanveer.quoteapphilt.ui.theme.QuoteAppHiltTheme
import com.tanveer.quoteapphilt.ui.theme.QuoteScreen
import com.tanveer.quoteapphilt.ui.theme.QuoteViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            QuoteAppHiltTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
//                    val viewModel: QuoteViewModel by viewModel(QuoteViewModel)

//                    QuoteScreen(QuoteViewModel(QuoteRepository()))
                    LoginScreen()
                }
            }
        }
    }
}

@Composable
fun LoginScreen() {
    val context = LocalContext.current
    val sharedPref = context.getSharedPreferences("LoginPrefs", Context.MODE_PRIVATE)
    var username by remember {
        mutableStateOf(sharedPref.getString("UserName", "") ?: "")
    }
    var password by remember { mutableStateOf("") }
    var rememberMe by remember { mutableStateOf(sharedPref.getBoolean("remember", false)) }
    var loginMessage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center
    ) {
        OutlinedTextField(
            value = username, onValueChange = { username = it },
            label = { Text(text = "UserName") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = password, onValueChange = { password = it },
            label = { Text(text = "Password") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()

        )
        Spacer(modifier = Modifier.height(8.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = rememberMe, onCheckedChange = { rememberMe = it })
            Text(text = "Rememeber Me")

        }
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            if (username == "admin" && password == "1234"){
                loginMessage = "Login successfully ...."
                if (rememberMe){
                    sharedPref.edit().apply{
                        putString("username",username)
                        putBoolean("remember",true)
                        apply()
                    }
                }else{
                    sharedPref.edit().clear().apply()
                }
            }else{
                loginMessage = "Invalid Credentails"
            }
        },modifier = Modifier.fillMaxWidth()
        ) {
          Text(text = "Login")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = loginMessage)

    }


}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    QuoteAppHiltTheme {
//        QuoteScreen(QuoteViewModel(QuoteRepository()))
LoginScreen()
    }
}