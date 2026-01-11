package com.practica.apx.dto.request;

import java.io.Serializable;
import java.util.Date;

public class ClientSearchRequestDTO implements Serializable {
    private String dni;
    private String searchType;
    private Date startDate;
    private Date endDate;
    private String paginationKey;
    private String pageSize;

    public String getDni() {
        return dni;
    }
    public void setDni(String dni) {
        this.dni = dni;
    }
    public String getSearchType() {
        return searchType;
    }
    public void setSearchType(String searchType) {
        this.searchType = searchType;
    }
    public Date getStartDate() {
        return startDate;
    }
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }
    public Date getEndDate() {
        return endDate;
    }
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }
    public String getPaginationKey() {
        return paginationKey;
    }
    public void setPaginationKey(String paginationKey) {
        this.paginationKey = paginationKey;
    }
    public String getPageSize() {
        return pageSize;
    }
    public void setPageSize(String pageSize) {
        this.pageSize = pageSize;
    }

    @Override
    public String toString() {
        return "ClientSearchRequestDTO{" +
                "dni='" + dni + '\'' +
                ", searchType='" + searchType + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", paginationKey='" + paginationKey + '\'' +
                ", pageSize='" + pageSize + '\'' +
                '}';
    }
}
