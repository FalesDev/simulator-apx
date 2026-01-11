package com.practica.apx.tx;


import com.practica.apx.dto.ClientDTO;
import com.practica.apx.dto.pagination.PaginationDTO;

import java.util.Date;
import java.util.List;

public abstract class AbstractAPXT001Transaction extends AbstractTransaction {

    public AbstractAPXT001Transaction() {
    }

    protected String getDni() {
        return (String) this.getParameter("dni");
    }

    protected String getSearchtype() {
        return (String) this.getParameter("searchType");
    }

    protected Date getStartdate() {
        return (Date) this.getParameter("startDate");
    }

    protected Date getEnddate() {
        return (Date) this.getParameter("endDate");
    }

    protected String getPaginationkey() {
        return (String) this.getParameter("paginationKey");
    }

    protected String getPagesize() {
        return (String) this.getParameter("pageSize");
    }

    protected void setData(final List<ClientDTO> field) {
        this.addParameter("data", field);
    }

    protected void setPagination(final PaginationDTO field) {
        this.addParameter("pagination", field);
    }

    protected void setSuccess(final boolean field) {
        this.addParameter("success", field);
    }

    protected void setMessage(final String field) {
        this.addParameter("message", field);
    }
}