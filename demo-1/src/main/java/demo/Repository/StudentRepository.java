package demo.Repository;

import java.beans.Transient;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import demo.Entity.Student;
import jakarta.transaction.Transactional;


@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
	
List<Student>findByAgeGreaterThan(Integer age);
List<Student>getAllByName(String name);
List<Student>getAllByAge(Integer age);
@Modifying
@Transactional
@Query(value= "UPDATE Student s set s.name=:name where s.id=:id")
int customUpdate(@Param("id") int id,@Param("name") String name) ;
	


@Modifying
@Transactional
@Query(value="INSERT into student (id,name,age) values(:id,:name,:age)",nativeQuery=true)
void customSave(@Param("id")int id,@Param("name")String name,@Param("age") int age);
}
