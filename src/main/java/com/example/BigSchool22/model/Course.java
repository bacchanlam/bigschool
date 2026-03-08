package com.example.BigSchool22.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "course")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "lecture_name", nullable = false)
    private String lectureName;

    @Column(name = "place", nullable = false)
    private String place;

    @Column(name = "category_name", nullable = false)
    private String categoryName;

    @Column(name = "start_date", nullable = false)
    private LocalDateTime startDate;

    // Constructors
    public Course() {}

    public Course(String lectureName, String place, String categoryName, LocalDateTime startDate) {
        this.lectureName = lectureName;
        this.place = place;
        this.categoryName = categoryName;
        this.startDate = startDate;
    }

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getLectureName() { return lectureName; }
    public void setLectureName(String lectureName) { this.lectureName = lectureName; }

    public String getPlace() { return place; }
    public void setPlace(String place) { this.place = place; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public LocalDateTime getStartDate() { return startDate; }
    public void setStartDate(LocalDateTime startDate) { this.startDate = startDate; }
}