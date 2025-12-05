package com.medha.sdfcbankProject_withSpring.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;


@Entity
@Data
public class AccountOpening {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer accno;
    private String name;
    private String password;
    private String confirmPassword;
    private Double openingAmmount;
    private String address;
    private String mobile_no;

    public AccountOpening() {
    }

    public AccountOpening(Integer accno, String address,
                          String confirmPassword, String mobile_no, String name, Double openingAmmount, String password)
    {
        this.accno = accno;
        this.address = address;
        this.confirmPassword = confirmPassword;
        this.mobile_no = mobile_no;
        this.name = name;
        this.openingAmmount = openingAmmount;
        this.password = password;

    }

    public void setAccno(Integer accno) {
        this.accno = accno;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public void setMobile_no(String mobile_no) {
        this.mobile_no = mobile_no;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOpeningAmmount(Double openingAmmount) {
        this.openingAmmount = openingAmmount;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getAccno() {
        return accno;
    }

    public String getAddress() {
        return address;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public String getMobile_no() {
        return mobile_no;
    }

    public String getName() {
        return name;
    }

    public Double getOpeningAmmount() {
        return openingAmmount;
    }

    public String getPassword() {
        return password;
    }
}
