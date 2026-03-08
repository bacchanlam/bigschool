package com.example.BigSchool22.service;

import com.example.BigSchool22.model.Course;
import com.example.BigSchool22.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    // Lấy tất cả khóa học
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    // Lấy các khóa học sắp tới
    public List<Course> getUpcomingCourses() {
        return courseRepository.findByStartDateAfterOrderByStartDateAsc(LocalDateTime.now());
    }

    // Lưu / cập nhật khóa học
    public void saveCourse(Course course) {
        courseRepository.save(course);
    }

    // Lấy khóa học theo ID
    public Course getCourseById(Integer id) {
        return courseRepository.findById(id).orElse(null);
    }

    // Xóa khóa học
    public void deleteCourse(Integer id) {
        courseRepository.deleteById(id);
    }

    // Tìm kiếm
    public List<Course> searchCourses(String keyword) {
        return courseRepository.searchByKeyword(keyword);
    }
}