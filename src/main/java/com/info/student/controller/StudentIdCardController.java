package com.info.student.controller;

import com.info.student.model.StudentIdCard;
import com.info.student.service.StudentIdCardService;
import org.apache.coyote.Request;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

record StudentIdCardRequest(String cardNumber,long studentId){}
@RestController
@RequestMapping("/api/cards")
public class StudentIdCardController {
    private final StudentIdCardService studentIdCardService;
    public StudentIdCardController(StudentIdCardService studentIdCardService) {
        this.studentIdCardService = studentIdCardService;
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentIdCard create(@RequestBody StudentIdCardRequest request){
        return studentIdCardService.create(
                request.cardNumber(),
                request.studentId()
        );
    }
    @GetMapping
    public List<StudentIdCard> findAll(){return studentIdCardService.list();}
    @GetMapping("/{id}")
    public StudentIdCard get(@PathVariable Long id){return studentIdCardService.getbyId(id);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        studentIdCardService.delete(id);
    }
}
