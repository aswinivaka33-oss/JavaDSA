package org.example.hh;

import java.util.Objects;

public class Employee {
    private int id;
    private String employeeName;
    public Employee(int id, String employeeName) {
        this.id = id;
        this.employeeName = employeeName;
    }
    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    @Override
    public int hashCode(){
        return Objects.hash(id,employeeName);
    }
    @Override
    public boolean equals(Object obj){
        // check if the obj is same
        if (this==obj){
            return true;
        }
        //check if obj is null or the classes didn't match
        if (obj==null || this.getClass()!=obj.getClass()){
            return false;
        }
        // check if the data of the objs are same to not use extra bucket
        Employee o=(Employee) obj;
        return o.id==this.id && o.employeeName.equals(this.employeeName);
    }
}
