package com.example.resumebuilder.model;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

public class Resume {
    private String name;
    private String email;
    private String phone;
    private String summary;
    private String skillsString;
    private String experienceString;
    private String educationString;

    private List<String> skills;
    private List<Experience> experience;
    private List<Education> education;

    private static final ObjectMapper objectMapper = new ObjectMapper();

    // Constructors, getters, and setters
    public Resume() {}

    public Resume(String name, String email, String phone, String summary, String skillsString, String experienceString, String educationString) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.summary = summary;
        this.skillsString = skillsString;
        this.experienceString = experienceString;
        this.educationString = educationString;
        parseFields();
    }

    private void parseFields() {
        try {
            if (skillsString != null && !skillsString.isEmpty()) {
                // Skills are comma-separated, split and trim
                skills = List.of(skillsString.split(",")).stream().map(String::trim).toList();
            }
            if (experienceString != null && !experienceString.isEmpty()) {
                experience = objectMapper.readValue(experienceString, new TypeReference<List<Experience>>() {});
            }
            if (educationString != null && !educationString.isEmpty()) {
                education = objectMapper.readValue(educationString, new TypeReference<List<Education>>() {});
            }
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }

    public String getSkillsString() { return skillsString; }
    public void setSkillsString(String skillsString) { this.skillsString = skillsString; parseFields(); }

    public String getExperienceString() { return experienceString; }
    public void setExperienceString(String experienceString) { this.experienceString = experienceString; parseFields(); }

    public String getEducationString() { return educationString; }
    public void setEducationString(String educationString) { this.educationString = educationString; parseFields(); }

    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }

    public List<Experience> getExperience() { return experience; }
    public void setExperience(List<Experience> experience) { this.experience = experience; }

    public List<Education> getEducation() { return education; }
    public void setEducation(List<Education> education) { this.education = education; }

    // Inner classes for Experience and Education
    public static class Experience {
        private String jobTitle;
        private String company;
        private String duration;
        private String description;

        public Experience() {}

        public Experience(String jobTitle, String company, String duration, String description) {
            this.jobTitle = jobTitle;
            this.company = company;
            this.duration = duration;
            this.description = description;
        }

        // Getters and setters
        public String getJobTitle() { return jobTitle; }
        public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }

        public String getCompany() { return company; }
        public void setCompany(String company) { this.company = company; }

        public String getDuration() { return duration; }
        public void setDuration(String duration) { this.duration = duration; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
    }

    public static class Education {
        private String degree;
        private String institution;
        private String year;

        public Education() {}

        public Education(String degree, String institution, String year) {
            this.degree = degree;
            this.institution = institution;
            this.year = year;
        }

        // Getters and setters
        public String getDegree() { return degree; }
        public void setDegree(String degree) { this.degree = degree; }

        public String getInstitution() { return institution; }
        public void setInstitution(String institution) { this.institution = institution; }

        public String getYear() { return year; }
        public void setYear(String year) { this.year = year; }
    }
}
