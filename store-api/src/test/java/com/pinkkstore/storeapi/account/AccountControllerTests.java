package com.pinkkstore.storeapi.account;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.security.core.Authentication;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.json.JsonCompareMode;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

@WebMvcTest(AccountController.class)
@DisplayName("Account Controller Tests")
public class AccountControllerTests {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockitoBean
    private AccountService accountService;
    
    @Test
    @DisplayName("Should successfully return AccountResponse with 200")
    @WithMockUser
    void getAccount_Success_Returns200() throws Exception {
        AccountResponse expectedAccount = new AccountResponse(1L, "customer_1234", 100.00);
        
        when(accountService.getAccountResponseByAppUsername(any(Authentication.class)))
                .thenReturn(expectedAccount);
        
        String expectedJson = """
                {
                    "id": 1,
                    "appUsername": "customer_1234",
                    "coins": 100.0
                }
                """;
        
        mockMvc.perform(get("/accounts"))
//                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().json(expectedJson, JsonCompareMode.STRICT));
        
        verify(accountService).getAccountResponseByAppUsername(any(Authentication.class));
    }
    
    @Test
    @DisplayName("Should return Unauthorized with 401 when no user is authenticated")
    void getAccount_Unauthorized_Returns401() throws Exception {
        
        String expectedJson = """
                {
                    "id": 1,
                    "appUsername": "customer_1234",
                    "coins": 100.0
                }
                """;
        
        mockMvc.perform(get("/accounts"))
//                .andDo(print())
                .andExpect(status().isUnauthorized())
                .andExpect(content().json(expectedJson, JsonCompareMode.STRICT));
        
        verifyNoInteractions(accountService);
    }
    
}
