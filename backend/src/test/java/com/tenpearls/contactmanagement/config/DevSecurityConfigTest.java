package com.tenpearls.contactmanagement.config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = "spring.h2.console.enabled=true")
@AutoConfigureMockMvc
@ActiveProfiles("dev")
class DevSecurityConfigTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void h2ConsoleIsAccessibleInDevWithSameOriginFrameHeader() throws Exception {
        mockMvc.perform(get("/h2-console/"))
                .andExpect(status().is(not(401)))
                .andExpect(status().is(not(403)))
                .andExpect(header().string("X-Frame-Options", "SAMEORIGIN"));
    }

    @Test
    void nonConsoleEndpointsStillRequireAuthenticationInDev() throws Exception {
        mockMvc.perform(get("/api/contacts"))
                .andExpect(status().isUnauthorized());
    }
}
