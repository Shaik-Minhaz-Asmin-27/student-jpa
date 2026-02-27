package com.jpa.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.net.Authenticator.RequestorType;
import java.util.List;
import com.jpa.entity.Student;
import com.jpa.repository.StudentRepository;

@Service
public class StudentService {
	
	@Autowired
	StudentRepository repo;
	
	public Student addStudent(Student s) {
		return repo.save(s);
		
	}
	
	public List<Student> getAllStudents() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}
	public Student getById(long id) {
		return repo.getById(id);
	}

	public List<Student> getByName(String field) {
		// TODO Auto-generated method stub
		return repo.getByName(field);
	}

	public Student updateStudent(long id, Student s) {
		// TODO Auto-generated method stub
		Student us =getById(id);
		us.setName(s.getName());
		us.setCourse(s.getCourse());
		us.setEmail(s.getEmail());
		return repo.save(us);
	}

	public void delete(long id) {
		// TODO Auto-generated method stub
		repo.deleteById(id);
		
	}

	public Page<Student> getPagination(int page, int size) {
		Pageable p = PageRequest.of(page, size);
		return repo.findAll(p);
	}

	public Iterable<Student> sortStudents(String field) {
		
		return repo.findAll(Sort.by(Sort.Direction.ASC,field));
	}

}
