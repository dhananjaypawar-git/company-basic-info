package com.company.service;

import com.company.repo.InfoRepository;
import com.company.model.CompanyInfo;
import com.company.repo.InfoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class InfoService {
    @Autowired
    private com.company.repo.InfoRepository infoRepository;
    Date d=new Date();

    public String getInfoById(Integer id) {
        CompanyInfo obj=infoRepository.findById(id).get();
        String companyName= obj.getCompany_name();
        String companyCountry= obj.getCountry();
        return "Company Name : "+companyName+"<br> "+"Country : "+companyCountry+"<br>"+d;
    }



//public String getInfoById(Integer id) {
//    return infoRepository.findById(id)
//            .map(CompanyInfo::getCompany_name)
//            .orElse("Company not found");
//}

}
