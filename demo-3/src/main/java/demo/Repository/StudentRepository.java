package demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import demo.Entity.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity, Integer>{

}
