package com.hibernate6.entity;

import jakarta.persistence.*;

@Entity
@Table(name="add_nf")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="addrs_Id")
    private int addressId;

    @Column(name = "addrs")
    private String address;

    public int getAddressId() {
        return addressId;
    }

    public void setAddressId(int addressId) {
        this.addressId = addressId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
