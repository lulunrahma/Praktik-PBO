package com.academic.presentation.routes

import com.academic.application.EnrollmentService
import com.academic.domain.CourseId
import com.academic.domain.StudentId
import com.academic.presentation.dto.EnrollStudentRequest
import com.academic.presentation.dto.toResponse
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.koin.ktor.ext.inject

fun Route.configureEnrollmentRoutes() {
    val enrollmentService: EnrollmentService by inject()

    route("/enrollments") {
        post {
            val request = call.receive<EnrollStudentRequest>()
            val (enrollment, alreadyEnrolled) = enrollmentService.enrollStudent(
                StudentId(request.studentId),
                CourseId(request.courseId)
            )

            if (alreadyEnrolled) {
                call.respond(HttpStatusCode.OK, enrollment.toResponse(alreadyEnrolled = true))
            } else {
                call.respond(HttpStatusCode.Created, enrollment.toResponse(alreadyEnrolled = false))
            }
        }

        delete {
            val request = call.receive<EnrollStudentRequest>()
            val success = enrollmentService.unenrollStudent(
                StudentId(request.studentId),
                CourseId(request.courseId)
            )
            if (success) {
                call.respond(HttpStatusCode.NoContent)
            } else {
                // Ini mungkin tidak akan pernah tercapai karena NotFoundException akan dilempar
                call.respond(HttpStatusCode.NotFound)
            }
        }
    }

    route("/students/{studentId}/courses") {
        get {
            val studentId = call.parameters["studentId"]?: throw IllegalArgumentException("Student ID not provided")
            val courses = enrollmentService.getEnrollmentsForStudent(StudentId(studentId))
            call.respond(courses.map { it.toResponse() })
        }
    }
}