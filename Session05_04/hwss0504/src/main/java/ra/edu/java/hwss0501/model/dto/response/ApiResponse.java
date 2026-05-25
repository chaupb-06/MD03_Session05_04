package ra.edu.java.hwss0501.model.dto.response;

import lombok.*;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ApiResponse<T> {
    private boolean status;
    private String message;
    private T data;
    private HttpStatus httpStatus;
}
