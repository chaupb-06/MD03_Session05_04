package ra.edu.java.hwss0501.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.java.hwss0501.model.dto.response.ApiResponse;
import ra.edu.java.hwss0501.model.dto.response.CourseResponseV2;
import ra.edu.java.hwss0501.model.dto.response.PageResponse;
import ra.edu.java.hwss0501.model.entity.Course;
import ra.edu.java.hwss0501.model.entity.CourseStatus;
import ra.edu.java.hwss0501.service.CourseService;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;
    @Value("${pageSizeCourse}")
    private Integer size;
    @PostMapping("/init-courses")
    public ResponseEntity<ApiResponse<List<Course>>> initCourses() {
        List<Course> courses = new ArrayList<>();
        for (int i = 1; i <= 50; i++) {
            courses.add(new Course(null, "Khóa học " + i, "Mô tả chi tiết cho khóa học " + i));
        }
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Khởi tạo danh sách khóa học thành công!",
                courseService.insertListCourse(courses),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }
    @GetMapping("/v2")
    public ResponseEntity<ApiResponse<PageResponse<CourseResponseV2>>> getCourses(
        @RequestParam(name = "sortBy", defaultValue = "id") String sortBy,
        @RequestParam(name = "orderBy", defaultValue = "asc") String orderBy,
        @RequestParam(name = "page", defaultValue = "1") Integer page,
        @RequestParam(name = "status", defaultValue = "ACTIVE") CourseStatus status
    ) {
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Lấy danh sách khóa học với trạng thái "+ status + " trang " + page + " thành công!",
                courseService.getPageCourseByStatusV2(page - 1, size, sortBy, orderBy, status),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}
