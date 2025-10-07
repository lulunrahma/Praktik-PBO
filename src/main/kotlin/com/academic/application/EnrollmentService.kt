package com.academic.application

import com.academic.domain.*
import com.academic.interfaces.repository.CourseRepository
import com.academic.interfaces.repository.EnrollmentRepository
import com.academic.interfaces.repository.StudentRepository

class EnrollmentService(
    private val enrollmentRepository: EnrollmentRepository,
    private val studentRepository: StudentRepository,
    private val courseRepository: CourseRepository
) {
    suspend fun enrollStudent(studentId: StudentId, courseId: CourseId): Pair<Enrollment, Boolean> {
        // KORELASI Desain: Idempotensi
        // Pertama, periksa apakah pendaftaran sudah ada. Jika ya, kembalikan pendaftaran yang ada
        // dan flag `alreadyEnrolled = true`. Ini memastikan operasi ini aman untuk diulang.
        val existingEnrollment = enrollmentRepository.findByStudentAndCourse(studentId, courseId)
        if (existingEnrollment!= null) {
            return Pair(existingEnrollment, true)
        }

        // Pastikan student dan course ada sebelum mendaftar
        studentRepository.findById(studentId)
            ?: throw NotFoundException("Student", studentId.value)
        courseRepository.findById(courseId)
            ?: throw NotFoundException("Course", courseId.value)

        val enrollment = Enrollment(
            id = EnrollmentId(),
            studentId = studentId,
            courseId = courseId
        )
        enrollmentRepository.save(enrollment)
        return Pair(enrollment, false)
    }

    suspend fun unenrollStudent(studentId: StudentId, courseId: CourseId): Boolean {
        val enrollment = enrollmentRepository.findByStudentAndCourse(studentId, courseId)
            ?: throw NotFoundException("Enrollment for student ${studentId.value} in course ${courseId.value}", "not found")

        return enrollmentRepository.delete(enrollment.id)
    }

    suspend fun getEnrollmentsForStudent(studentId: StudentId): List<Course> {
        studentRepository.findById(studentId)
            ?: throw NotFoundException("Student", studentId.value)

        val enrollments = enrollmentRepository.findByStudentId(studentId)
        return enrollments.mapNotNull { courseRepository.findById(it.courseId) }
    }
}
