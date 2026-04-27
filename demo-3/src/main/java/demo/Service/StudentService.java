package demo.Service;

import java.util.Optional;

import demo.Entity.StudentEntity;
import demo.dto.StudentDto;

public interface StudentService {
	Optional<StudentEntity> save(StudentDto st);

//	Optional<StudentEntity> fetchOne(Integer id);
}
