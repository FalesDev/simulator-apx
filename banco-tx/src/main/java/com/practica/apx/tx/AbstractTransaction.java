package com.practica.apx.tx;

import java.util.HashMap;
import java.util.Map;

public abstract class AbstractTransaction {

    private Map<String, Object> parameters = new HashMap<>();

    private Map<Class<?>, Object> services = new HashMap<>();

    public abstract void execute();

    protected void addParameter(String key, Object value) {
        this.parameters.put(key, value);
    }

    protected Object getParameter(String key) {
        return this.parameters.get(key);
    }

    @SuppressWarnings("unchecked")
    protected <T> T getServiceLibrary(Class<T> serviceClass) {
        return (T) services.get(serviceClass);
    }

    public void registerService(Class<?> serviceClass, Object service) {
        services.put(serviceClass, service);
    }

    public Map<String, Object> getParameters() {
        return new HashMap<>(parameters);
    }
}
