
package com.dto;

import java.time.LocalDate;

public record EnrolledCourseDto(
        int courseId,
        String courseName,
        double fee,
        String instructorName,
        String departmentName,
        LocalDate dateOfEnrollment,
        double amountPaid,
        String coupon,
        int discount
) {
}
