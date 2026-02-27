package com.jpa.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jpa.entity.Student;
import com.jpa.service.StudentService;

@RequestMapping("/students")
@CrossOrigin(origins="http://localhost:5173")
@RestController
public class StudentController {
	
	@Autowired
	private StudentService service;
	
	@PostMapping
	public Student add(@RequestBody Student s) {
		return service.addStudent(s);
	}
	@GetMapping
	public List<Student> getAll(){
		return service.getAllStudents();
	}
	@GetMapping("/{id}")
	public Student getById(@PathVariable long id) {
		return service.getById(id);
	}
	@GetMapping("/getname")
	public List<Student> getName(@RequestParam String field){
		return service.getByName(field);
	}
	@PutMapping("/{id}")
	public Student updateStudent(
	        @PathVariable Long id,
	        @RequestBody Student s    // ✅ FIX
	) {
	    return service.updateStudent(id, s);
	}
	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable long id) {
		service.delete(id);
		return "Student Succesfully deleted....";
		
	}
	@GetMapping("/pagination")
	public  Page<Student> getStudentsWithPagination(@RequestParam int page,@RequestParam int size){
		return service.getPagination(page,size);
	}
	@GetMapping("/sorting")
	public Iterable<Student> sorting(@RequestParam String field){
		return service.sortStudents(field);
	}
}
