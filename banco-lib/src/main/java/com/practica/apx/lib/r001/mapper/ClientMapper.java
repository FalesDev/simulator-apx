package com.practica.apx.lib.r001.mapper;

import com.practica.apx.dto.AccountDTO;
import com.practica.apx.dto.AddressDTO;
import com.practica.apx.dto.ClientDTO;
import com.practica.apx.dto.request.ClientSearchRequestDTO;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class ClientMapper {

    private ClientMapper() {
    }

    public static final String DNI = "DNI";
    public static final String NAME = "NAME";
    public static final String SEARCH_TYPE = "SEARCH_TYPE";
    public static final String START_DATE = "START_DATE";
    public static final String END_DATE = "END_DATE";
    public static final String PAGINATION_KEY = "PAGINATION_KEY";
    public static final String PAGE_SIZE = "PAGE_SIZE";

    public static final String DIR_STREET = "DIR_STREET";
    public static final String DIR_CITY = "DIR_CITY";
    public static final String DIR_ZIP = "DIR_ZIP";

    public static final String ACC_NUMBER = "ACC_NUMBER";
    public static final String AMOUNT = "AMOUNT";
    public static final String ACC_TYPE = "ACC_TYPE";

    public static Map<String, Object> mapRequestToMap(ClientSearchRequestDTO request) {
        Map<String, Object> map = new HashMap<>();

        map.put(DNI, request.getDni());
        map.put(SEARCH_TYPE, request.getSearchType());
        map.put(START_DATE, request.getStartDate());
        map.put(END_DATE, request.getEndDate());
        map.put(PAGINATION_KEY, request.getPaginationKey());
        map.put(PAGE_SIZE, request.getPageSize());

        return map;
    }

    public static ClientDTO mapMapToClientDTO(Map<String, Object> map) {
        ClientDTO client = new ClientDTO();

        client.setDni(
                Optional.ofNullable((String) map.get(DNI)).orElse("")
        );
        client.setName(
                Optional.ofNullable((String) map.get(NAME)).orElse("")
        );

        AddressDTO address = mapMapToAddressDTO(map);
        client.setAddressDTO(address);

        AccountDTO account = mapMapToAccountDTO(map);
        client.setAccountDTO(account);

        return client;
    }

    private static AddressDTO mapMapToAddressDTO(Map<String, Object> map) {
        AddressDTO address = new AddressDTO();

        address.setStreet(
                Optional.ofNullable((String) map.get(DIR_STREET)).orElse("")
        );
        address.setCity(
                Optional.ofNullable((String) map.get(DIR_CITY)).orElse("")
        );
        address.setPostalCode(
                Optional.ofNullable((String) map.get(DIR_ZIP)).orElse("")
        );

        return address;
    }

    private static AccountDTO mapMapToAccountDTO(Map<String, Object> map) {
        AccountDTO account = new AccountDTO();

        account.setAccountNumber(
                Optional.ofNullable((String) map.get(ACC_NUMBER)).orElse("")
        );
        account.setAmount(
                Optional.ofNullable((BigDecimal) map.get(AMOUNT))
                        .orElse(BigDecimal.ZERO)
        );
        account.setAccountType(
                Optional.ofNullable((String) map.get(ACC_TYPE)).orElse("")
        );

        return account;
    }


    public static List<ClientDTO> mapListMapToClientDTO(List<Map<String, Object>> listMap) {
        return listMap.stream()
                .map(ClientMapper::mapMapToClientDTO)
                .collect(Collectors.toList());
    }
}

