package com.example.askit.controller;

import com.example.askit.model.Operators;
import com.example.askit.repository.OperatorsRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/operators")
public class OperatorsController {

    private final OperatorsRepository operatorsRepository;

    @GetMapping
    public String list(Model model){
        model.addAttribute("operators", operatorsRepository.findAll());
        model.addAttribute("operator", new Operators());
        return "operators";
    }

    @PostMapping
    public String add(@ModelAttribute("operator") @Valid Operators operator, BindingResult br){
        if (br.hasErrors()) return "operators";
        operatorsRepository.save(operator);
        return "redirect:/operators";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id){
        operatorsRepository.deleteById(id);
        return "redirect:/operators";
    }
}
