package ra.edu.java.hwss0501.model.dto.response;

import lombok.*;
import ra.edu.java.hwss0501.model.entity.CourseStatus;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class CourseResponseV2 {
    private Long id;
    private String title;
    private CourseStatus status;
}
