
package com.example.askit.api;

import com.example.askit.model.ApplicationRequest;
import com.example.askit.model.Operators;
import com.example.askit.repository.ApplicationRequestRepository;
import com.example.askit.repository.OperatorsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/operators")
public class ApiOperatorsController {

    private final OperatorsRepository operatorsRepository;
    private final ApplicationRequestRepository requestRepository;

    @GetMapping
    public List<Operators> all(){
        return (List<Operators>) operatorsRepository.findAll();
    }

    @PostMapping
    public Operators create(@RequestBody Operators operator){
        operator.setId(null);
        return operatorsRepository.save(operator);
    }

    @PutMapping("/{id}/assign/{requestId}")
    public ApplicationRequest assign(@PathVariable Long id, @PathVariable Long requestId){
        Operators op = operatorsRepository.findById(id).orElseThrow(() -> new NotFoundException("Operator not found"));
        ApplicationRequest req = requestRepository.findById(requestId).orElseThrow(() -> new NotFoundException("Request not found"));
        // avoid duplicates
        boolean exists = req.getOperators().stream().anyMatch(o -> o.getId().equals(op.getId()));
        if (!exists) req.getOperators().add(op);
        return requestRepository.save(req);
    }
}
