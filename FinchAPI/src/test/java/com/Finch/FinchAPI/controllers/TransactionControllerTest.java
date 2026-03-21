package com.Finch.FinchAPI.controllers;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.Finch.FinchAPI.dto.transaction.TransactionResponse;
import com.Finch.FinchAPI.security.AuthInterceptor;
import com.Finch.FinchAPI.services.TransactionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(TransactionController.class)
class TransactionControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TransactionService transactionService;

    @MockBean
    private AuthInterceptor authInterceptor;

    @Test
    void createTransactionReturnsCreatedAndDelegatesToService() throws Exception {
        when(transactionService.createTransaction(eq(1L), any()))
                .thenReturn(new TransactionResponse(7L, 3L, 4L, "Food", 25.5, "2026-03-20", "EXPENSE"));

        mockMvc.perform(post("/api/transactions")
                        .requestAttr("authenticatedUserId", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "accountId": 3,
                                  "categoryId": 4,
                                  "description": "Food",
                                  "amount": 25.5,
                                  "date": "2026-03-20",
                                  "type": "EXPENSE"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(7))
                .andExpect(jsonPath("$.type").value("EXPENSE"));

        verify(transactionService).createTransaction(eq(1L), any());
    }
}
