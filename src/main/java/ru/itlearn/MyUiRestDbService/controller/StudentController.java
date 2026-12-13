package ru.itlearn.MyUiRestDbService.controller;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;
import ru.itlearn.MyUiRestDbService.dao.StudentRepository;
import ru.itlearn.MyUiRestDbService.entity.Student;

@Controller
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping({"/", "/list"})
    public ModelAndView getAllStudents() {
        return new ModelAndView("list-students", "students", studentRepository.findAll());
    }

    @GetMapping("/addStudentForm")
    public ModelAndView addStudentForm() {
        return new ModelAndView("add-student-form", "student", new Student());
    }

    @PostMapping("/saveStudent")
    public RedirectView saveStudent(@ModelAttribute("student") Student student) {
        studentRepository.save(student);
        return new RedirectView("/list", true);
    }

    @GetMapping("/showUpdateForm")
    public ModelAndView showUpdateForm(@RequestParam("studentId") Integer studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return new ModelAndView("add-student-form", "student", student);
    }

    @GetMapping("/deleteStudent")
    public RedirectView deleteStudent(@RequestParam("studentId") Integer studentId) {
        studentRepository.deleteById(studentId);
        return new RedirectView("/list", true);
    }
}
