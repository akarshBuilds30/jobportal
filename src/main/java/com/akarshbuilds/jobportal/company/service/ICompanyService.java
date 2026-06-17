package com.akarshbuilds.jobportal.company.service;

import com.akarshbuilds.jobportal.dto.CompanyDto;
import com.akarshbuilds.jobportal.entity.Company;

import java.util.List;

public interface ICompanyService {

    List<CompanyDto> getAllCompanies();

}