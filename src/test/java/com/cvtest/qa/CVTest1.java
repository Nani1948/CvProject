package com.cvtest.qa;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.File;
import java.io.IOException;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.cv.qa.MyCv;
import com.fasterxml.jackson.databind.ObjectMapper;

public class CVTest1 {
	 private MyCv cv;
	 
	 @BeforeMethod
	    public void setUpMyCv() throws IOException {
	        // Read JSON file and map to MyCv class
	        ObjectMapper mapper = new ObjectMapper();
	        cv = mapper.readValue(new File("src/test/resources/testData/cv.json"), MyCv.class);
	    }

	    @Test
	    public void printCV() {
	        System.out.println("===============================");
	        System.out.println("============= MY CV ===========");
	        System.out.println("===============================");
	        System.out.println("Name     : " + cv.getName());
	        System.out.println("Title    : " + cv.getTitle());
	        System.out.println("Age      : " + cv.getAge());
	        System.out.println("Email    : " + cv.getEmail());
	        System.out.println("Phone    : " + cv.getPhone());
	        System.out.println("Address  : " + cv.getAddress());
	        System.out.println("Summary  : " + cv.getSummary());

	        System.out.println("\nSkills:");
	        for (String skill : cv.getSkills()) {
	            System.out.println(" - " + skill);
	        }

	        System.out.println("\nExperience:");
	        for (MyCv.Experience exp : cv.getExperience()) {
	            System.out.println("Company     : " + exp.getCompany());
	            System.out.println("Role        : " + exp.getRole());
	            System.out.println("Duration    : " + exp.getDuration());
	            System.out.println("Responsibilities:");
	            for (String resp : exp.getResponsibilities()) {
	                System.out.println("  * " + resp);
	            }
	            System.out.println();
	        }

	        System.out.println("Education:");
	        for (MyCv.Education edu :  cv.getEducation()) {
	            System.out.println("Degree      : " + edu.getDegree());
	            System.out.println("Institution : " + edu.getInstitution());
	            System.out.println("Year        : " + edu.getYear());
	        }

	        System.out.println("\nCertifications:");
	        for (String cert : cv.getCertifications()) {
	            System.out.println(" - " + cert);
	        }
	        
	        
	    }
	    
	    @AfterMethod
	    public void validateCV() {
	        assertThat(cv.getName()).isNotEmpty();
	        assertThat(cv.getEmail()).contains("@");
	        assertThat(cv.getSkills()).isNotEmpty();
	        assertThat(cv.getExperience()).isNotEmpty();
	        assertThat(cv.getEducation()).isNotEmpty();
	        assertThat(cv.getCertifications()).isNotEmpty();
	    }	
	

}
