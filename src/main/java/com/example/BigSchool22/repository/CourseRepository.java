package com.example.BigSchool22.repository;

import com.example.BigSchool22.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Integer> {

    // Lấy các khóa học sắp tới (start_date > hiện tại)
    List<Course> findByStartDateAfterOrderByStartDateAsc(LocalDateTime now);

    // Tìm kiếm theo tên giảng viên hoặc danh mục
    @Query("SELECT c FROM Course c WHERE c.lectureName LIKE %:keyword% OR c.categoryName LIKE %:keyword%")
    List<Course> searchByKeyword(String keyword);
}