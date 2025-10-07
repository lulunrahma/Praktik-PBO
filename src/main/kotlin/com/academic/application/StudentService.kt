package com.academic.application

import com.academic.domain.Student
import com.academic.domain.StudentId
import com.academic.domain.ValidationException
import com.academic.interfaces.repository.StudentRepository

// KORELASI Desain: Application Service & SRP (Single Responsibility Principle)
// Tanggung jawab kelas ini adalah untuk mengorkestrasi use case yang berhubungan dengan Mahasiswa.
// Ia tidak tahu tentang HTTP atau database, hanya tentang logika aplikasi.
class StudentService(
    // KORELASI OOP: Abstraksi & DIP
    // Service ini bergantung pada `StudentRepository` (abstraksi), bukan pada implementasi konkretnya.
    private val studentRepository: StudentRepository
) {
    suspend fun createStudent(name: String, email: String): Student {
        if (studentRepository.findByEmail(email)!= null) {
            throw ValidationException("Student with email '$email' already exists.")
        }
        val student = Student(
            id = StudentId(),
            name = name,
            email = email
        )
        studentRepository.save(student)
        return student
    }

    suspend fun getStudentById(id: StudentId): Student? {
        return studentRepository.findById(id)
    }

    suspend fun getAllStudents(): List<Student> {
        return studentRepository.findAll()
    }

    suspend fun updateStudent(id: StudentId, newName: String, newEmail: String): Student? {
        val existingStudent = studentRepository.findById(id)?: return null

        // Cek jika email baru sudah digunakan oleh mahasiswa lain
        val studentWithNewEmail = studentRepository.findByEmail(newEmail)
        if (studentWithNewEmail!= null && studentWithNewEmail.id!= id) {
            throw ValidationException("Email '$newEmail' is already in use by another student.")
        }

        val updatedStudent = existingStudent.copy(
            name = newName,
            email = newEmail
        )
        studentRepository.update(updatedStudent)
        return updatedStudent
    }

    suspend fun deleteStudent(id: StudentId): Boolean {
        return studentRepository.delete(id)
    }
}
