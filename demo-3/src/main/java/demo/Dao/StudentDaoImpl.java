package demo.Dao;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import demo.Entity.StudentEntity;
import demo.Repository.StudentRepository;

@Repository
public class StudentDaoImpl implements StudentDao{
	@Autowired
	StudentRepository repo;
	
	
@Override
public StudentEntity save(StudentEntity s) {
	StudentEntity s1= repo.save(s);
	return s1;
}
}
