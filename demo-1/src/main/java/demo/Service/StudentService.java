package demo.Service;

import java.util.List;
import java.util.Optional;

import demo.Entity.Student;
import demo.dto.Studentdto;

public interface StudentService {
//Optional<Student> save(Studentdto student);
Optional<Student>fetchOne(Integer Id);
List<Student>fetchAll();
void deleteService(Integer Id);
//Optional<Student>updateService();

Optional<Student>save(Studentdto dto);


Optional<Student>update(int id,String name);

List<Student> getAllByGreaterThanAgeService(Integer age);
List<Student> getAllByAgeService(Integer age);
List<Student> getAllByNameService(String name);


String CustomSaveService(int id,String name,int age);
String CustomUpdateService(int id,String name);


}
