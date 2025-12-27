package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Theme_MyApplication)
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme() {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    WorldCinemaApp()
                }
            }
        }
    }
}

enum class Screen { LOGIN, REGISTER, MAIN }

@Composable
fun WorldCinemaApp() {
    var currentScreen by rememberSaveable { mutableStateOf(Screen.LOGIN) }

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFF322756))) {
        when (currentScreen) {
            Screen.LOGIN -> LoginScreen(
                onLoginClick = { currentScreen = Screen.MAIN },
                onRegisterClick = { currentScreen = Screen.REGISTER }
            )
            Screen.REGISTER -> RegisterScreen(
                onRegisterClick = { currentScreen = Screen.MAIN },
                onLoginClick = { currentScreen = Screen.LOGIN }
            )
            Screen.MAIN -> MainScreen(onWatchClick = {})
        }
    }
}

@OptIn
@Composable
fun AuthTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    isPassword: Boolean = false,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        visualTransformation = if (isPassword) PasswordVisualTransformation() else androidx.compose.ui.text.input.VisualTransformation.None,
        keyboardOptions = if (isPassword) KeyboardOptions(keyboardType = KeyboardType.Password) else KeyboardOptions.Default,
        modifier = modifier.fillMaxWidth(),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color.White,
            unfocusedBorderColor = Color.White.copy(alpha = 0.7f),
            focusedLabelColor = Color.White,
            unfocusedLabelColor = Color.White.copy(alpha = 0.7f),
            cursorColor = Color.White
        )
    )
}



@Composable
fun LogoSection(size: Int = 100, textSize: Int = 28, bottomPadding: Int = 60) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(bottom = bottomPadding.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Logo",
            modifier = Modifier.size(size.dp).padding(bottom = 16.dp),
            contentScale = ContentScale.Fit
        )
        Text(
            text = "WorldCinema",
            color = Color(0xFF9B3B0F),
            fontSize = textSize.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
@Composable
fun AuthButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isOutlined: Boolean = false,
    textColor: Color = if (isOutlined) Color(0xFF9B3B0F) else Color.White,
    bgColor: Color = if (isOutlined) Color.Transparent else Color(0xFF9B3B0F)
) {
    if (isOutlined) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .height(52.dp)
                .clickable(onClick = onClick)
                .border(1.dp, Color.White, RoundedCornerShape(5.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(text, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = textColor)
        }
    } else {
        Button(
            onClick = onClick,
            modifier = modifier.fillMaxWidth().height(52.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = bgColor,
                contentColor = textColor
            ),
            shape = RoundedCornerShape(5.dp)
        ) {
            Text(text, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun LoginScreen(onLoginClick: () -> Unit, onRegisterClick: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        LogoSection()

        AuthTextField(email, { email = it }, "E-mail", modifier = Modifier.padding(bottom = 16.dp))
        AuthTextField(password, { password = it }, "Пароль", isPassword = true,
            modifier = Modifier.padding(bottom = 40.dp))

        AuthButton("Войти", onClick = { if (email.isNotBlank() && password.isNotBlank()) onLoginClick() })
        Spacer(modifier = Modifier.height(16.dp))
        AuthButton("Регистрация", onClick = onRegisterClick, isOutlined = true)
    }
}
@Composable
fun RegisterScreen(onRegisterClick: () -> Unit, onLoginClick: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var surname by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordRepeat by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        LogoSection(size = 80, textSize = 24, bottomPadding = 40)

        AuthTextField(name, { name = it }, "Имя", modifier = Modifier.padding(bottom = 12.dp))
        AuthTextField(surname, { surname = it }, "Фамилия", modifier = Modifier.padding(bottom = 12.dp))
        AuthTextField(email, { email = it }, "E-mail", modifier = Modifier.padding(bottom = 12.dp))
        AuthTextField(password, { password = it }, "Пароль", isPassword = true,
            modifier = Modifier.padding(bottom = 12.dp))
        AuthTextField(passwordRepeat, { passwordRepeat = it }, "Повторите пароль", isPassword = true,
            modifier = Modifier.padding(bottom = 40.dp))

        AuthButton("Зарегистрироваться", onClick = {
            if (name.isNotBlank() && surname.isNotBlank() && email.isNotBlank() &&
                password.isNotBlank() && passwordRepeat.isNotBlank() && password == passwordRepeat) {
                onRegisterClick()
            }
        })
        Spacer(modifier = Modifier.height(16.dp))
        AuthButton("У меня уже есть аккаунт", onClick = onLoginClick, isOutlined = true)
    }
}

@Composable
fun MainScreen(onWatchClick: () -> Unit) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("В тренде", "Новое", "Для Вас")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF322756))
            .statusBarsPadding()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.poster),
                contentDescription = "Main Poster",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = androidx.compose.ui.graphics.Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color(0xCC322756)
                            ),
                            startY = 0f,
                            endY = Float.POSITIVE_INFINITY
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp, vertical = 24.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Image(
                    painter = painterResource(id = R.drawable.poster_text),
                    contentDescription = "Movie Poster with MAGICIANS",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Bottom,
                    modifier = Modifier.fillMaxHeight()
                ) {
                    Button(
                        onClick = onWatchClick,
                        modifier = Modifier
                            .width(160.dp)
                            .height(48.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF9B3B0F),
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(5.dp)
                    ) {
                        Text("Смотреть", fontSize = 16.sp, fontWeight = FontWeight.Medium)
                    }
                }
            }
        }

        TabRow(
            selectedTabIndex = selectedTab,
            modifier = Modifier.fillMaxWidth(),
            containerColor = Color(0xFF322756),
            contentColor = Color(0xFF9B3B0F),
            indicator = { tabPositions ->
                TabRowDefaults.Indicator(
                    modifier = Modifier
                        .tabIndicatorOffset(tabPositions[selectedTab])
                        .padding(horizontal = 24.dp),
                    height = 3.dp,
                    color = Color(0xFF9B3B0F)
                )
            }
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = {
                        Text(
                            text = title,
                            color = if (selectedTab == index) Color(0xFF9B3B0F) else Color.White,
                            fontSize = 16.sp,
                            fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Medium
                        )
                    }
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 20.dp)
        ) {
            Text(
                text = "Популярное",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(4) { index ->
                    val imageRes = when (index) {
                        0 -> R.drawable.poster
                        1 -> R.drawable.sex_edu
                        2 -> R.drawable.lucifer
                        3 -> R.drawable.vedmak
                        else -> R.drawable.sex_edu
                    }

                    Box(
                        modifier = Modifier
                            .width(140.dp)
                            .height(200.dp)
                            .clip(RoundedCornerShape(8.dp))
                    ) {
                        Image(
                            painter = painterResource(id = imageRes),
                            contentDescription = "Movie Poster",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Preview
@Composable
fun LoginScreenPreview() {
    MyApplicationTheme() {
        Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF322756)) {
            LoginScreen(onLoginClick = {}, onRegisterClick = {})
        }
    }
}

@Preview
@Composable
fun RegisterScreenPreview() {
    MyApplicationTheme() {
        Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF322756)) {
            RegisterScreen(onRegisterClick = {}, onLoginClick = {})
        }
    }
}
@Preview
@Composable
fun MainScreenPreview() {
    MyApplicationTheme() {
        Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF322756)) {
            MainScreen(onWatchClick = {})
        }
    }
}



