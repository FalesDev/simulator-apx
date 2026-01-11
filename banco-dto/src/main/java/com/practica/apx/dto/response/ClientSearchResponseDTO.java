package com.practica.apx.dto.response;

import com.practica.apx.dto.ClientDTO;
import com.practica.apx.dto.pagination.PaginationDTO;

import java.io.Serializable;
import java.util.List;

public class ClientSearchResponseDTO implements Serializable {
    private List<ClientDTO> data;
    private PaginationDTO pagination;
    private boolean success;
    private String message;

    public List<ClientDTO> getData() { return data; }
    public void setData(List<ClientDTO> data) { this.data = data; }
    public PaginationDTO getPagination() { return pagination; }
    public void setPagination(PaginationDTO pagination) { this.pagination = pagination; }
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    @Override
    public String toString() {
        return "ClientSearchResponseDTO{" +
                "data=" + data +
                ", pagination=" + pagination +
                ", success=" + success +
                ", message='" + message + '\'' +
                '}';
    }
}
