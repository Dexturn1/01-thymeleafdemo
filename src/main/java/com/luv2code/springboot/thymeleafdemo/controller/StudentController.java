package com.luv2code.springboot.thymeleafdemo.controller;

import com.luv2code.springboot.thymeleafdemo.model.Student;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class StudentController {

    @Value("${countries}")
    private List<String> countries;

    @Value("${languages}")
    private List<String> languages;

    @Value("${systems}")
    private List<String> systems;

    @GetMapping("/showStudentForm")
    public String showForm(Model themodel){

        //  create a student object
        Student theStudent = new Student();

        //  add student object to the model
        themodel.addAttribute("student",theStudent);

        // add the list of countries to the model
        themodel.addAttribute("countries",countries);

        //  add the list of Languages to the model
        themodel.addAttribute("languages",languages);

        //  add the list of System to the model
        themodel.addAttribute("systems",systems);

        return "student-form";
    }

    @PostMapping("/processStudentForm")
    public String processFrom(@ModelAttribute("student")Student theStudent){

        //  log the input data
        System.out.println("theStudent: " +theStudent.getFirstName()+" "+theStudent.getLastName());

        return "student-confirmation";
    }
}
