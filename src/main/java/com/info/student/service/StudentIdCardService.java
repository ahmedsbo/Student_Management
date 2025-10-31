package com.info.student.service;
import com.info.student.model.StudentIdCard;

import java.util.List;


public interface StudentIdCardService {
     StudentIdCard create(String cardNumber,long studentId );
     List<StudentIdCard> list();
     StudentIdCard getbyId(Long id);
     void delete(Long id);
}
