package com.company.controller;


import com.company.model.CompanyInfo;
import com.company.service.InfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {
    @Autowired
    private CompanyInfo companyInfo;
    @Autowired
    private InfoService infoService;

    @GetMapping("/companydata/{id}")
    public String getInfoById(@PathVariable Integer id){
        String infoObj=infoService.getInfoById(id);
        return infoObj;
    }
//public String getInfoById(@PathVariable Integer id){
//    System.out.println("Request received for ID = " + id);
//    String infoObj = infoService.getInfoById(id);
//    System.out.println("Result = " + infoObj);
//    return infoObj;
//}
//


}
