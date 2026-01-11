package com.practica.apx.dto.pagination;

import java.io.Serializable;

public class PaginationDTO implements Serializable {
    private PaginationLinksDTO links;
    private Long page;
    private Long totalPages;
    private Long totalElements;
    private Long pageSize;

    public PaginationLinksDTO getLinks() { return links; }
    public void setLinks(PaginationLinksDTO links) { this.links = links; }
    public Long getPage() { return page; }
    public void setPage(Long page) { this.page = page; }
    public Long getTotalPages() { return totalPages; }
    public void setTotalPages(Long totalPages) { this.totalPages = totalPages; }
    public Long getTotalElements() { return totalElements; }
    public void setTotalElements(Long totalElements) { this.totalElements = totalElements; }
    public Long getPageSize() { return pageSize; }
    public void setPageSize(Long pageSize) { this.pageSize = pageSize; }

    @Override
    public String toString() {
        return "PaginationDTO{" +
                "links=" + links +
                ", page=" + page +
                ", totalPages=" + totalPages +
                ", totalElements=" + totalElements +
                ", pageSize=" + pageSize +
                '}';
    }
}
