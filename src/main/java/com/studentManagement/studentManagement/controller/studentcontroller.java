package com.studentManagement.studentManagement.controller;

import com.studentManagement.studentManagement.Exceptions.EmailAlreadyExistsException;
import com.studentManagement.studentManagement.Exceptions.IdDoesNotExistsException;
import com.studentManagement.studentManagement.Exceptions.InvalidEmailException;
import com.studentManagement.studentManagement.model.Student;
import com.studentManagement.studentManagement.service.studentservice;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;
import java.util.Map;


@RestController
@CrossOrigin(origins = "*")
public class studentcontroller {
    private static Logger logger = LoggerFactory.getLogger(studentcontroller.class);
    /*private: The logger instance is only accessible within the StudentController class, preventing other classes from directly using or modifying it.
static: A single logger instance is created and shared by all instances (objects) of the StudentController class. This is efficient because logging configuration is generally the same for all instances of a given class, and there is no need to create a new logger for every object.
Logger: This is the type of the logger object, typically an interface from a logging facade like SLF4J (Simple Logging Facade for Java).
logger: This is the variable name for the logger instance.
LoggerFactory.getLogger(studentcontroller.class): This static method call is from the LoggerFactory utility class (again, usually from SLF4J). It retrieves or creates a Logger instance with the name corresponding to the fully qualified name of the StudentController class. This naming convention allows logging frameworks (like Logback or Log4j2, which are often the underlying implementations) to configure log levels and output destinations on a per-class basis.
Usage
Once initialized, the logger variable can be used throughout the StudentController class to log messages at different levels, such as info(), error(), debug(), or warn():
*/
    //application.properties is space sensitive

@Autowired
studentservice studentservice;
    @GetMapping("/students")
    public List<Student> get(){
        return studentservice.get();
    }

    @PostMapping("/students")
    public ResponseEntity<Map<String,String>> add(@RequestBody  Student student) {
        //json ke keys aur java ke objects match honge toh controller will convert json to object
//        int noOfRowsAffected=studentservice.add(student);
//        if(noOfRowsAffected==0){
//            return ResponseEntity.badRequest().body("some error has occured!!");
//        }
//        else{
//            return ResponseEntity.ok().body("inserted successfully");
//        }
        // body mai wahi wrapper class ka bhjenge
        /*ResponseEntity is a Spring class used to represent the entire HTTP response.
        It allows you to control:
        HTTP status code (200, 201, 400, 404, etc.)
        Response body (data you send back)
        HTTP headers
        without responseEntity you have No control over errors or headers
         */
        try {
            logger.debug("came to controller");
            studentservice.add(student);
            // return ResponseEntity.ok().body("inserted successfully");
            //response entity ke andar it should be valid json (key-value pair) instead of just a string
            //otherwise on frontend it would not be able to parse the string into json
            return ResponseEntity.ok().body(Map.of("body", "inserted successfully"));

        } catch (DuplicateKeyException e) {
            logger.error("Duplicate");
            return ResponseEntity.badRequest().body(Map.of("body", "Duplicate value-Already exists"));
        }
        catch(InvalidEmailException e){
            logger.error("email is invalid");
            return ResponseEntity.badRequest().body(Map.of("body", e.getMessage()));
        }
        catch (Exception e) {
            logger.error("some-other error");
            return ResponseEntity.badRequest().body(Map.of("body", "some error has occured!!"));
        }
    }
//validations should be at both levels -> frontend and backend both
// if we add vallidators in frontend but in postman add new entity with bad email it will successfully insert
        //therefore in backend we can use regex for vallidators
        // we can check / debug using debug (right mai run ke) to see json aaya h ki nhi
        // for frontend we can use network and console for debugging
//data ka golden source should be your backend instead of frontend to prevent lost updates as database m changes hue but frontend pe abtak not visible
        @GetMapping("/students/{id}")
        //path variable ko map karna padega
        //path m joh bhi id naam ka variable h usko extract karo path m se and keep it in name in parameter of function
        public ResponseEntity<?> getStudentById(@PathVariable(name = "id") int id){
            logger.info("ID-{}",id);
            //you print like this in terms of logger
            //return studentservice.getStudentById(id);
            // for when the id would not exist
            try{
                 Student s=studentservice.getStudentById(id);
                 return  ResponseEntity.ok().body(s);
            }
            catch(EmptyResultDataAccessException e){
                logger.error("id doesnt exists in database");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("body","id "+id+" not found"));
            }
            catch(Exception e){
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("body","some error occured"));
            }
        }
        // in generics <?> / <Object> this is wild card route anything can come here
    // can return student ka object and map also

        @PutMapping("/students/{id}")
        public ResponseEntity<Map<String,String>> update(@PathVariable(name = "id") int id, @RequestBody Student student){
        try{
            logger.debug("update runs");
            studentservice.update(id,student);
            return ResponseEntity.ok().body(Map.of("body", "updated successfully"));

        }
        catch(EmailAlreadyExistsException e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("body",e.getMessage()));

        }
        catch(Exception e){
            logger.error("some error occur");
            return ResponseEntity.badRequest().body(Map.of("body", "not inserted"));
        }
        }
        @PatchMapping("/students/{id}")
        public ResponseEntity<Map<String,String>> delete(@PathVariable(name = "id") int id,@RequestBody Student student){
        try{
        studentservice.delete(id);
        return ResponseEntity.ok().body(Map.of("body", "deleted successfully"));
        }
        catch(IdDoesNotExistsException e){
            return ResponseEntity.badRequest().body(Map.of("body", e.getMessage()));

        }
        catch(Exception e){
            logger.error("some error occur");
            return ResponseEntity.badRequest().body(Map.of("body", "error occured"));
        }
        }

}
