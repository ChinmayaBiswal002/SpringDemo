package demo.Service;

import demo.controller.StudentController;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import demo.Entity.Student;
import demo.Repository.StudentRepository;
import demo.dao.StudentDao;
import demo.dto.Studentdto;
@Service
public class StudentImpl implements StudentService {
	
	@Autowired
	StudentDao dao;
	@Autowired
	private StudentRepository repository;

//	StudentImpl(StudentController studentController) {
//		this.studentController = studentController;
//	}
//	
//	@Override
//	public Optional save(Studentdto studentdto) {
//		Student stu=repository.save(convertdto(studentdto));
//		return Optional.ofNullable(stu);
				
//this code reponsible to store data in DB
	//}
//	@Override
//	public Optional fetchOne(int id) {
//		return repository.findById(id);
//		
//	}
	@Override
	public List<Student>fetchAll(){
		return repository.findAll();
		
	}
	@Override
	public Optional<Student> update(int id,String name) {
		Optional<Student> st=repository.findById(id);
			Student st1=st.get();
			st1.setName(name);
		Student update=repository.save(st1);
		return st;
		
	}
	
	public Student convertdto(Studentdto studentdto) {
		Student student=new Student();
		BeanUtils.copyProperties(studentdto, student);
		return student;
	}
	@Override
	public Optional<Student> fetchOne(Integer id) {
		Student st=dao.getOne(id);
		return Optional.ofNullable(st);
			
	}
	@Override
	public void deleteService(Integer Id) {
		dao.getDelete(Id);		
	}
	@Override
	public List<Student> getAllByGreaterThanAgeService(Integer age) {
		return dao.getAllByGreaterThanAgeDao(age);
		
	}
	@Override
	public List<Student> getAllByAgeService(Integer age) {
		return dao.getAllByAgeDAO(age);
		
	}
	@Override
	public List<Student> getAllByNameService(String name) {
		return dao.getAllByNameDao(name);
		
	}
	@Override
	public String CustomSaveService(int id, String name, int age) {
	return dao.customsaveDao(id, name, age);
	}
	@Override
	public String CustomUpdateService(int id, String name) {
		return dao.customupdateDao(id, name);
		
	}
	@Override
	public Optional<Student> save(Studentdto dto) {
		Student st=dao.save(convertdto(dto));
		return Optional.ofNullable(st);
	}
	

}
