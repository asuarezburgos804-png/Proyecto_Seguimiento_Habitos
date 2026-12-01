package com.example.proyecto_seguimiento_habitos.pantallas

import com.example.proyecto_seguimiento_habitos.viewmodels.*
import com.example.proyecto_seguimiento_habitos.validaciones.*
import com.example.proyecto_seguimiento_habitos.componentes.*

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.LockReset
import androidx.compose.material.icons.outlined.Mail
import androidx.compose.material.icons.outlined.MarkEmailRead
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

// Pantalla "¿Olvidaste tu contraseña?": el usuario escribe su correo y le llega un enlace
// para crear una contraseña nueva. El enlace lo manda Firebase y caduca solo (1 hora por defecto).
@Composable
fun RecuperarPasswordScreen(navController: NavController, authViewModel: AuthViewModel) {
    var correo by rememberSaveable { mutableStateOf("") }
    var correoError by rememberSaveable { mutableStateOf<String?>(null) }
    var enviado by rememberSaveable { mutableStateOf(false) }   // true = mostrar "revisa tu correo"

    // Snackbar: avisa si no hay internet
    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(authViewModel.error) {
        val error = authViewModel.error
        if (error != null) {
            snackbarHostState.showSnackbar(error)
            authViewModel.error = null
        }
    }

    // Revisa el correo y, si está bien, pide el enlace
    fun enviar() {
        correoError = Validators.validarCorreo(correo)
        if (correoError == null) {
            authViewModel.recuperarPassword(correo) { listo -> enviado = listo }
        }
    }

    ////////////////// Interfaz: recuperar contraseña
    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = MaterialTheme.colorScheme.surface
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            ////////////////// Interfaz: botón volver
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
            }
            Spacer(Modifier.height(24.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                ////////////////// Interfaz: ícono y título
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.size(64.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            if (enviado) Icons.Outlined.MarkEmailRead else Icons.Outlined.LockReset,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.size(34.dp)
                        )
                    }
                }
                Spacer(Modifier.height(24.dp))
                Text(
                    text = if (enviado) "Revisa tu correo" else "¿Olvidaste tu contraseña?",
                    style = MaterialTheme.typography.headlineLarge,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = if (enviado) {
                        "Si $correo está registrado, te enviamos un enlace para crear una contraseña nueva. " +
                            "El enlace caduca en poco tiempo, así que úsalo pronto. " +
                            "Si no lo ves, revisa la carpeta de spam."
                    } else {
                        "Escribe el correo de tu cuenta y te enviaremos un enlace para crear una contraseña nueva."
                    },
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(32.dp))

                if (!enviado) {
                    ////////////////// Interfaz: formulario
                    CampoTexto(
                        valor = correo,
                        onValorChange = {
                            correo = it
                            if (correoError != null) correoError = null
                        },
                        placeholder = "Correo electrónico",
                        icono = Icons.Outlined.Mail,
                        error = correoError,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Done
                        )
                    )
                    Spacer(Modifier.height(16.dp))
                    BotonPrincipal(
                        texto = "Enviar enlace",
                        onClick = { enviar() },
                        cargando = authViewModel.cargando
                    )
                } else {
                    ////////////////// Interfaz: ya enviado
                    BotonPrincipal(
                        texto = "Volver a iniciar sesión",
                        onClick = { navController.popBackStack() },
                        iconoFinal = null
                    )
                    Spacer(Modifier.height(12.dp))
                    BotonSecundario(
                        texto = "Enviar otra vez",
                        onClick = { enviar() },
                        habilitado = !authViewModel.cargando
                    )
                }
            }
        }
    }
    ////////////////////////
}
