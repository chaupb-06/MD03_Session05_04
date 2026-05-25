package ra.edu.java.hwss0501.model.dto.response;

import lombok.*;

import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PageResponse<T> {
    List<T> items;
    int page;
    int size;
    int totalItems;
    int totalPages;
    boolean isLast;
}
