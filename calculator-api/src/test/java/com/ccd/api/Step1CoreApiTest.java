package com.ccd.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class Step1CoreApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void healthEndpointWorks() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ok"));
    }

    @Test
    void getOperationsWork() throws Exception {
        mockMvc.perform(get("/api/add?a=7&b=3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(10.0));

        mockMvc.perform(get("/api/subtract?a=7&b=3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(4.0));

        mockMvc.perform(get("/api/multiply?a=7&b=3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(21.0));

        mockMvc.perform(get("/api/divide?a=12&b=4"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(3.0));

        mockMvc.perform(get("/api/power?a=2&b=5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(32.0));
    }

    @Test
    void divideByZeroAndUnknownOpReturnBadRequest() throws Exception {
        mockMvc.perform(get("/api/divide?a=10&b=0"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").isNotEmpty());

        mockMvc.perform(get("/api/modulo?a=10&b=3"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").isNotEmpty());
    }
}
