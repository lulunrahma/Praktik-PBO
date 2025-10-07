package com.academic

import com.academic.di.appModule
import com.academic.presentation.error.configureStatusPages
import com.academic.presentation.routes.configureCourseRoutes
import com.academic.presentation.routes.configureEnrollmentRoutes
import com.academic.presentation.routes.configureHealthRoutes
import com.academic.presentation.routes.configureStudentRoutes
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.plugins.statuspages.*
import io.ktor.server.routing.*
import kotlinx.serialization.json.Json
import org.koin.ktor.plugin.Koin
import org.koin.logger.slf4jLogger

fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    // KORELASI OOP: Polimorfisme & DIP
    // Koin digunakan untuk menyuntikkan implementasi (mis. InMemoryStudentRepository)
    // ke komponen yang bergantung pada abstraksi (mis. StudentService yang butuh StudentRepository).
    // Ini memungkinkan kita mengganti implementasi tanpa mengubah kode service.
    install(Koin) {
        slf4jLogger()
        modules(appModule)
    }

    // Mengkonfigurasi serialisasi JSON untuk request/response body.
    install(ContentNegotiation) {
        json(Json {
            prettyPrint = true
            isLenient = true
            ignoreUnknownKeys = true
        })
    }

    // Mengkonfigurasi penanganan error terpusat.
    install(StatusPages) {
        configureStatusPages()
    }

    // Mengkonfigurasi semua rute (endpoint) aplikasi.
    routing {
        configureHealthRoutes()
        configureStudentRoutes()
        configureCourseRoutes()
        configureEnrollmentRoutes()
    }
}
