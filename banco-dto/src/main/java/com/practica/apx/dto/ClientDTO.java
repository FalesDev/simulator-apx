package com.practica.apx.dto;

import java.io.Serializable;

public class ClientDTO implements Serializable {
    private String name;
    private String dni;
    private AddressDTO addressDTO;
    private AccountDTO accountDTO;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public AddressDTO getAddressDTO() { return addressDTO; }
    public void setAddressDTO(AddressDTO addressDTO) { this.addressDTO = addressDTO; }
    public AccountDTO getAccountDTO() { return accountDTO; }
    public void setAccountDTO(AccountDTO accountDTO) { this.accountDTO = accountDTO; }

    @Override
    public String toString() {
        return "ClientDTO{" +
                "name='" + name + '\'' +
                ", dni='" + dni + '\'' +
                ", addressDTO=" + addressDTO +
                ", accountDTO=" + accountDTO +
                '}';
    }
}
