package demo.dao;

import java.util.List;

import demo.Entity.Student;

public interface StudentDao {
 Student save(Student st);
 Student getOne(Integer id);
 
 List<Student>getAllByAgeDAO(Integer age);
 List<Student>getAllByNameDao(String name);
 List<Student>getAllByGreaterThanAgeDao(Integer age);
 
 
 void getDelete(Integer id);
 Student getUpdate(Student s);
 List<Student>gelAll();
 
 String customsaveDao(int id,String name,int age);
 String customupdateDao(int id,String name);
 
}
