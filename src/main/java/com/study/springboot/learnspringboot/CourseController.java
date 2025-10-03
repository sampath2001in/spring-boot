/**
 * 
 */
package com.study.springboot.learnspringboot;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 
 */

@RestController
public class CourseController {

	// /course http://localhost:8080/course
	
	@RequestMapping("/courses")
	public List<Course> retrieveAllCourses() {
		return Arrays.asList(
					new Course(1, "Java", "Learn Java"),
					new Course(2, "ML", "Learn ML"),
					new Course(3, "AWS", "Learn AWS"),
					new Course(4, "Spring and boot", "Learn Spring")
				);
	}

}
