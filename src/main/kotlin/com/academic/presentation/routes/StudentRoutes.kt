package com.academic.presentation.routes

import com.academic.application.StudentService
import com.academic.domain.StudentId
import com.academic.presentation.dto.CreateStudentRequest
import com.academic.presentation.dto.UpdateStudentRequest
import com.academic.presentation.dto.toResponse
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.koin.ktor.ext.inject

// KORELASI Desain: Presentation Layer & SRP
// Tanggung jawab file ini murni untuk hal-hal yang berkaitan dengan HTTP:
// mendefinisikan endpoint, menerima request, memanggil service, dan mengirim response.
// Ia tidak mengandung logika bisnis apa pun.
fun Route.configureStudentRoutes() {
    val studentService: StudentService by inject()

    route("/students") {
        post {
            val request = call.receive<CreateStudentRequest>()
            val student = studentService.createStudent(request.name, request.email)
            call.respond(HttpStatusCode.Created, student.toResponse())
        }

        get {
            val students = studentService.getAllStudents()
            call.respond(students.map { it.toResponse() })
        }

        get("/{id}") {
            val id = call.parameters["id"]?: throw IllegalArgumentException("Student ID not provided")
            val student = studentService.getStudentById(StudentId(id))
            if (student!= null) {
                call.respond(student.toResponse())
            } else {
                call.respond(HttpStatusCode.NotFound)
            }
        }

        put("/{id}") {
            val id = call.parameters["id"]?: throw IllegalArgumentException("Student ID not provided")
            val request = call.receive<UpdateStudentRequest>()
            val updatedStudent = studentService.updateStudent(StudentId(id), request.name, request.email)
            if (updatedStudent!= null) {
                call.respond(updatedStudent.toResponse())
            } else {
                call.respond(HttpStatusCode.NotFound)
            }
        }

        delete("/{id}") {
            val id = call.parameters["id"]?: throw IllegalArgumentException("Student ID not provided")
            val deleted = studentService.deleteStudent(StudentId(id))
            if (deleted) {
                call.respond(HttpStatusCode.NoContent)
            } else {
                call.respond(HttpStatusCode.NotFound)
            }
        }
    }
}
