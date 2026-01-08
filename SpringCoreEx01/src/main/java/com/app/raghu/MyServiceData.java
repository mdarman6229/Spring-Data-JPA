package com.app.raghu;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
@ConfigurationProperties("my.app")
public class MyServiceData {
    private int id;
    private String code;
    private boolean active;

    private Process pob;

    private List<String> data;

    private Map<String,String> info;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public List<String> getData() {
        return data;
    }

    public void setData(List<String> data) {
        this.data = data;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Map<String, String> getInfo() {
        return info;
    }

    public void setInfo(Map<String, String> info) {
        this.info = info;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Process getPob() {
        return pob;
    }

    public void setPob(Process pob) {
        this.pob = pob;
    }

    @Override
    public String toString() {
        return "MyServiceData{" +
                "active=" + active +
                ", id=" + id +
                ", code='" + code + '\'' +
                ", pob=" + pob +
                ", data=" + data +
                ", info=" + info +
                '}';
    }
}
