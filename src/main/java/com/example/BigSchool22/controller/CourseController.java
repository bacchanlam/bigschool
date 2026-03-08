package com.example.BigSchool22.controller;

import com.example.BigSchool22.model.Course;
import com.example.BigSchool22.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

@Controller
public class CourseController {

    @Autowired
    private CourseService courseService;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    // ===== HOME: Khóa học sắp tới =====
    @GetMapping({"/", "/home"})
    public String home(Model model) {
        List<Course> upcomingCourses = courseService.getUpcomingCourses();
        model.addAttribute("courses", upcomingCourses);
        return "home/index";
    }

    // ===== YC1: Danh sách tất cả khóa học =====
    @GetMapping("/courses")
    public String listCourses(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        List<Course> courses;
        if (keyword != null && !keyword.trim().isEmpty()) {
            courses = courseService.searchCourses(keyword.trim());
        } else {
            courses = courseService.getAllCourses();
        }
        model.addAttribute("courses", courses);
        model.addAttribute("keyword", keyword);
        return "courses/list";
    }

    // ===== YC2: Form thêm khóa học =====
    @GetMapping("/courses/create")
    public String showCreateForm(Model model) {
        model.addAttribute("course", new Course());
        model.addAttribute("errors", null);
        return "courses/form";
    }

    @PostMapping("/courses/create")
    public String createCourse(
            @RequestParam("lectureName") String lectureName,
            @RequestParam("place") String place,
            @RequestParam("startDate") String startDate,
            @RequestParam("categoryName") String categoryName,
            Model model) {

        // Validate
        boolean hasError = false;
        Course course = new Course();

        if (lectureName == null || lectureName.trim().isEmpty()) {
            model.addAttribute("errLectureName", "Tên giảng viên không được để trống");
            hasError = true;
        } else {
            course.setLectureName(lectureName.trim());
        }

        if (place == null || place.trim().isEmpty()) {
            model.addAttribute("errPlace", "Nơi học không được để trống");
            hasError = true;
        } else {
            course.setPlace(place.trim());
        }

        if (startDate == null || startDate.trim().isEmpty()) {
            model.addAttribute("errStartDate", "Ngày bắt đầu không được để trống");
            hasError = true;
        } else {
            try {
                LocalDateTime dateTime = LocalDateTime.parse(startDate.trim(), FORMATTER);
                course.setStartDate(dateTime);
            } catch (DateTimeParseException e) {
                model.addAttribute("errStartDate", "Định dạng ngày không hợp lệ (dd/MM/yyyy HH:mm)");
                hasError = true;
            }
        }

        if (categoryName == null || categoryName.trim().isEmpty()) {
            model.addAttribute("errCategoryName", "Danh mục không được để trống");
            hasError = true;
        } else {
            course.setCategoryName(categoryName.trim());
        }

        if (hasError) {
            model.addAttribute("course", course);
            model.addAttribute("inputLectureName", lectureName);
            model.addAttribute("inputPlace", place);
            model.addAttribute("inputStartDate", startDate);
            model.addAttribute("inputCategoryName", categoryName);
            return "courses/form";
        }

        courseService.saveCourse(course);
        return "redirect:/home";
    }

    // ===== YC3: Sửa khóa học =====
    @GetMapping("/courses/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model) {
        Course course = courseService.getCourseById(id);
        if (course == null) {
            return "redirect:/courses";
        }
        // Format lại startDate để hiển thị trong form
        String formattedDate = course.getStartDate().format(FORMATTER);
        model.addAttribute("course", course);
        model.addAttribute("formattedStartDate", formattedDate);
        return "courses/edit";
    }

    @PostMapping("/courses/edit/{id}")
    public String updateCourse(
            @PathVariable Integer id,
            @RequestParam("lectureName") String lectureName,
            @RequestParam("place") String place,
            @RequestParam("startDate") String startDate,
            @RequestParam("categoryName") String categoryName,
            Model model) {

        Course course = courseService.getCourseById(id);
        if (course == null) {
            return "redirect:/courses";
        }

        boolean hasError = false;

        if (lectureName == null || lectureName.trim().isEmpty()) {
            model.addAttribute("errLectureName", "Tên giảng viên không được để trống");
            hasError = true;
        } else {
            course.setLectureName(lectureName.trim());
        }

        if (place == null || place.trim().isEmpty()) {
            model.addAttribute("errPlace", "Nơi học không được để trống");
            hasError = true;
        } else {
            course.setPlace(place.trim());
        }

        if (startDate == null || startDate.trim().isEmpty()) {
            model.addAttribute("errStartDate", "Ngày bắt đầu không được để trống");
            hasError = true;
        } else {
            try {
                LocalDateTime dateTime = LocalDateTime.parse(startDate.trim(), FORMATTER);
                course.setStartDate(dateTime);
            } catch (DateTimeParseException e) {
                model.addAttribute("errStartDate", "Định dạng ngày không hợp lệ (dd/MM/yyyy HH:mm)");
                hasError = true;
            }
        }

        if (categoryName == null || categoryName.trim().isEmpty()) {
            model.addAttribute("errCategoryName", "Danh mục không được để trống");
            hasError = true;
        } else {
            course.setCategoryName(categoryName.trim());
        }

        if (hasError) {
            model.addAttribute("course", course);
            model.addAttribute("formattedStartDate", startDate);
            return "courses/edit";
        }

        courseService.saveCourse(course);
        return "redirect:/home";
    }

    // ===== YC4: Xóa khóa học =====
    @GetMapping("/courses/delete/{id}")
    public String deleteCourse(@PathVariable Integer id) {
        courseService.deleteCourse(id);
        return "redirect:/courses";
    }
}
