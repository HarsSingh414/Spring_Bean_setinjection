package org.example;

import java.util.Set;

public class Employee {
    private int eid;
    private String ename;
    private Set<String> defaultemployee;

    public Employee(){
    }
    public Employee(Set<String> defaultemployee){
        this.defaultemployee=defaultemployee;
    }

    public int getEid() {
        return eid;
    }

    public String getEname() {
        return ename;
    }

    public void setEid(int eid) {
        this.eid = eid;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

    public Set<String> getDefaultemployee() {
        return defaultemployee;
    }

    public void setDefaultemployee(Set<String> defaultemployee) {
        this.defaultemployee = defaultemployee;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "eid=" + eid +
                ", ename='" + ename + '\'' +
                ", defaultemployee=" + defaultemployee +
                '}';
    }
}
