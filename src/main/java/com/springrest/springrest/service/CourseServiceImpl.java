package com.springrest.springrest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springrest.springrest.dao.CourseDao;
import com.springrest.springrest.entity.Course;

@Service
public class CourseServiceImpl implements CourseService {

	@Autowired
	private CourseDao courseDao;

	// List<Course> list;

	public CourseServiceImpl() {
//		list = new ArrayList<>();
//		list.add(new Course(1, "Java course", "This is a java course"));
//		list.add(new Course(2, "Spring boot course", "This is a spring boot course"));

	}

	@Override
	public List<Course> getCourses() {
		// return list;
		return courseDao.findAll();
	}

	@Override
	public Course getCourses(long courseId) {
//		Course c = null;
//
//		for (Course course : list) {
//
//			if (course.getId() == courseId) {
//				c = course;
//				break;
//			}
//
//		}
		 return courseDao.findById(courseId)
		            .orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));	}

	@Override
	public Course addCourse(Course course) {
//		list.add(course);
		return courseDao.save(course);
	}

	@Override
	public Course updateCourse(Course course) {
//		list.add(course);
		return courseDao.save(course);
	}

	@Override
	public void deleteCourse(long parseLong) {
//		list.remove(course);
		
		//Course course = courseDao.getOne(parseLong);
		
		courseDao.deleteById(parseLong);
	}

}
