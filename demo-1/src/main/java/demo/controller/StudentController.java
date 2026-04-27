package demo.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import javax.annotation.processing.SupportedOptions;

import org.hibernate.annotations.DiscriminatorOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import demo.Entity.Student;
import demo.GlobalException.InvalidId;
import demo.Repository.StudentRepository;
import demo.Response.ResponseStructure;
import demo.Service.StudentService;
import demo.dto.Studentdto;

@RestController
public class StudentController {

//	@Autowired
//	private StudentRepository repo;
	@Autowired
	private StudentService service;

	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Student>> save(@RequestBody Studentdto studentdto) {
		Student student = service.save(studentdto).orElseThrow(() -> new RuntimeException("data not saved"));
		ResponseStructure<Student> res = new ResponseStructure<>();
		res.setStatusCode(201);
		res.setMsg("Successful.......");
		res.setDateTime(LocalDateTime.now());
		res.setData(student);
		return new ResponseEntity(res, HttpStatus.ACCEPTED);
	}

//Query parameter->used in sorting,searching,filter
	@GetMapping("/getOne")
	public ResponseEntity<String> getOne(@RequestParam int id) {
		Student student = service.fetchOne(id).orElseThrow(() -> new RuntimeException("invalid id"));
		String msg = "welcome" + student.getName();

		return new ResponseEntity(msg, HttpStatus.ACCEPTED);

	}

	@ExceptionHandler
	public String exceptionHandle(Exception e) {
		return e.getMessage() + "Exception handled";
	}

//Path variable ->URI
//@GetMapping("/getone/{id}")
//public Student fetchStudent1(@PathVariable int id) {
//	Student student1=service.fetchOne(id).orElseThrow(()->new RuntimeException("INVALID ID"));
// return student1;
//}

//@GetMapping("/getone")
//public String fetchone(@RequestParam(defaultValue="Guest")String name) {
//	return "Welcome" + name;
//}
//
	@GetMapping("/getall")
	public List<Student> fetchAll() {
		List<Student> all = service.fetchAll();
		return all;
	}

//@PostMapping("/login")
//public String  login() {
//	return"this is login";
//	
//}
//@PutMapping("/home")
//public String  home() {
//	return"this is home";
//	
//}
//@PatchMapping("/profile")
//public String  profile() {
//	return"this is profile";
//	
//}
//@DeleteMapping("/logout")
//public String  logout() {
//	return"this is logout";
//	
//}

//@PostMapping("/customsave")
//public String customSave(@RequestParam int id,@RequestParam String name,@RequestParam int age) {
//	repo.customSave(id, name, age);
//	return "saved";
//}

//@PutMapping("/updatee")
//public String customUpdatee(@RequestParam int id,@RequestParam String name) {
//	int update= repo.customUpdate(id, name);
//	if(update!=0) {
//		return "updated";
//	}else {
//		return "not updated";
//	}
//}

	@GetMapping("/getByAge")
	public List<Student> getAllByAge(@RequestParam Integer age) {
		List<Student> l = service.getAllByAgeService(age);
		return l;
	}

	@GetMapping("/getByGreaterAge")
	public List<Student> getByGreaterAge(@RequestParam Integer age) {
		List<Student> l = service.getAllByGreaterThanAgeService(age);
		return l;
	}

	@GetMapping("/getByName")
	public List<Student> getAllByAge(@RequestParam String name) {

		List<Student> l = service.getAllByNameService(name);
		return l;

	}

//@PostMapping("/queryBy")
//public List<Student>dynamic(@RequestBody Student student){
//	Example<Student>of=Example.of(student);
//	return repo.findAll(of);
//}

}
