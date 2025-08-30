package com.example.librarysecurity;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityTests {

    @Autowired
    private MockMvc mvc;

    @Test
    void publicEndpointsAccessible() throws Exception {
        mvc.perform(get("/")).andExpect(status().isOk());
        mvc.perform(get("/about")).andExpect(status().isOk());
        mvc.perform(get("/books/public")).andExpect(status().isOk());
    }

    @Test
    void accessDeniedForAnonymousOnProtected() throws Exception {
        mvc.perform(get("/books")).andExpect(status().is3xxRedirection()); // redirected to login
    }

   @Test
@WithMockUser(username="student", roles={"STUDENT"})
void studentCanViewBooksButCannotAdd() throws Exception {
    mvc.perform(get("/books")).andExpect(status().isOk());
    mvc.perform(post("/books")
            .contentType(MediaType.APPLICATION_JSON)
            .content("{\"title\":\"X\"}"))
            .andExpect(status().isForbidden());
}

@Test
@WithMockUser(username="librarian", roles={"LIBRARIAN"})
void librarianCanAddAndViewReservations() throws Exception {
    mvc.perform(post("/books")
            .contentType(MediaType.APPLICATION_JSON)
            .content("{\"title\":\"New Book\",\"author\":\"A\",\"isbn\":\"1\",\"available\":true}"))
            .andExpect(status().isOk());
    mvc.perform(get("/reservations")).andExpect(status().isOk());
}


    @Test
    @WithMockUser(username="admin", roles={"ADMIN"})
    void adminAccessAdminEndpoints() throws Exception {
        mvc.perform(get("/admin/users")).andExpect(status().isOk());
        mvc.perform(delete("/admin/books/1")).andExpect(status().isOk());
    }
}
