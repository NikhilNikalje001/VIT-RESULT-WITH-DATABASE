package com.vitresult.entity;

import jakarta.persistence.*;

@Entity
@Table(name="student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String regNo;
    private String name;

    private double javaMse;
    private double javaEse;

    private double dbmsMse;
    private double dbmsEse;

    private double osMse;
    private double osEse;

    private double cnMse;
    private double cnEse;

    private double total;
    private double percentage;

    private String grade;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRegNo() {
        return regNo;
    }

    public void setRegNo(String regNo) {
        this.regNo = regNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getJavaMse() {
        return javaMse;
    }

    public void setJavaMse(double javaMse) {
        this.javaMse = javaMse;
    }

    public double getJavaEse() {
        return javaEse;
    }

    public void setJavaEse(double javaEse) {
        this.javaEse = javaEse;
    }

    public double getDbmsMse() {
        return dbmsMse;
    }

    public void setDbmsMse(double dbmsMse) {
        this.dbmsMse = dbmsMse;
    }

    public double getDbmsEse() {
        return dbmsEse;
    }

    public void setDbmsEse(double dbmsEse) {
        this.dbmsEse = dbmsEse;
    }

    public double getOsMse() {
        return osMse;
    }

    public void setOsMse(double osMse) {
        this.osMse = osMse;
    }

    public double getOsEse() {
        return osEse;
    }

    public void setOsEse(double osEse) {
        this.osEse = osEse;
    }

    public double getCnMse() {
        return cnMse;
    }

    public void setCnMse(double cnMse) {
        this.cnMse = cnMse;
    }

    public double getCnEse() {
        return cnEse;
    }

    public void setCnEse(double cnEse) {
        this.cnEse = cnEse;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public double getPercentage() {
        return percentage;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}