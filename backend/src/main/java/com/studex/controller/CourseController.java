package com.studex.controller;
import com.studex.model.*;import com.studex.repo.*;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/courses") public class CourseController{private final CourseRepo courses;private final FlashcardRepo cards;public CourseController(CourseRepo c,FlashcardRepo f){courses=c;cards=f;}
 @GetMapping public List<Course> all(){return courses.findAll();}
 @PostMapping("/enroll/{id}") public Course enroll(@PathVariable Long id){Course c=courses.findById(id).orElseThrow();c.enrolled=true;return courses.save(c);} 
 @GetMapping("/{id}/flashcards") public List<Flashcard> flash(@PathVariable Long id){return cards.findByCourseId(id);} }
