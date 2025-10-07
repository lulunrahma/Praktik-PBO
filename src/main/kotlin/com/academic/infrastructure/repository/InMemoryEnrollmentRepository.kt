package com.academic.infrastructure.repository

import com.academic.domain.CourseId
import com.academic.domain.Enrollment
import com.academic.domain.EnrollmentId
import com.academic.domain.StudentId
import com.academic.interfaces.repository.EnrollmentRepository
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.util.concurrent.ConcurrentHashMap

class InMemoryEnrollmentRepository : EnrollmentRepository {
    private val enrollments = ConcurrentHashMap<EnrollmentId, Enrollment>()

    // KORELASI Desain: Concurrency Control
    // Meskipun ConcurrentHashMap aman untuk operasi tunggal, operasi yang melibatkan
    // beberapa langkah (seperti check-then-act) memerlukan sinkronisasi yang lebih kuat.
    // `Mutex` dari kotlinx.coroutines.sync digunakan untuk melindungi critical section
    // tanpa memblokir thread, yang sangat penting dalam lingkungan berbasis coroutine.
    private val mutex = Mutex()

    override suspend fun save(enrollment: Enrollment) {
        mutex.withLock {
            // Memastikan tidak ada duplikasi berdasarkan studentId dan courseId
            if (enrollments.values.none { it.studentId == enrollment.studentId && it.courseId == enrollment.courseId }) {
                enrollments[enrollment.id] = enrollment
            }
        }
    }

    override suspend fun findById(id: EnrollmentId): Enrollment? {
        return enrollments[id]
    }

    override suspend fun findByStudentAndCourse(studentId: StudentId, courseId: CourseId): Enrollment? {
        return enrollments.values.find { it.studentId == studentId && it.courseId == courseId }
    }

    override suspend fun findByStudentId(studentId: StudentId): List<Enrollment> {
        return enrollments.values.filter { it.studentId == studentId }
    }

    override suspend fun delete(id: EnrollmentId): Boolean {
        return enrollments.remove(id)!= null
    }
}
