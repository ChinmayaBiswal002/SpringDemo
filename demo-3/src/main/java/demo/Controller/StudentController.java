package demo.Controller;

import java.util.Optional;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

//import demo.Entity.Student;
import demo.Entity.StudentEntity;
import demo.Repository.StudentRepository;
import demo.Response.ResponseStructure;
import demo.Service.StudentService;
import demo.dto.StudentDto;

@RestController
public class StudentController {
	
@Autowired
//StudentRepository repo;
private StudentService service;


//@PostMapping("/save")
//public StudentEntity save( @RequestBody StudentDto st) {
//	return service.save(st).orElseThrow(()->new RuntimeException("invalid id"));
//	ResponseStructure<StudentEntity>res=new ResponseStructure<>();
//	res.setStatusCode(200);
//	res.setMsg("Successful.......");
//	res.setData(st);
//}

//@GetMapping("/getOne/{id}")
//public StudentEntity getOne(@PathVariable Integer id) {
//    return service.fetchOne(id)
//        .orElseThrow(() -> new RuntimeException("invalid id"));
//} 
 
	

}


