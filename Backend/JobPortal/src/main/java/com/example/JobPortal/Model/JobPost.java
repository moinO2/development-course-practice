package com.example.JobPortal.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@Component
@NoArgsConstructor
@AllArgsConstructor
public class JobPost {

    public int postId;
    public String postProfile;
    public String postDesc;
    public int reqExperience;
    public List<String> postTechStack;



}
