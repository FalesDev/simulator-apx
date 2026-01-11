package com.practica.apx.dto;

import java.io.Serializable;
import java.math.BigDecimal;

public class AccountDTO implements Serializable {
    private String accountNumber;
    private BigDecimal amount;
    private String accountType;

    public String getAccountNumber() {
        return accountNumber;
    }
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
    public BigDecimal getAmount() {
        return amount;
    }
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    public String getAccountType() {
        return accountType;
    }
    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    @Override
    public String toString() {
        return "AccountDTO{" +
                "accountNumber='" + accountNumber + '\'' +
                ", amount=" + amount +
                ", accountType='" + accountType + '\'' +
                '}';
    }
}
