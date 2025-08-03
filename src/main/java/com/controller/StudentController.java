package com.controller;

import java.io.File;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.model.Course;
import com.model.Student;
import com.service.CourseService;
import com.service.StudentService;

import jakarta.servlet.http.HttpServletRequest;

@Controller

public class StudentController 
{
	@Autowired
	private StudentService studentService;
	
	@Autowired
	private CourseService courseService;
	
	@GetMapping("/")
    public String home() 
	{
        return "home";
    }
	
	@GetMapping("/student/")
	public String redirectToStudentHome()
	{
	    return "redirect:/student/courses";
	}
	
	@GetMapping("/student/register")
	public String showRegisterationForm(Model model)
	{
		model.addAttribute("student", new Student());
		model.addAttribute("courses", courseService.getAllCourses());
		return "student/register";
	}
	
	@PostMapping("/save")
	public String saveStudent(@ModelAttribute("student") Student student,
							  @RequestParam("resume") MultipartFile file,
							  HttpServletRequest request,
							  Model model)
	{
		if(!file.isEmpty())
		{
			String uploadDir = request.getServletContext().getRealPath("/") + "uploads/";
			File uploadFolder = new File (uploadDir);
			if(!uploadFolder.exists()) uploadFolder.mkdirs();
			
			String fileName = file.getOriginalFilename();
				try {
					file.transferTo(new File(uploadDir + fileName));
					student.setResumeFileName(fileName);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					model.addAttribute("message", "Resume upload failed...");
					return "student/register";
				}
		}
		
			studentService.saveStudent(student);
			model.addAttribute("message", "Registration Successful!...");
			return "redirect:/student/courses";
	}
	
	@GetMapping("/courses")
	public String viewCourses(Model model)
	{
		List<Course> courseList = courseService.getAllCourses();
		model.addAttribute("courses",courseList);
		return "student/courses";
	}
}
