package com.academic.presentation.routes

import com.academic.application.CourseService
import com.academic.domain.CourseId
import com.academic.presentation.dto.CreateCourseRequest
import com.academic.presentation.dto.UpdateCourseRequest
import com.academic.presentation.dto.toResponse
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.koin.ktor.ext.inject

fun Route.configureCourseRoutes() {
    val courseService: CourseService by inject()

    route("/courses") {
        post {
            val request = call.receive<CreateCourseRequest>()
            val course = courseService.createCourse(request.code, request.name, request.credits)
            call.respond(HttpStatusCode.Created, course.toResponse())
        }

        get {
            val courses = courseService.getAllCourses()
            call.respond(courses.map { it.toResponse() })
        }

        get("/{id}") {
            val id = call.parameters["id"]?: throw IllegalArgumentException("Course ID not provided")
            val course = courseService.getCourseById(CourseId(id))
            if (course!= null) {
                call.respond(course.toResponse())
            } else {
                call.respond(HttpStatusCode.NotFound)
            }
        }

        put("/{id}") {
            val id = call.parameters["id"]?: throw IllegalArgumentException("Course ID not provided")
            val request = call.receive<UpdateCourseRequest>()
            val updatedCourse = courseService.updateCourse(CourseId(id), request.code, request.name, request.credits)
            if (updatedCourse!= null) {
                call.respond(updatedCourse.toResponse())
            } else {
                call.respond(HttpStatusCode.NotFound)
            }
        }

        delete("/{id}") {
            val id = call.parameters["id"]?: throw IllegalArgumentException("Course ID not provided")
            val deleted = courseService.deleteCourse(CourseId(id))
            if (deleted) {
                call.respond(HttpStatusCode.NoContent)
            } else {
                call.respond(HttpStatusCode.NotFound)
            }
        }
    }
}
