package com.studentManagement.studentManagement.mapper;

import com.studentManagement.studentManagement.model.Student;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentMapper implements RowMapper<Student> {
    //there are 2 types of rowmapper implement <T> with generic
    //other one is swing one


    @Override
    public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
        Student student=new Student();
        long id=rs.getLong("id");
        //column label is the name of the column while column index is index of column
        String email=rs.getString("email");
        String phone_no=rs.getString("phone_no");
        String first_name=rs.getString("first_name");
        String last_name=rs.getString("last_name");
        int active_yn=rs.getInt("active_yn");
        student.setId(id);
        student.setEmail(email);
        student.setActive_yn(active_yn);
        student.setFirst_name(first_name);
        student.setLast_name(last_name);
        student.setPhone_no(phone_no);
        return student;

    }
}
