package ir.codepardis.codepardis.permission;

import ir.codepardis.codepardis.global.exception.AlreadyExistsException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(PermissionController.class)
public class PermissionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PermissionService permissionService;

    @Test
    void createPermission_shouldReturn200() throws Exception {
        mockMvc.perform(
                        post("/api/permissions/createPermission")
                                .with(user("test"))
                                .with(csrf())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content("""
                            {
                                "resource": "test"
                            }
                            """)
                )
                .andExpect(status().isOk());
    }

    @Test
    void createPermission_shouldReturn400() throws Exception {

        doThrow(new AlreadyExistsException(""))
                .when(permissionService)
                        .create(any(String.class));

        mockMvc.perform(
                post("/api/permissions/createPermission")
                        .with(user("test"))
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                "resource": "test"
                                }
                                """)
        )
                .andExpect(status().isBadRequest());
    }
}

