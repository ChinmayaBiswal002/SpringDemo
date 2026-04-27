package demo;
import demo.Repository.StudentRepository;
import demo.Entity.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.data.domain.Sort;

import java.util.Arrays;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class Demo1Application {
//	private final StudentRepository studentRepository;
//
//	Demo1Application (StudentRepository studentRepository) {
//		this.studentRepository = studentRepository;
//	}

	
	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Demo1Application.class, args);
		System.out.println("IOC created...");
//	StudentRepository repository = context.getBean(StudentRepository.class);
	
		// save one data
//		Student student = new Student();
//		student.setId(109);
//		student.setName("abirchutiya");
//		student.setAge(30);
//		Student save = repository.save(student);
//		if(save!=null) System.out.println("Data Saved...");
//		
		// save data
//		Student s1 = new Student();
//		s1.setId(102);
//		s1.setName("chinmaya");
//		s1.setAge(22);
//		
//		Student s2 = new Student();
//		s2.setId(103);
//		s2.setName("rakesh");
//		s2.setAge(23);
//		
//		Student s3 = new Student();
//		s3.setId(104);
//		s3.setName("Amit");
//		s3.setAge(25);
//		
//		List<Student> saveAll = studentRepository.saveAll(Arrays.asList(s1,s2,s3));
//		if(saveAll!=null) System.out.println("Data Saved...");
//		
		// find by id
//		Student student = studentRepository.findById(101).orElseThrow(()->new RuntimeException("Invalid ID"));
//		System.out.println(student.getName());
		
		// delete by object
//		Student student = studentRepository.findById(101).orElseThrow(()->new RuntimeException("Invalid ID"));
//		studentRepository.delete(student);
//		System.out.println("Student deleted...");
		
		// delete by id
		//studentRepository.deleteById(101);
		
	//update a record
//	Student st=studentRepository.findById(102).orElseThrow(()->new RuntimeException("invalid id"));
//	st.setName("AbirA");
//	Student update=studentRepository.save(st);
//	if(update!=null) {
//		System.out.println("data updated");
//	}else System.out.println("data not updated");
//		
//		//select all
//	List<Student>list=studentRepository.findAll();
//	for(Student student:list) {
//		System.out.println(student.getId()+""+student.getName()+""+student.getAge());
//	}
//	
//	
//	//sorting based on age ascending order
//	List<Student>ascending=studentRepository.findAll(Sort.by("age"));
//	for(Student s:ascending) {
//		System.out.println(s.getName()+""+s.getAge());
//	}
//	
//	//sorting based on age descending order
//	List<Student>descending=studentRepository.findAll(Sort.by("age").descending());
//		for(Student s1:descending) {
//			System.out.println(`s1.getName()+""+s1.getAge());
//		}
		
		//sorting based on multiplefield 
//	List<Student>descending=studentRepository.findAll(Sort.by("age").ascending().and(Sort.by("name").descending()));
//	for(Student s2:descending) {
//		System.out.println(s2.getName()+""+s2.getAge());
//	}

	/*
	 when you use multipls fields,sorting works hierchically(priority-basedsorting):

👉 First field = primary sort
👉 Second field = secondary sort (only used when first field is same)
👉 And so on…
	 */
	
	}
}
