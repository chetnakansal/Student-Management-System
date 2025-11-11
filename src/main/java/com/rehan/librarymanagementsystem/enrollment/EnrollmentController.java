package com.rehan.librarymanagementsystem.enrollment;

import com.rehan.librarymanagementsystem.student.Student;
import com.rehan.librarymanagementsystem.student.StudentService;
import com.rehan.librarymanagementsystem.course.Course;
import com.rehan.librarymanagementsystem.course.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {
    @Autowired
    private EnrollmentService enrollmentService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private CourseService courseService;

    @GetMapping
    public List<Enrollment> getAllEnrollments() {
        return enrollmentService.getAllEnrollments();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Enrollment> getEnrollmentById(@PathVariable Long id) {
        return enrollmentService.getEnrollmentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Enrollment createEnrollment(@ModelAttribute Enrollment enrollment) {
        return enrollmentService.saveEnrollment(enrollment);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Enrollment> updateEnrollment(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        Optional<Enrollment> optionalEnrollment = enrollmentService.getEnrollmentById(id);
        if (!optionalEnrollment.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        Enrollment enrollment = optionalEnrollment.get();
        if (updates.containsKey("studentId")) {
            Long studentId = Long.valueOf(updates.get("studentId").toString());
            Student student = studentService.getStudentById(studentId).orElse(null);
            if (student != null) enrollment.setStudent(student);
        }
        if (updates.containsKey("courseId")) {
            Long courseId = Long.valueOf(updates.get("courseId").toString());
            Course course = courseService.getCourseById(courseId).orElse(null);
            if (course != null) enrollment.setCourse(course);
        }
        if (updates.containsKey("enrollmentDate")) {
            enrollment.setEnrollmentDate(LocalDate.parse((String) updates.get("enrollmentDate")));
        }
        if (updates.containsKey("grade")) {
            enrollment.setGrade((String) updates.get("grade"));
        }
        return ResponseEntity.ok(enrollmentService.saveEnrollment(enrollment));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEnrollment(@PathVariable Long id) {
        enrollmentService.deleteEnrollment(id);
        return ResponseEntity.noContent().build();
    }
}
