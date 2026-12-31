package com.mt.perknowgraph.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

import java.util.List;

//DTO phân trang dùng chung
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageResponse<T> {
    private List<T> content; //(Danh sách dữ liệu của trang hiện tại)
    private int page; //(Chỉ số trang hiện tại, bắt đầu từ 0)
    private int size; //(Số phần tử mỗi trang)
    private long totalElements; //(Tổng số bản ghi trong DB)
    private int totalPages; //(Tổng số trang)
    private boolean last; //(true nếu là trang cuối cùng)

    //Chuyển đổi đối tượng Page<T> của Spring Data sang PageResponse<T>
    // gọn nhẹ cho Frontend.
    public static <T> PageResponse<T> from(Page<T> pageData) {
        return PageResponse.<T>builder().content(pageData.getContent())
                .page(pageData.getNumber())
                .size(pageData.getSize())
                .totalElements(pageData.getTotalElements())
                .totalPages(pageData.getTotalPages())
                .last(pageData.isLast())
                .build();

    }
}
