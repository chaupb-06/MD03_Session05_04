package ra.edu.java.hwss0501.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ra.edu.java.hwss0501.model.dto.response.CourseResponseV2;
import ra.edu.java.hwss0501.model.entity.Course;
import ra.edu.java.hwss0501.model.entity.CourseStatus;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    @Query("""
        select new ra.edu.java.hwss0501.model.dto.response.CourseResponseV2(
            c.id,
            c.title,
            c.status
        )
        from Course c
        where c.status = :status
    """)
    Page<CourseResponseV2> findAllByStatusV2(@Param("status") CourseStatus status, Pageable pageable);
}
