package com.springrest.springrest.service;

import java.util.List;

import com.springrest.springrest.entity.Course;

public interface CourseService {
	public List<Course> getCourses();

	public Course getCourses(long courseId);

	public Course addCourse(Course course);

	public Course updateCourse(Course course);

	void deleteCourse(long parseLong);

	//public Course deleteCourse(Course course);

}
