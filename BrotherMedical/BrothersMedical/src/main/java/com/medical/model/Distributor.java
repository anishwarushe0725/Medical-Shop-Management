package com.medical.model;

public class Distributor {
    private int id;
    private String name;
    private String distType;
    private String contact;
    private String address;

    // Default constructor
    public Distributor() {
    }

    // Constructor without ID (for adding new distributor)
    public Distributor(String name, String distType, String contact, String address) {
        this.name = name;
        this.distType = distType;
        this.contact = contact;
        this.address = address;
    }

    // Constructor with ID (for retrieving from DB)
    public Distributor(int id, String name, String distType, String contact, String address) {
        this.id = id;
        this.name = name;
        this.distType = distType;
        this.contact = contact;
        this.address = address;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDistType() {
        return distType;
    }

    public void setDistType(String distType) {
        this.distType = distType;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // Optional: for debugging
    @Override
    public String toString() {
        return "Distributor{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", distType='" + distType + '\'' +
                ", contact='" + contact + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
