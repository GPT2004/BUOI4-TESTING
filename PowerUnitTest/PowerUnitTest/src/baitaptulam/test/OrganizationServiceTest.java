package baitaptulam.test;

import baitaptulam.model.Organization;
import baitaptulam.repository.OrganizationRepository;
import baitaptulam.service.OrganizationService;
import org.junit.Test;

import static org.mockito.Mockito.*;

public class OrganizationServiceTest {

    OrganizationRepository repo = mock(OrganizationRepository.class);
    OrganizationService service = new OrganizationService(repo);

    @Test
    public void testSaveValid() throws Exception {
        when(repo.existsByName("ABC")).thenReturn(false);
        service.saveOrganization(new Organization("ABC", null, "0912345678", "a@gmail.com"));
        verify(repo).save(any());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyOrgName() throws Exception {
        service.saveOrganization(new Organization("", null, null, null));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDuplicateOrgName() throws Exception {
        when(repo.existsByName("ABC")).thenReturn(true);
        service.saveOrganization(new Organization("ABC", null, null, null));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidPhone() throws Exception {
        service.saveOrganization(new Organization("ABC", null, "12ab", null));
    }
}
