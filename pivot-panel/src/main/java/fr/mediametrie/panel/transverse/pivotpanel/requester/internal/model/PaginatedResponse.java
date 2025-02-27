package fr.mediametrie.panel.transverse.pivotpanel.requester.internal.model;

import lombok.Data;

import java.util.List;

@Data
public class PaginatedResponse<T> {
    private List<T> content;
    private PageInfo page;

    @Data
    public static class PageInfo {
        private int size;
        private int number;
        private int totalElements;
        private int totalPages;
    }
}
