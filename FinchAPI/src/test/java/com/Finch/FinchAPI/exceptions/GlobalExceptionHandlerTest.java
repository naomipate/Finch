package com.Finch.FinchAPI.exceptions;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.Finch.FinchAPI.controllers.TransactionController;
import com.Finch.FinchAPI.security.AuthInterceptor;
import com.Finch.FinchAPI.services.TransactionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(TransactionController.class)
@Import(GlobalExceptionHandler.class)
class GlobalExceptionHandlerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TransactionService transactionService;

    @MockBean
    private AuthInterceptor authInterceptor;

    @Test
    void notFoundExceptionMapsTo404() throws Exception {
        when(transactionService.getTransaction(1L, 99L)).thenThrow(new NotFoundException("Transaction not found"));

        mockMvc.perform(get("/api/transactions/99").requestAttr("authenticatedUserId", 1L))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Not Found"))
                .andExpect(jsonPath("$.message").value("Transaction not found"));
    }
}
