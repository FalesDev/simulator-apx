package com.practica.apx.lib.r001.impl;

import com.practica.apx.dto.ClientDTO;
import com.practica.apx.dto.pagination.PaginationDTO;
import com.practica.apx.dto.pagination.PaginationLinksDTO;
import com.practica.apx.dto.request.ClientSearchRequestDTO;
import com.practica.apx.dto.response.ClientSearchResponseDTO;
import com.practica.apx.lib.r001.APXR001Abstract;
import com.practica.apx.lib.r001.mapper.ClientMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public class APXR001Impl extends APXR001Abstract {

    private static final Logger LOGGER = LoggerFactory.getLogger(APXR001Impl.class);

    @Override
    public ClientSearchResponseDTO executeClientSearch(ClientSearchRequestDTO request) {
        LOGGER.info("[executeClientSearch] INIT processing...");

        ClientSearchResponseDTO response = new ClientSearchResponseDTO();
        response.setData(Collections.emptyList());

        try {
            Map<String, Object> inputMap = ClientMapper.mapRequestToMap(request);
            LOGGER.debug("Input Map prepared for DAO: {}", inputMap);

            Map<String, Object> daoResult = this.clientDAO.executeClientSearch(inputMap);

            @SuppressWarnings("unchecked")
            List<Map<String, Object>> rawList = (List<Map<String, Object>>) daoResult.get("elements");
            Integer totalElements = (Integer) daoResult.get("totalElements");

            if (rawList != null && !rawList.isEmpty()) {
                List<ClientDTO> clientDTOs = ClientMapper.mapListMapToClientDTO(rawList);
                response.setData(clientDTOs);

                int currentPage = Integer.parseInt((String) inputMap.get(ClientMapper.PAGINATION_KEY));
                int pageSize = Integer.parseInt((String) inputMap.get(ClientMapper.PAGE_SIZE));

                PaginationDTO pagination = buildPagination(currentPage, pageSize, totalElements);
                response.setPagination(pagination);

                response.setSuccess(true);
                response.setMessage("Consulta Exitosa");
            } else {
                LOGGER.info("No records found for criteria");
                response.setSuccess(true);
                response.setMessage("No se encontraron registros");
                response.setPagination(new PaginationDTO());
            }

        } catch (Exception e) {
            LOGGER.error("Critical Error in APXR001Impl", e);
            response.setSuccess(false);
            response.setMessage("Error interno: " + e.getMessage());
        }

        LOGGER.info("[executeClientSearch] END processing. Success: {}", response.isSuccess());
        return response;
    }

    private PaginationDTO buildPagination(int page, int pageSize, int totalElements) {
        PaginationDTO pagination = new PaginationDTO();

        if (totalElements <= 0) return pagination;

        long totalPages = totalElements / pageSize;
        if (totalElements % pageSize > 0) {
            totalPages++;
        }

        long next = page + 1;
        long last = totalPages - 1;
        long previous = (page > 0) ? page - 1 : 0;

        PaginationLinksDTO links = new PaginationLinksDTO();

        String baseParams = "&pageSize=" + pageSize;

        links.setFirst("paginationKey=0" + baseParams);
        links.setLast("paginationKey=" + last + baseParams);

        if (next < totalPages) {
            links.setNext("paginationKey=" + next + baseParams);
        }
        if (page > 0) {
            links.setPrevious("paginationKey=" + previous + baseParams);
        }

        pagination.setLinks(links);
        pagination.setPage((long) page);
        pagination.setPageSize((long) pageSize);
        pagination.setTotalPages(totalPages);
        pagination.setTotalElements((long) totalElements);

        return pagination;
    }
}
