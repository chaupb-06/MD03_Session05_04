package ra.edu.java.hwss0501.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import ra.edu.java.hwss0501.model.dto.response.CourseResponseV2;
import ra.edu.java.hwss0501.model.dto.response.PageResponse;
import ra.edu.java.hwss0501.model.entity.Course;
import ra.edu.java.hwss0501.model.entity.CourseStatus;
import ra.edu.java.hwss0501.repository.CourseRepository;
import ra.edu.java.hwss0501.service.CourseService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;

    @Override
    public List<Course> insertListCourse(List<Course> list) {
        return courseRepository.saveAll(list);
    }

    @Override
    public PageResponse<CourseResponseV2> getPageCourseByStatusV2(Integer page, Integer size, String sortBy, String orderBy, CourseStatus status) {
        if (page < 0) {
            page = 0;
        }
        Sort sort;
        Pageable pageable;
        String field = (sortBy == null) ? "" : sortBy;
        switch(field) {
            case "title":
                sort = Sort.by("title");
                break;
            case "description":
                sort = Sort.by("description");
                break;
            default:
                sort = Sort.by("id");
                break;
        }
        String direction = (orderBy == null) ? "" : orderBy.toLowerCase().trim();
        switch(direction) {
            case "asc":
                sort = sort.ascending();
                break;
            case "desc":
            default:
                sort = sort.descending();
                break;
        }
        pageable = PageRequest.of(page, size, sort);
        Page<CourseResponseV2> dtoPage = courseRepository.findAllByStatusV2(status, pageable);
        return PageResponse.<CourseResponseV2>builder()
                .items(dtoPage.getContent())
                .page(dtoPage.getNumber())
                .size(dtoPage.getSize())
                .totalItems((int) dtoPage.getTotalElements())
                .totalPages(dtoPage.getTotalPages())
                .isLast(dtoPage.isLast())
                .build();
    }
}
