package com.example.askit.controller;

import com.example.askit.model.ApplicationRequest;
import com.example.askit.model.Operators;
import com.example.askit.repository.ApplicationRequestRepository;
import com.example.askit.repository.CoursesRepository;
import com.example.askit.repository.OperatorsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
@RequestMapping("/requests")
public class ApplicationRequestController {

    private final ApplicationRequestRepository requestRepository;
    private final CoursesRepository coursesRepository;
    private final OperatorsRepository operatorsRepository;

    @GetMapping
    public String list(Model model){
        model.addAttribute("requests", requestRepository.findAll());
        model.addAttribute("courses", coursesRepository.findAll());
        model.addAttribute("newRequest", new ApplicationRequest());
        return "requests";
    }

    @PostMapping
    public String add(@ModelAttribute("newRequest") ApplicationRequest req, @RequestParam("courseId") Long courseId) {
        coursesRepository.findById(courseId).ifPresent(req::setCourse);
        req.setHandled(false);
        requestRepository.save(req);
        return "redirect:/requests";
    }

    @GetMapping("/{id}/process")
    public String process(@PathVariable Long id, Model model){
        Optional<ApplicationRequest> req = requestRepository.findById(id);
        if (req.isEmpty()) return "redirect:/requests";
        model.addAttribute("req", req.get());
        model.addAttribute("operators", operatorsRepository.findAll());
        return "process";
    }

    @PostMapping("/{id}/assign")
    public String assign(@PathVariable Long id, @RequestParam(value = "operatorIds", required = false) List<Long> operatorIds){
        ApplicationRequest req = requestRepository.findById(id).orElse(null);
        if (req == null) return "redirect:/requests";
        if (req.isHandled()) return "redirect:/requests";

        List<Operators> chosen = new ArrayList<>();
        if (operatorIds != null) {
            for (Long oid : operatorIds) {
                operatorsRepository.findById(oid).ifPresent(chosen::add);
            }
        }
        req.getOperators().clear();
        req.getOperators().addAll(chosen);
        req.setHandled(true);
        requestRepository.save(req);
        return "redirect:/requests/" + id + "/details";
    }

    @GetMapping("/{id}/details")
    public String details(@PathVariable Long id, Model model){
        ApplicationRequest req = requestRepository.findById(id).orElse(null);
        if (req == null) return "redirect:/requests";
        model.addAttribute("req", req);
        return "details";
    }

    @PostMapping("/{reqId}/operators/{opId}/remove")
    public String removeOperator(@PathVariable Long reqId, @PathVariable Long opId){
        ApplicationRequest req = requestRepository.findById(reqId).orElse(null);
        if (req == null) return "redirect:/requests";
        req.getOperators().removeIf(o -> o.getId().equals(opId));
        requestRepository.save(req);
        return "redirect:/requests/" + reqId + "/details";
    }
}
