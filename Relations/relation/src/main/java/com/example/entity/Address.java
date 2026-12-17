package com.example.entity;

import jakarta.persistence.*;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name="address")
public class Address {
    
    @Column(nullable = false, length=50)
    @NotBlank(message = "Village name is requird")
    private String Village;

    @NotBlank(message = "city is required")
    @Column(nullable = false, length=50)
    private String City;

    @NotBlank(message = "Country is required")
    @Column(nullable = false, length = 50)
    private String Country;

    public Address(String Village, String City, String Country)
    {
        this.Village = Village;
        this.City = City;
        this.Country = Country;
    }

    public void setVillage(String Village)
    {
        this.Village = Village;
    }
    public String getVillage()
    {
        return Village;
    }

    public void setCity(String City)
    {
        this.City = City;
    }
    public String getCity()
    {
        return City;
    }

    public void setCountry(String Country)
    {
        this.Country = Country;
    }
    public String getCountry()
    {
        return Country;
    }

    @Override
    public String toString()
    {
        return "Employee { Village : "+Village+ " City : "+City+" Country : "+Country+ "}";
    }
}
