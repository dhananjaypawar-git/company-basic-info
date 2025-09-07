package com.company.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Entity
@Table(name = "companyinfo")
@Component
public class CompanyInfo {
    @Id
    @Column(name = "company_id")
    private Integer company_id;
    @Column(name = "company_name")
    private String company_name;

    @Column(name = "country")
    private String country;

}