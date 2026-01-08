package com.app.raghu;

import org.springframework.stereotype.Component;


public class Process {
    private int pid;
    private String pcode;

    public String getPcode() {
        return pcode;
    }

    public void setPcode(String pcode) {
        this.pcode = pcode;
    }

    public int getPid() {
        return pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    @Override
    public String toString() {
        return "Process{" +
                "pcode='" + pcode + '\'' +
                ", pid=" + pid +
                '}';
    }
}
