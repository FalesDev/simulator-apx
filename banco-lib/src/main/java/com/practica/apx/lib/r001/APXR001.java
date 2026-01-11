package com.practica.apx.lib.r001;

import com.practica.apx.dto.request.ClientSearchRequestDTO;
import com.practica.apx.dto.response.ClientSearchResponseDTO;

public interface APXR001 {
    ClientSearchResponseDTO executeClientSearch(ClientSearchRequestDTO request);
}
