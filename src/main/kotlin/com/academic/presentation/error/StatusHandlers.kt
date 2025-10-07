package com.academic.presentation.error

import com.academic.domain.BusinessRuleException
import com.academic.domain.NotFoundException
import com.academic.domain.ValidationException
import io.ktor.http.*
import io.ktor.server.plugins.statuspages.*
import io.ktor.server.response.*
import kotlinx.serialization.Serializable
import org.slf4j.LoggerFactory

@Serializable
data class ErrorResponse(val error: String, val details: String)

// KORELASI Desain: Centralized Error Handling
// Menggunakan plugin StatusPages, kita dapat menangani semua exception di satu tempat.
// Ini menjaga controller (routes) tetap bersih dari logika try-catch dan memastikan
// format respons error yang konsisten di seluruh API.
fun StatusPagesConfig.configureStatusPages() {
    val log = LoggerFactory.getLogger("StatusPages")

    exception<ValidationException> { call, cause ->
        call.respond(HttpStatusCode.BadRequest, ErrorResponse("VALIDATION_ERROR", cause.message?: "Invalid input"))
    }

    exception<NotFoundException> { call, cause ->
        call.respond(HttpStatusCode.NotFound, ErrorResponse("NOT_FOUND", cause.message?: "Resource not found"))
    }

    exception<BusinessRuleException> { call, cause ->
        call.respond(HttpStatusCode.Conflict, ErrorResponse("BUSINESS_RULE_VIOLATION", cause.message?: "Operation violates a business rule"))
    }

    exception<Throwable> { call, cause ->
        log.error("An unexpected error occurred", cause)
        call.respond(HttpStatusCode.InternalServerError, ErrorResponse("INTERNAL_SERVER_ERROR", "An unexpected error occurred."))
    }
}
