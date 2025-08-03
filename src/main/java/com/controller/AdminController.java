package com.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.model.Course;
import com.model.Student;
import com.service.CourseService;
import com.service.StudentService;

@Controller
@RequestMapping("/admin")
public class AdminController 
{

    
	@Autowired
	private StudentService studentService;
	
	@Autowired
	private CourseService courseService;

	//*********************STUDENT MANAGEMENT*********************//
	
	@GetMapping("/students")
	public String viewAllStudents(Model model)
	{
		model.addAttribute("students", studentService.getAllStudents());
		return "admin/students";
	}
	
	@GetMapping("/student/edit/{id}")
	public String editStudent(@PathVariable("id") int id,Model model)
	{
		Optional<Student> student = studentService.getStudentById(id);
		model.addAttribute("student", student);
		model.addAttribute("courses", courseService.getAllCourses());
		return "admin/edit-student";
	}
	
	@PostMapping("/student/update")
	public String updateStudent(@ModelAttribute("student") Student student)
	{
		studentService.saveStudent(student);
		return "redirect:/admin/students";
	}
	
	@GetMapping("/student/delete/{id}")
	public String deleteStudent(@PathVariable("id")int id)
	{
		studentService.deleteStudentById(id); 
		return "redirect:/admin/students";
	}
	
	//*********************COURSE MANAGEMENT*********************//
	
	@GetMapping("/courses")
	public String viewAllCourses(Model model)
	{
		model.addAttribute("courses", courseService.getAllCourses());
		return "admin/courses";
	}
	
	@GetMapping("/course/add")
	public String showAddCourseForm(Model model)
	{
		model.addAttribute("course", new Course());
		return "admin/add-course"; 
	}
	
	@PostMapping("/course/save")
	public String saveCourse(@ModelAttribute("course") Course course)
	{
		courseService.saveCourse(course);
		return "redirect:/admin/courses";
	}
	
	@GetMapping("/course/delete/{id}")
	public String deleteCourse(@PathVariable("id")int id)
	{
		courseService.deleteCourseById(id);
		return "redirect:/admin/courses";
	}
}
