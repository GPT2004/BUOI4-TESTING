package baitaptulam.service;

import baitaptulam.model.Organization;
import baitaptulam.repository.OrganizationRepository;

public class OrganizationService {

    private OrganizationRepository repo;

    public OrganizationService(OrganizationRepository repo) {
        this.repo = repo;
    }

    public void saveOrganization(Organization org) throws Exception {

        if (org.getOrgName() == null || org.getOrgName().isBlank())
            throw new IllegalArgumentException("Organization Name is required");

        if (org.getOrgName().length() < 3 || org.getOrgName().length() > 255)
            throw new IllegalArgumentException("Organization Name length invalid");

        if (repo.existsByName(org.getOrgName()))
            throw new IllegalArgumentException("Organization Name already exists");

        if (org.getPhone() != null && !org.getPhone().isBlank()
                && !org.getPhone().matches("\\d{9,12}"))
            throw new IllegalArgumentException("Invalid phone");

        if (org.getEmail() != null && !org.getEmail().isBlank()
                && !org.getEmail().matches("^[^@]+@[^@]+\\.[^@]+$"))
            throw new IllegalArgumentException("Invalid email");

        repo.save(org);
    }
}
