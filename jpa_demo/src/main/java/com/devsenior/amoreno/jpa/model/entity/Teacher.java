package com.devsenior.amoreno.jpa.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "profesor")
public class Teacher {

    @Id
    @Column(name = "documento")
    private Integer document;

    @Column(name = "primer_nombre", length = 50, nullable = false)
    private String firstName;
    
    @Column(name = "segundo_nombre", length = 50)
    private String secondName;

    @Column(name = "primer_apellido", length = 50, nullable = false)
    private String firstLastName;
    
    @Column(name = "segundo_apellido", length = 50)
    private String secondLastName;

    @Column(name = "correo", length = 100, nullable = false)
    private String email;

    @Column(name = "prefijo", length = 7, nullable = false, unique = true)
    private String prefix;

    @Column(name = "telefono", length = 10, nullable = false, unique = true)
    private String phoneNumber;

    @Column(name = "direccion", length = 200, nullable = false)
    private String address;

    @Column(name = "direccion_adicional", length = 500)
    private String additionalAddress;

    @Column(name = "sueldo", nullable = false)
    private Integer salary;

    @ManyToOne
    @JoinColumn(name = "ciudad", referencedColumnName = "nombre", nullable = false)
    private City city;
    

    public Teacher() {
    }

    public Teacher(Integer document, String firstName, String secondName, String firstLastName, String secondLastName,
            String email, String prefix, String phoneNumber, String address, String additionalAddress, Integer salary,
            City city) {
        this.document = document;
        this.firstName = firstName;
        this.secondName = secondName;
        this.firstLastName = firstLastName;
        this.secondLastName = secondLastName;
        this.email = email;
        this.prefix = prefix;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.additionalAddress = additionalAddress;
        this.salary = salary;
        this.city = city;
    }

    public Integer getDocument() {
        return document;
    }

    public void setDocument(Integer document) {
        this.document = document;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getSecondName() {
        return secondName;
    }

    public void setSecondName(String secondName) {
        this.secondName = secondName;
    }

    public String getFirstLastName() {
        return firstLastName;
    }

    public void setFirstLastName(String firstLastName) {
        this.firstLastName = firstLastName;
    }

    public String getSecondLastName() {
        return secondLastName;
    }

    public void setSecondLastName(String secondLastName) {
        this.secondLastName = secondLastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAdditionalAddress() {
        return additionalAddress;
    }

    public void setAdditionalAddress(String additionalAddress) {
        this.additionalAddress = additionalAddress;
    }

    public Integer getSalary() {
        return salary;
    }

    public void setSalary(Integer salary) {
        this.salary = salary;
    }

    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((document == null) ? 0 : document.hashCode());
        result = prime * result + ((firstName == null) ? 0 : firstName.hashCode());
        result = prime * result + ((secondName == null) ? 0 : secondName.hashCode());
        result = prime * result + ((firstLastName == null) ? 0 : firstLastName.hashCode());
        result = prime * result + ((secondLastName == null) ? 0 : secondLastName.hashCode());
        result = prime * result + ((email == null) ? 0 : email.hashCode());
        result = prime * result + ((prefix == null) ? 0 : prefix.hashCode());
        result = prime * result + ((phoneNumber == null) ? 0 : phoneNumber.hashCode());
        result = prime * result + ((address == null) ? 0 : address.hashCode());
        result = prime * result + ((additionalAddress == null) ? 0 : additionalAddress.hashCode());
        result = prime * result + ((salary == null) ? 0 : salary.hashCode());
        result = prime * result + ((city == null) ? 0 : city.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Teacher other = (Teacher) obj;
        if (document == null) {
            if (other.document != null)
                return false;
        } else if (!document.equals(other.document))
            return false;
        if (firstName == null) {
            if (other.firstName != null)
                return false;
        } else if (!firstName.equals(other.firstName))
            return false;
        if (secondName == null) {
            if (other.secondName != null)
                return false;
        } else if (!secondName.equals(other.secondName))
            return false;
        if (firstLastName == null) {
            if (other.firstLastName != null)
                return false;
        } else if (!firstLastName.equals(other.firstLastName))
            return false;
        if (secondLastName == null) {
            if (other.secondLastName != null)
                return false;
        } else if (!secondLastName.equals(other.secondLastName))
            return false;
        if (email == null) {
            if (other.email != null)
                return false;
        } else if (!email.equals(other.email))
            return false;
        if (prefix == null) {
            if (other.prefix != null)
                return false;
        } else if (!prefix.equals(other.prefix))
            return false;
        if (phoneNumber == null) {
            if (other.phoneNumber != null)
                return false;
        } else if (!phoneNumber.equals(other.phoneNumber))
            return false;
        if (address == null) {
            if (other.address != null)
                return false;
        } else if (!address.equals(other.address))
            return false;
        if (additionalAddress == null) {
            if (other.additionalAddress != null)
                return false;
        } else if (!additionalAddress.equals(other.additionalAddress))
            return false;
        if (salary == null) {
            if (other.salary != null)
                return false;
        } else if (!salary.equals(other.salary))
            return false;
        if (city == null) {
            if (other.city != null)
                return false;
        } else if (!city.equals(other.city))
            return false;
        return true;
    }


    
}
