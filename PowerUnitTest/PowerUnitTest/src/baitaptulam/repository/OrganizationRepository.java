package baitaptulam.repository;

import baitaptulam.model.Organization;
import java.sql.*;

public class OrganizationRepository {

    private Connection getConnection() throws Exception {
        return DriverManager.getConnection(
            "jdbc:postgresql://localhost:5432/testdb",
            "postgres",
            "Devilking147"
        );
    }

    public boolean existsByName(String orgName) throws Exception {
        String sql = "SELECT 1 FROM organization WHERE LOWER(org_name)=LOWER(?)";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, orgName);
            return ps.executeQuery().next();
        }
    }

    public void save(Organization org) throws Exception {
        String sql = "INSERT INTO organization(org_name,address,phone,email) VALUES (?,?,?,?)";
        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, org.getOrgName());
            ps.setString(2, org.getAddress());
            ps.setString(3, org.getPhone());
            ps.setString(4, org.getEmail());
            ps.executeUpdate();
        }
    }
}
