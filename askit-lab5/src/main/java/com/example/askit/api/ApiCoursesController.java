
package com.example.askit.api;

import com.example.askit.model.Courses;
import com.example.askit.repository.CoursesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/courses")
public class ApiCoursesController {

    private final CoursesRepository coursesRepository;

    @GetMapping
    public List<Courses> all(){
        return (List<Courses>) coursesRepository.findAll();
    }

    @PostMapping
    public Courses create(@RequestBody Courses course){
        // id ignored if present
        course.setId(null);
        return coursesRepository.save(course);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        if (!coursesRepository.existsById(id)) throw new NotFoundException("Course not found");
        coursesRepository.deleteById(id);
    }
}
