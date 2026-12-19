package com.example.demo.controller;

import static org.hamcrest.Matchers.containsString; 
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;


@WebMvcTest(MyRestController.class)
class MyRestControllerTest {

    @Autowired MockMvc mvc;

    @Test
    void rootReturnsGoodDay() throws Exception {
        mvc.perform(get("/"))
            .andExpect(status().isOk())
            .andExpect(content().string("Good day!"));
}
    @Test
    void returnHiBack() throws Exception {
        mvc.perform(post("/say-hi-back").param("data", "Hi_there"))
            .andExpect(status().isOk())
            .andExpect(content().string("Echo: Hi_there"));
}

    @Test
    void emailAddressValidAcceptsGoodEmail() throws Exception {
        mvc.perform(post("/email-address-valid").param("email", "alan@ias.edu"))
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("Valid email address")));
}

    @Test
    void emailAddressValidRejectsBadEmail() throws Exception {
        mvc.perform(post("/email-address-valid").param("email", "alanasias.edu"))
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("Invalid email address")));
}

    @Test
    void passwordQualityWeak() throws Exception {
        mvc.perform(post("/password-quality").param("password", "mgt"))
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("Weak")));
    }
    @Test
    void passwordQualityMedium() throws Exception {
        mvc.perform(post("/password-quality").param("password", "Meis9274"))
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("Medium")));
    }
    @Test
    void passwordQualityStrong() throws Exception {
        mvc.perform(post("/password-quality").param("password", "Sfw29f2nfiwl!d"))
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("Strong")));
    }
}