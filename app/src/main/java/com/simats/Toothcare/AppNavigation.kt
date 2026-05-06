package com.simats.Toothcare

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(
                onNavigateToNext = { navController.navigate("onboarding1") {
                    popUpTo("splash") { inclusive = true }
                } }
            )
        }
        composable("onboarding1") {
            OnboardingScreen1(
                onNextClick = { navController.navigate("onboarding2") },
                onSkipClick = { navController.navigate("login") {
                    popUpTo("onboarding1") { inclusive = true }
                } }
            )
        }
        composable("onboarding2") {
            OnboardingScreen2(
                onBackClick = { navController.popBackStack() },
                onNextClick = { navController.navigate("onboarding3") },
                onSkipClick = { navController.navigate("login") {
                    popUpTo("onboarding1") { inclusive = true }
                } }
            )
        }
        composable("onboarding3") {
            OnboardingScreen3(
                onBackClick = { navController.popBackStack() },
                onGetStartedClick = { navController.navigate("login") {
                    popUpTo("onboarding1") { inclusive = true }
                } }
            )
        }
        composable("login") {
            LoginScreen(
                onLoginSuccess = { navController.navigate("main") {
                    popUpTo("login") { inclusive = true }
                } },
                onCreateAccountClick = { navController.navigate("register") },
                onForgotPasswordClick = { navController.navigate("forgot_password") },
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("forgot_password") {
            ForgotPasswordScreen(
                onSendVerificationClick = { navController.navigate("verify_otp") },
                onSignInClick = { navController.navigate("login") { popUpTo("login") { inclusive = true } } },
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("verify_otp") {
            VerifyOTPScreen(
                onVerifyClick = { navController.navigate("set_new_password") },
                onBackToLoginClick = { navController.navigate("login") { popUpTo("login") { inclusive = true } } },
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("set_new_password") {
            SetNewPasswordScreen(
                onResetPasswordClick = { navController.navigate("password_reset_success") },
                onBackToLoginClick = { navController.navigate("login") { popUpTo("login") { inclusive = true } } },
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("password_reset_success") {
            PasswordResetSuccessScreen(
                onRedirectToLogin = { navController.navigate("login") { popUpTo("login") { inclusive = true } } }
            )
        }
        composable("register") {
            CreateAccountScreen(
                onAccountCreated = { navController.navigate("main") {
                    // Could optionally clear the whole stack if registration auto-logs in
                    popUpTo("login") { inclusive = true }
                } },
                onSignInClick = { navController.popBackStack() }, // Goes back to login
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("main") {
            MainScreen(mainNavController = navController)
        }
    }
}
