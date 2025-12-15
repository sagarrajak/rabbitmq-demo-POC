package com.debaterr.app.reabbitmq.demo.dto

data class CourseDto(
    val id: Int,
    val courseName: String,
    val student: List<StudentDto>
)

data class StudentDto(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: List<PhoneNumber>
) {
    data class PhoneNumber(
        val number: String,
        val type: PhoneType
    )

    enum class PhoneType {
        MOBILE,
        LANDLINE
    }
}