package demo.Service;

import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import demo.Dao.StudentDao;
import demo.Entity.StudentEntity;
import demo.Repository.StudentRepository;
import demo.dto.StudentDto;
@Service
public class ServiceImpl implements StudentService{
	@Autowired
	StudentDao dao;
	

	@Override
	public Optional<StudentEntity> save(StudentDto dto) {
		StudentEntity st1=dao.save(convertDto(dto));
		return Optional.ofNullable(st1);
	}
	
//	@Override
//	public Optional<StudentEntity> fetchOne(Integer id) {
//		return dao.findById(id);
//	}
	public StudentEntity convertDto(StudentDto dto) {
		StudentEntity student=new StudentEntity();
//		st.setId(dto.getId());
//		st.setName(dto.getName());
//		st.setAge(dto.getAge());
		BeanUtils.copyProperties(dto, student);
		return student;
		
	}






}
