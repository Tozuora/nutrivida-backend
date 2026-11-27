package cl.nutrivida;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc class ApiSecurityTest {
 @Autowired MockMvc mvc;
 @Test void privateEndpointRequiresAuthentication() throws Exception {mvc.perform(get("/api/pacientes")).andExpect(status().isUnauthorized());}
 @Test void publicServicesEndpointWorks() throws Exception {mvc.perform(get("/api/servicios")).andExpect(status().isOk());}
}
