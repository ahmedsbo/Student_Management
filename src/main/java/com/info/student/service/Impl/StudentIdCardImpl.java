package com.info.student.service.Impl;

import com.info.student.model.Student;
import com.info.student.model.StudentIdCard;
import com.info.student.repository.StudentIdCardRepository;
import com.info.student.service.StudentIdCardService;
import com.info.student.service.StudentService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


@Service

public class StudentIdCardImpl implements StudentIdCardService {
    private final StudentIdCardRepository studentIdCardRepository;
    private final StudentService studentService;
    @Autowired
    public StudentIdCardImpl(StudentIdCardRepository studentIdCardRepository, StudentService studentService) {
        this.studentIdCardRepository = studentIdCardRepository;
        this.studentService = studentService;
    }
    @Override
    @Transactional
    public StudentIdCard create(String cardNumber, long studentId ){
        Student student=studentService.getById(studentId);
        StudentIdCard studentIdCard=new StudentIdCard();
        studentIdCard.setCardNumber(cardNumber);
        studentIdCard.setStudent(student);
        return studentIdCardRepository.save(studentIdCard);
    }
    @Override
    public List<StudentIdCard> list(){
        return studentIdCardRepository.findAll();
    }
    @Override
    public StudentIdCard getbyId(Long id){
        return studentIdCardRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "CardId not found"));
    }
    @Override
    @Transactional
    public void delete(Long id){
        StudentIdCard studentIdCard=getbyId(id);
        studentIdCardRepository.delete(studentIdCard);
    }

}
