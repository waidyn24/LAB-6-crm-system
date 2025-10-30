
package com.example.askit.api;

import com.example.askit.model.ApplicationRequest;
import com.example.askit.model.Courses;
import com.example.askit.repository.ApplicationRequestRepository;
import com.example.askit.repository.CoursesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/requests")
public class ApiApplicationRequestController {

    private final ApplicationRequestRepository requestRepository;
    private final CoursesRepository coursesRepository;

    @GetMapping
    public List<ApplicationRequest> all(){
        return (List<ApplicationRequest>) requestRepository.findAll();
    }

    @GetMapping("/{id}")
    public ApplicationRequest byId(@PathVariable Long id){
        return requestRepository.findById(id).orElseThrow(() -> new NotFoundException("Request not found"));
    }

    @PostMapping
    public ApplicationRequest create(@RequestBody RequestCreateDto dto){
        Courses course = coursesRepository.findById(dto.courseId())
                .orElseThrow(() -> new NotFoundException("Course not found"));
        ApplicationRequest ar = ApplicationRequest.builder()
                .userName(dto.userName())
                .commentary(dto.commentary())
                .phone(dto.phone())
                .handled(Boolean.TRUE.equals(dto.handled()))
                .course(course)
                .build();
        return requestRepository.save(ar);
    }

    @PutMapping("/{id}")
    public ApplicationRequest update(@PathVariable Long id, @RequestBody RequestUpdateDto dto){
        ApplicationRequest ar = requestRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Request not found"));
        if (dto.userName() != null) ar.setUserName(dto.userName());
        if (dto.commentary() != null) ar.setCommentary(dto.commentary());
        if (dto.phone() != null) ar.setPhone(dto.phone());
        if (dto.handled() != null) ar.setHandled(dto.handled());
        if (dto.courseId() != null){
            Courses course = coursesRepository.findById(dto.courseId())
                    .orElseThrow(() -> new NotFoundException("Course not found"));
            ar.setCourse(course);
        }
        return requestRepository.save(ar);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        if (!requestRepository.existsById(id)) throw new NotFoundException("Request not found");
        requestRepository.deleteById(id);
    }

    // DTOs
    public record RequestCreateDto(String userName, Long courseId, String commentary, String phone, Boolean handled){}
    public record RequestUpdateDto(String userName, Long courseId, String commentary, String phone, Boolean handled){}
}
