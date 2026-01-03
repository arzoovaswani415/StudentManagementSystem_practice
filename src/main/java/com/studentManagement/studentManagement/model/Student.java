package com.studentManagement.studentManagement.model;

public class Student {
    Long id;
    String first_name;
    String last_name;
    String email;
    String phone_no;
    int active_yn;

    public Student(Long id, String first_name, String last_name, String email, String phone_no, int active_yn) {
        this.id = id;
        this.first_name = first_name;
        this.last_name = last_name;
        this.email = email;
        this.phone_no = phone_no;
        this.active_yn = active_yn;
    }

    public Student() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirst_name() {
        return first_name;
    }

    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    public String getLast_name() {
        return last_name;
    }

    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone_no() {
        return phone_no;
    }

    public void setPhone_no(String phone_no) {
        this.phone_no = phone_no;
    }

    public int getActive_yn() {
        return active_yn;
    }

    public void setActive_yn(int active_yn) {
        this.active_yn = active_yn;
    }
}
