package com.learning.hibernate.entities.mapping;

import jakarta.persistence.*;

@Entity
public class BankAccount {

    @Id
    private int accountNo;

    @Column(length = 10)
    private String ifscCode;
    
    @Column(length=100)
    private String branchName;

    @ManyToOne
    @JoinColumn(name = "aadhaar_no")
    private Person person;

    public BankAccount() {
    }

    public BankAccount(int accountNo, String ifscCode, String branchName) {
        this.accountNo = accountNo;
        this.ifscCode = ifscCode;
        this.branchName = branchName;
    }

    public int getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(int accountNo) {
        this.accountNo = accountNo;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public Person getPerson() {
        return person;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    @Override
    public String toString() {
        return "\n  BankAccount{"
                +"\n    accountNo=" + accountNo
                +"\n    ifscCode='" + ifscCode
                +"\n    branchName='" + branchName
                +"\n    }";
    }
}
