package com.jobportal.controller;

import com.jobportal.model.Application;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.jobportal.api.ApiClient;
import java.util.ArrayList;
import java.util.List;

public class ApplicationController {

    public ApplicationController() {}

    // ✅ APPLY JOB
    public Application applyForJob(Application application) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.findAndRegisterModules();

            String json = mapper.writeValueAsString(application);

            String response = ApiClient.post("/applications", json);

            // 🚨 HANDLE ERROR RESPONSE
            if (response == null || response.contains("error")) {
                System.out.println("❌ Backend Error: " + response);
                return null;
            }

            return mapper.readValue(response, Application.class);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // ✅ GET APPLICATIONS BY SEEKER
    public List<Application> getApplicationsBySeeker(int seekerId) {
        try {
            System.out.println("API CALL: getApplicationsBySeeker");

            String response = ApiClient.get("/applications/seeker/" + seekerId);

            ObjectMapper mapper = new ObjectMapper();
            
            mapper.findAndRegisterModules(); 

            return mapper.readValue(response, new TypeReference<List<Application>>() {});

        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // ✅ CHECK IF ALREADY APPLIED
    public boolean hasAppliedToJob(int jobId, int seekerId) {
        try {
            String response = ApiClient.get("/applications/check?jobId=" + jobId + "&seekerId=" + seekerId);
            return Boolean.parseBoolean(response);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // ❗ TEMPORARY DUMMY METHODS (avoid crash)

    public Application getApplicationById(int applicationId) {
        return null;
    }

    public boolean updateApplicationStatus(Application application) {
        return false;
    }

    public List<Application> getApplicationsByJob(int jobId) {
        return new ArrayList<>();
    }

    public List<Object[]> getApplicationsWithJobDetails(int seekerId) {
        return new ArrayList<>();
    }

    public boolean withdrawApplication(int applicationId, int seekerId) {
        return false;
    }

    public int[] getApplicationStatistics(int providerId) {
        return new int[5];
    }
}