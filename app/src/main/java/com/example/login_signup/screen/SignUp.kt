package com.example.login_signup.screen

import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.login_signup.AuthState
import com.example.login_signup.AuthViewModel


@Composable
fun SignUp(navController: NavController, authViewModel: AuthViewModel) {
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var confirmPass by remember { mutableStateOf("") }
val context= LocalContext.current
    val authState=authViewModel.authState.observeAsState()
    LaunchedEffect(authState.value){
      when(authState.value){
          is AuthState.Authenticated ->{
              navController.navigate("Home")
          }
          is AuthState.Error ->{
              Toast.makeText(context, (authState.value as AuthState.Error).message, Toast.LENGTH_SHORT).show()
          }
          else ->Unit

      }
    }
    Canvas(
        modifier = Modifier.fillMaxSize()
    ) {
        drawIntoCanvas { canvas ->
            val paint = Paint()
            val frameworkPaint = paint.asFrameworkPaint()
            frameworkPaint.color = android.graphics.Color.parseColor("#811844")
            frameworkPaint.isAntiAlias = true
            frameworkPaint.setShadowLayer(
                40f,   // Blur
                0f,    // Offset X
                0f,    // Offset Y
                android.graphics.Color.argb(120, 0, 0, 0)
            )
            canvas.drawCircle(
                center = Offset(150.dp.toPx(),50.dp.toPx()), radius = 110.dp.toPx(),
                paint
            )
            canvas.drawCircle(
                center = Offset(100.dp.toPx(),720.dp.toPx()), radius = 40.dp.toPx(),
                paint
            )
            frameworkPaint.color = android.graphics.Color.parseColor("#561530")
            canvas.drawCircle(
                center = Offset(330.dp.toPx(),100.dp.toPx()), radius = 180.dp.toPx(),
                paint
            )

            canvas.drawCircle(
                center = Offset(40.dp.toPx(),820.dp.toPx()), radius = 70.dp.toPx(),
                paint
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize().padding(start = 50.dp,top=60.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.Start
    ){
        Text(
            text = "Welcome!",
            color = Color(0xFF811844),
            style = TextStyle(
                fontSize = 35.sp,
                fontWeight = FontWeight.Bold
            )
        )



        Spacer(Modifier.padding(5.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF811844), // Color when focused
                unfocusedBorderColor = Color(0xFF811844)
            ),
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = "Email", tint = Color(0xFF811844)) }
        )

        OutlinedTextField(
            value = pass,
            onValueChange = { pass = it },
            label = { Text("Password") },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF811844), // Color when focused
                unfocusedBorderColor = Color(0xFF811844)
            ),
            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "Lock", tint = Color(0xFF811844)) }
        )



        OutlinedTextField(
            value = confirmPass,
            onValueChange = { confirmPass = it },
            label = { Text("Confirm Password") },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF811844), // Color when focused
                unfocusedBorderColor = Color(0xFF811844)
            ),
            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "Lock", tint = Color(0xFF811844)) }
        )
        Spacer(Modifier.padding(15.dp))
        Button(onClick = {
            authViewModel.SignUp(email,pass,confirmPass)
        },
            modifier = Modifier.fillMaxWidth().padding(end = 60.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(
                0xFF811844
            )
            )
        ) {
            Text(
                text = "Sign Up",
                color = Color.White,
                style = TextStyle(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            )
        }
        Spacer(Modifier.padding(8.dp))
        Text(
            text = "Already a member?",
            color = Color(0xFF565556),
            style = TextStyle(
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
        )
        Text(
            text = "Sign In",
            color = Color(0xFF561530),
            style = TextStyle(
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            ),
            modifier = Modifier.clickable { navController.navigate("Login") }

        )




    }
}