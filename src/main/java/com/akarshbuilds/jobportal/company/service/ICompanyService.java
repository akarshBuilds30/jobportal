package com.akarshbuilds.jobportal.company.service;

import com.akarshbuilds.jobportal.dto.CompanyDto;
import com.akarshbuilds.jobportal.dto.ContactRequestDto;
import com.akarshbuilds.jobportal.entity.Company;

import java.util.List;

public interface ICompanyService {

    List<CompanyDto> getAllCompanies();

    List<CompanyDto> getAllCompaniesForAdmin();

    void deleteCompanyById(Long id);

    boolean updateCompanyDetails(Long id, CompanyDto companyDto);

    boolean createCompany(CompanyDto companyDto);

}