package demo;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import org.apache.catalina.startup.ClassLoaderFactory.Repository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.data.domain.Sort;

import demo.Entity.StudentEntity;
import demo.Repository.StudentRepository;

@SpringBootApplication
public class Demo3Application {
	private final StudentRepository repository;
	
	
	
	public Demo3Application(StudentRepository repository) {
		this.repository = repository;
	}



	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(Demo3Application.class, args);
		System.out.println("IOC created...");
		StudentRepository repo=context.getBean(StudentRepository.class);
		
		
		
		
		
		
		//get student
//		StudentEntity st1=repo.findById(101).orElseThrow(()->new RuntimeException ("invalid id"));
//		System.out.println(st1.getName());
		
		
		
		
		
		
		
		//save Student
//		StudentEntity st=new StudentEntity();
//		st.setId(101);
//		st.setName("abir");
//		st.setAge(30);
//		StudentEntity save=repo.save(st);
//		if(save!=null) System.out.println("saved!!!");
		
		
		//SAVE ALL
//		StudentEntity st=new StudentEntity();
//		st.setId(102);
//		st.setName("amit");
//		st.setAge(25);
//		
//		StudentEntity st1=new StudentEntity();
//		st1.setId(103);
//		st1.setName("bubbly");
//		st1.setAge(19);
//		
//		StudentEntity st2=new StudentEntity();
//		st2.setId(104);
//		st2.setName("supra");
//		st2.setAge(89);
//		
//		List<StudentEntity>l=repo.saveAll(Arrays.asList(st,st1,st2));
//		if(l!=null) System.out.println("saved all!!!");
		
		//fetch all
//		List<StudentEntity>l1=repo.findAll();
//		for (StudentEntity s1 : l1) {
//			System.out.println("id= "+s1.getId()+"name= "+ s1.getName()+"age= "+s1.getAge());
//		}
		
		//update 
//		StudentEntity s3=repo.findById(102).orElseThrow(()->new RuntimeException("invalid id"));
//		s3.setName("gulabo");
//		StudentEntity update=repo.save(s3);
//		if(update!=null) System.out.println("updated");
		
		
		//sort by age asc
//		List<StudentEntity>l1=repo.findAll(Sort.by("age"));
//		for (StudentEntity s1 : l1) {
//			System.out.println(s1.getId()+""+ s1.getName()+""+s1.getAge());
//		}
		
//		//sort by age desc
//		List<StudentEntity>l1=repo.findAll(Sort.by("age").descending());
//		for (StudentEntity s1 : l1) {
//			System.out.println(s1.getId()+""+ s1.getName()+""+s1.getAge());
//		}
		
	}
	

}
