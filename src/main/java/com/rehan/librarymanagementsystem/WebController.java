package com.rehan.librarymanagementsystem;

import com.rehan.librarymanagementsystem.student.Student;
import com.rehan.librarymanagementsystem.student.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WebController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/signup")
    public String signup(Model model) {
        model.addAttribute("student", new Student());
        return "signup";
    }

    @PostMapping("/signup")
    public String register(@ModelAttribute Student student) {
        studentService.saveStudent(student);
        return "redirect:/login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        String email = authentication.getName();
        Student student = studentService.getStudentByEmail(email).orElse(null);
        
        if (student == null) {
            // If student not found, redirect to login
            return "redirect:/login?error=Student not found";
        }
        
        model.addAttribute("student", student);
        return "dashboard";
    }
}
