package com.example.user_greeting_app.controller;

import com.example.user_greeting_app.model.User;
import com.example.user_greeting_app.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(GreetingController.class)
public class GreetingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserRepository userRepository;

    @Test
    public void greetUser() throws Exception {
        String userName = "John";
        User savedUser = new User(userName);
        savedUser.setId(1L);

        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        mockMvc.perform(post("/greet")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"" + userName + "\"}"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hi, " + userName));
    }

    @Test
    public void fetchAllDistinctUsers() throws Exception {
        List<String> distinctNames = List.of("Johnson", "Jesus");

        when(userRepository.findDistinctNames()).thenReturn(distinctNames);

        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0]").value("Johnson"))
                .andExpect(jsonPath("$[1]").value("Jesus"));
    }
}
