package com.practica.apx.tx;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.practica.apx.dto.pagination.PaginationDTO;
import com.practica.apx.dto.request.ClientSearchRequestDTO;
import com.practica.apx.dto.response.ClientSearchResponseDTO;
import com.practica.apx.lib.r001.APXR001;
import com.practica.apx.lib.r001.dao.ClientDAO;
import com.practica.apx.lib.r001.impl.APXR001Impl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Collections;

public class APXT00101PETransaction extends AbstractAPXT001Transaction {

    private static final Logger LOGGER = LoggerFactory.getLogger(APXT00101PETransaction.class);
    private static final String DEFAULT_PAGE_KEY = "0";
    private static final String DEFAULT_PAGE_SIZE = "10";

    @Override
    public void execute() {
        LOGGER.info("=== [APXT001-01-PE] START Transaction ===");

        ClientSearchRequestDTO request = getClientSearchRequestDTO();

        LOGGER.debug("Request DTO built: DNI={}, Page={}", request.getDni(), request.getPaginationKey());

        try {
            APXR001 library = this.getServiceLibrary(APXR001.class);
            ClientSearchResponseDTO response = library.executeClientSearch(request);
            mapLibraryResponseToOutput(response);

        } catch (Exception e) {
            LOGGER.error("Fatal Error in Transaction Execution", e);
            handleFatalError(e);
        }

        LOGGER.info("=== [APXT001-01-PE] END Transaction ===");
    }

    private ClientSearchRequestDTO getClientSearchRequestDTO() {
        ClientSearchRequestDTO request = new ClientSearchRequestDTO();
        request.setDni(getDni());
        request.setSearchType(getSearchtype());
        request.setStartDate(getStartdate());
        request.setEndDate(getEnddate());

        String pageKey = getPaginationkey() != null ? getPaginationkey() : DEFAULT_PAGE_KEY;
        String pageSize = getPagesize() != null ? getPagesize() : DEFAULT_PAGE_SIZE;

        request.setPaginationKey(pageKey);
        request.setPageSize(pageSize);
        return request;
    }

    private void mapLibraryResponseToOutput(ClientSearchResponseDTO response) {
        if (response != null) {
            this.setSuccess(response.isSuccess());
            this.setMessage(response.getMessage());

            this.setData(response.getData() != null ? response.getData() : Collections.emptyList());

            this.setPagination(response.getPagination() != null ? response.getPagination() : new PaginationDTO());
        } else {
            this.setSuccess(false);
            this.setMessage("Error: Empty response from Library");
            this.setData(Collections.emptyList());
        }
    }

    private void handleFatalError(Exception e) {
        this.setSuccess(false);
        this.setMessage("System Error: " + e.getMessage());
        this.setData(Collections.emptyList());
    }

    public static void main(String[] args) {
        ClientDAO dao = new ClientDAO();

        APXR001Impl libraryImpl = new APXR001Impl();
        libraryImpl.setClientDAO(dao);

        APXT00101PETransaction tx = new APXT00101PETransaction();

        tx.registerService(APXR001.class, libraryImpl);

        System.out.println("\n--- SIMULANDO LLAMADA FRONTEND ---");
        tx.addParameter("dni", "");
        tx.addParameter("paginationKey", "0");
        tx.addParameter("pageSize", "5");

        tx.execute();

        System.out.println("\n--- RESULTADOS (JSON FORMAT) ---");
        try {
            ObjectMapper mapper = new ObjectMapper();

            mapper.enable(SerializationFeature.INDENT_OUTPUT);

            String jsonOutput = mapper.writeValueAsString(tx.getParameter("data"));
            System.out.println(jsonOutput);

            System.out.println("\n--- PAGINATION ---");
            System.out.println(mapper.writeValueAsString(tx.getParameter("pagination")));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
