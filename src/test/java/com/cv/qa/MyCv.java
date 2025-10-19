package com.cv.qa;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data//it generates getter,setter ,toString()
@NoArgsConstructor
@AllArgsConstructor
@Builder 
@Getter
@Setter
public class MyCv {
	private String name;
    private String title;
    private int age;
    private String email;
    private String phone;
    private String address;
    private String summary;
    private List<String> skills;
    private List<Experience> experience;
    private List<Education> education;
    private List<String> certifications;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Getter
    @Setter
    public static class Experience {
        private String company;
        private String role;
        private String duration;
        private List<String> responsibilities;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Getter
    @Setter
    public static class Education {
        private String degree;
        private String institution;
        private int year;
    }    
}    


