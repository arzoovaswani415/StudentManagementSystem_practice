package com.studentManagement.studentManagement.service;

import com.studentManagement.studentManagement.Exceptions.EmailAlreadyExistsException;
import com.studentManagement.studentManagement.Exceptions.IdDoesNotExistsException;
import com.studentManagement.studentManagement.Exceptions.InvalidEmailException;
import com.studentManagement.studentManagement.controller.studentcontroller;
import com.studentManagement.studentManagement.model.Student;
import com.studentManagement.studentManagement.repository.studentrepository;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


@Service
public class studentservice {
    @Autowired
    studentrepository studentrepository;
    private static Logger logger= LoggerFactory.getLogger(studentservice.class);
    public List<Student> get(){
        return studentrepository.get();
    }
//   public void add(String first_name, String last_name, String email, String phone_no){
//   studentrepository.add(first_name,last_name,email,phone_no);
//    }
    //controller lega object student ka it will directly send it to service
    // service will flatten that object out --> extract things from that object
    //service extract karke repository ko bhjta h
    public void add(Student student) throws InvalidEmailException {
        if (isEmailValid(student.getEmail())) {
            studentrepository.add(student.getFirst_name(), student.getLast_name(), student.getEmail(), student.getPhone_no());
        }
        else {
            throw new InvalidEmailException();
        }
    }

    public Student getStudentById(int id){
        return studentrepository.getStudentById(id);
    }
    //prepared statement mai sql injection

    public void update(int id,Student student) throws EmailAlreadyExistsException{
        boolean isAlreadyPresent=studentrepository.checkIfEmailExistsWithGivenId(student.getEmail(),id);
        logger.info("email exits result-{}",isAlreadyPresent);
        if(!isAlreadyPresent) {
            studentrepository.update(student.getFirst_name(), student.getLast_name(), student.getEmail(), student.getPhone_no(), id);
            logger.info("update happens");
        }
        else{
            logger.info("email already exists");
            // by handling through custom exception
            throw new EmailAlreadyExistsException();
        }
    }
//    public void update(Student student){
//        studentrepository.update(student.getFirst_name(), student.getLast_name(), student.getEmail(), student.getPhone_no(),student.getId());
//    }

//    String EMAIL_PATTERN="^[A-Za-z0-9+_.-]+@[A-Za-z0-9]+\\.[a-z]{2,}$";
//    // /n is a special character in java therefore we have 2 backslash
//    // square bracket ke andar if we write . it treats it like a dot (safe-space) not like a wild character

    public boolean isEmailValid(String email){
        if(email==null) return false;
        String REGEX="^[A-Za-z0-9+_.-]+@[A-Za-z0-9]+\\.[a-z]{2,}$";
        Pattern pattern=Pattern.compile(REGEX);
        Matcher matcher=pattern.matcher(email);
        return matcher.matches();
    }

    public void delete(int id) throws IdDoesNotExistsException {
        boolean isPresent=studentrepository.checkIfIdIsPresent(id);
        if(isPresent){
            studentrepository.delete(id);
        }
        else{
            logger.info("id doesnt exits");
            throw new IdDoesNotExistsException();
        }
    }
    public int Addition(int x,int y){
        return x+y;
    }
}
