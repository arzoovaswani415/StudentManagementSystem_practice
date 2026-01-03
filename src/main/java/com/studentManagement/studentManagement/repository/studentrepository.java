package com.studentManagement.studentManagement.repository;

import com.studentManagement.studentManagement.mapper.StudentMapper;
import com.studentManagement.studentManagement.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Repository

public class studentrepository {
    @Autowired
    JdbcTemplate jdbcTemplate;
    public List<Student> get(){
        String query="SELECT id, email,first_name,last_name,phone_no,active_yn FROM student WHERE active_yn=1";
        //return   jdbcTemplate.queryForList(query);
        return jdbcTemplate.query(query,new StudentMapper());

    }
    public void add(String first_name, String last_name, String email, String phone_no){
        String query="insert into student(first_name,last_name,email,phone_no) values(?,?,?,?)";
        //int rows=0;
        jdbcTemplate.update(query, first_name, last_name, email, phone_no);
//        try {
//            rows = jdbcTemplate.update(query, first_name, last_name, email, phone_no);
//            // with add(create) or post or put we use update
//            // update returns no. of rows affected
//        }
//        catch (Exception e){
//            rows=0;
//        }
//        return rows;
        // in production level we logg the data to check if our program works fine
        // we check the console by console.log() /System.out.println() but sout is bad practice use logger library
        //performance of api also depends on printing of log
        // production pe and development pe there are different levels of log
/*TRACE (Lowest): Very fine-grained informational events, useful for tracing program execution.
DEBUG: Fine-grained informational events that are most useful for diagnosing problems.
INFO: Informational messages that highlight the progress of the application at a coarse-grained level.
WARN: Designates potentially harmful situations or unexpected events that aren't errors yet.
ERROR: Designates error events that might still allow the application to continue running*/


    }
    public Student getStudentById(int id){
        String query="select id,email,first_name,last_name,phone_no,active_yn from student where active_yn=1 and id=?";
        return jdbcTemplate.queryForObject(query,new StudentMapper(),id);
        // for one object we use queryforobject
        // multiple ke lia we use query usko list mai daalo loop lagao

    }
    //it is a 2 stepper process --> we are checking if same email present h(other than itself) kya if yes then dont update it
    // 3 scenarios
    // is present
    //is present but woh khudka hi h
    //is not present unique
    public boolean checkIfEmailExistsWithGivenId(String email,int id){
        String query="select count(id) as count from student where email=? and id<> ?";
        //sirf email karenge toh 2nd scenario would be missed hence combination of email and id
        /*and id<> ?	means exclude current student id
id <> ? means:
do not count the same record when updating*/
        Map<String,Object> result=jdbcTemplate.queryForMap(query,email,id);
        /*JdbcTemplate is a Spring class used to run SQL queries.
queryForMap() is used when:
✔ the query returns exactly one row
It converts that row into a Java Map.
Returns one row as a Map
Key = column name (count)
Value = count result
Map looks like:
{ count = 1 }
or
{ count = 0 }
         */
        return (long) result.get("count")>0;
    }
    public void update(String first_name, String last_name, String email, String phone_no,long id){
        String query="update student set first_name=? , last_name=? , email=? , phone_no=? where id=?";
        jdbcTemplate.update(query,first_name,last_name,email,phone_no,id);
    }
    public void delete(long id){
        String query="update student set active_yn=0 where id=?";
        jdbcTemplate.update(query,id);
    }
    public boolean checkIfIdIsPresent(long id){
        String query="select count(id) as count from student where id=?";
        Map<String,Object> result=jdbcTemplate.queryForMap(query,id);
        return (long) result.get("count")>0;
    }



}
