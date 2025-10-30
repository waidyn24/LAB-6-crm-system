package com.example.askit.controller;

import com.example.askit.model.Courses;
import com.example.askit.repository.CoursesRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/courses")
public class CoursesController {

    private final CoursesRepository coursesRepository;

    @GetMapping
    public String list(Model model){
        model.addAttribute("courses", coursesRepository.findAll());
        model.addAttribute("course", new Courses());
        return "courses";
    }

    @PostMapping
    public String add(@ModelAttribute("course") @Valid Courses course, BindingResult br){
        if (br.hasErrors()) return "courses";
        coursesRepository.save(course);
        return "redirect:/courses";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id){
        coursesRepository.deleteById(id);
        return "redirect:/courses";
    }
}
