package com.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.model.Student;
import com.repository.StudentRepository;

@Service
public class StudentService 
{
	@Autowired
	private StudentRepository studentRepository;
	
	public void saveStudent(Student student)
	{
		this.studentRepository.save(student);
	}
	
	public List<Student> getAllStudents()
	{
		return this.studentRepository.findAll();
	}
	
	public Optional<Student> getStudentById(int id)
	{
		return this.studentRepository.findById(id);
	}
	
	public void deleteStudentById(int id)
	{
		this.studentRepository.deleteById(id);
	}
}
