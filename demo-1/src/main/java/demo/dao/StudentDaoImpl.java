package demo.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import demo.Entity.Student;
import demo.GlobalException.InvalidId;
import demo.Repository.StudentRepository;

@Repository
public class StudentDaoImpl implements StudentDao {
	@Autowired
	StudentRepository repository;

	@Override
	public Student save(Student st) {
		Student s = repository.save(st);
		return s;

	}
	
	
	
	
	
	

	@Override
	public List<Student> getAllByAgeDAO(Integer age) {
		return repository.getAllByAge(age);

	}

	@Override
	public List<Student> getAllByNameDao(String name) {
		return repository.getAllByName(name);
	}

	@Override
	public List<Student> getAllByGreaterThanAgeDao(Integer age) {
		return repository.findByAgeGreaterThan(age);
	}

	@Override
	public void getDelete(Integer id) {
		repository.deleteById(id);
	}

	@Override
	public Student getUpdate(Student s) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Student> gelAll() {
		return repository.findAll();
	}







	@Override
	public Student getOne(Integer id) {
		return repository.findById(id).orElseThrow(()->new InvalidId("invlid id"));
	}







	@Override
	public String customsaveDao(int id, String name, int age) {
		 repository.customSave(id, name, age);
		return "saved";
	}







	@Override
	public String customupdateDao(int id, String name) {
		int update=repository.customUpdate(id, name);
		if(update!=0) {
			return"update";
		}else {
			return "not updated";
		}
	}


}
