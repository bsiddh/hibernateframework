package com.hibernate6.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "customer_info")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="cstmr_id")
    private int custId;
    @Column(name="cst_nme")
    private String custName;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "addrs_Id")
    private Address address;

    public int getCustId() {
        return custId;
    }

    public void setCustId(int custId) {
        this.custId = custId;
    }

    public String getCustName() {
        return custName;
    }

    public void setCustName(String custName) {
        this.custName = custName;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}
