package ru.kudryavtseva.lr8.LR_08.controller;
import lombok.extern.slf4j.Slf4j;

import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import ru.kudryavtseva.lr8.LR_08.entity.Student;
import ru.kudryavtseva.lr8.LR_08.repository.StudentRepository;

import java.util.Optional;

@Slf4j
@Controller
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping("/list")
    public ModelAndView getAllStudents() {
        log.info("/list -> connection");
        ModelAndView mav = new ModelAndView("list-students");
        mav.addObject("students", studentRepository.findAll());
        return mav;
    }

    @GetMapping("/addStudentsForm")
    public ModelAndView addStudentsForm() {
        log.info("/list -> connection");
        ModelAndView mav = new ModelAndView("add-Students-Form");
        Student student = new Student();
        mav.addObject("students", studentRepository.findAll());
        return mav;
    }

    @PostMapping("SaveStudent")
    public String saveStudent(@ModelAttribute Student student) {
        studentRepository.save(student);
        return ("redirect:/list");
    }

    @GetMapping("/showUpdateForm")
    public ModelAndView showUpdateForm(@RequestParam Long student Id) {
        ModelAndView mav = new ModelAndView("add-Students-Form");
        Optional<Student> optionalStudent = studentRepository.findById(studentId);
        Student student = new Student();
        if (optionalStudent.isPresent()){
          student =  optionalStudent.get();
    }


mav.addObject("student",student);
return mav;

}


@GetMapping("/deleteStudent")
    public String deleteStudent(@RequestParam Long studentId){
    studentRepository.deleteById(studentId);
    return ("redirect:/list");
}


}
