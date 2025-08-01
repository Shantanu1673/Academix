package com.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.model.Course;
import com.repository.CourseRepository;

@Service
public class CourseService 
{
	@Autowired
	private CourseRepository courseRepository;
	
	public void saveCourse(Course course)
	{
		this.courseRepository.save(course);
	}
	
	public List<Course> getAllCourses()
	{
		return this.courseRepository.findAll();
	}
	
	public Optional<Course> getCourseById(int id)
	{
		return this.courseRepository.findById(id);
	}
	
	public void deleteCourseById(int id)
	{
		this.courseRepository.deleteById(id);
	}
}
