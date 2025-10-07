package com.academic.di

import com.academic.application.CourseService
import com.academic.application.EnrollmentService
import com.academic.application.StudentService
import com.academic.infrastructure.repository.InMemoryCourseRepository
import com.academic.infrastructure.repository.InMemoryEnrollmentRepository
import com.academic.infrastructure.repository.InMemoryStudentRepository
import com.academic.interfaces.repository.CourseRepository
import com.academic.interfaces.repository.EnrollmentRepository
import com.academic.interfaces.repository.StudentRepository
import org.koin.dsl.module

// KORELASI Desain: Dependency Injection (DI)
// Modul Koin ini mendefinisikan "dependency graph" aplikasi.
// Ia memberitahu Koin bagaimana cara membuat (resolve) sebuah objek ketika dibutuhkan.
// `single` menciptakan instance singleton. `bind` memetakan implementasi ke interface-nya.
val appModule = module {
    // Repositories (Infrastructure Layer)
    single<StudentRepository> { InMemoryStudentRepository() }
    single<CourseRepository> { InMemoryCourseRepository() }
    single<EnrollmentRepository> { InMemoryEnrollmentRepository() }

    // Services (Application Layer)
    single { StudentService(get()) }
    single { CourseService(get()) }
    // KORELASI OOP: Komposisi
    // EnrollmentService "terdiri dari" (has-a) StudentRepository, CourseRepository, dan EnrollmentRepository.
    // Ini adalah contoh komposisi, di mana fungsionalitas dibangun dengan menggabungkan objek lain.
    single { EnrollmentService(get(), get(), get()) }
}
