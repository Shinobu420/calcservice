package de.hsrm.mi.devops.calcservice;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;


@SpringBootTest
@AutoConfigureMockMvc
@Disabled
public class CalcControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testRomanListSum_I() throws Exception {
        mockMvc.perform(
            get("/listsum")
            .param("list", "IIIIIIIIIIIIIIIII")
        ).andExpect(status().isOk())
        .andExpect(content().string("XVII"));
    }

    @Test
    public void testRomanListSum_II() throws Exception {
        mockMvc.perform(
            get("/listsum")
            .param("list", "VI  XI")
        ).andExpect(status().isOk())
        .andExpect(content().string("XVII"));
    }

    @Test
    public void testRomanListSum_III() throws Exception {
        mockMvc.perform(
            get("/listsum")
            .param("list", "VI  XI  II MML   LV   CLX")
        ).andExpect(status().isOk())
        .andExpect(content().string("MMCCLXXXIIII"));
    }

}
