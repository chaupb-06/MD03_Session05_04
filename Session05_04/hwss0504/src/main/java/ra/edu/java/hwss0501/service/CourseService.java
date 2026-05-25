package ra.edu.java.hwss0501.service;

import ra.edu.java.hwss0501.model.dto.response.CourseResponseV2;
import ra.edu.java.hwss0501.model.dto.response.PageResponse;
import ra.edu.java.hwss0501.model.entity.Course;
import ra.edu.java.hwss0501.model.entity.CourseStatus;

import java.util.List;

public interface CourseService {
    List<Course> insertListCourse(List<Course> list);
    PageResponse<CourseResponseV2> getPageCourseByStatusV2(Integer page, Integer size, String sortBy, String orderBy, CourseStatus status);
}
