package com.practica.apx.lib.r001;

import com.practica.apx.lib.r001.dao.ClientDAO;

public abstract class APXR001Abstract implements APXR001 {
    protected ClientDAO clientDAO;

    public void setClientDAO(ClientDAO clientDAO) {
        this.clientDAO = clientDAO;
    }
}
