package com.curesync.appointment.dto;

import java.time.LocalDate;

public class PatientResponse {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private LocalDate dateOfBirth;
    private String gender;
    private String address;

    public PatientResponse() {
    }

    public PatientResponse(Long id, String name, String email, String phone, LocalDate dateOfBirth, String gender, String address) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.address = address;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public static PatientResponseBuilder builder() {
        return new PatientResponseBuilder();
    }

    public static class PatientResponseBuilder {
        private Long id;
        private String name;
        private String email;
        private String phone;
        private LocalDate dateOfBirth;
        private String gender;
        private String address;

        public PatientResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public PatientResponseBuilder name(String name) {
            this.name = name;
            return this;
        }

        public PatientResponseBuilder email(String email) {
            this.email = email;
            return this;
        }

        public PatientResponseBuilder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public PatientResponseBuilder dateOfBirth(LocalDate dateOfBirth) {
            this.dateOfBirth = dateOfBirth;
            return this;
        }

        public PatientResponseBuilder gender(String gender) {
            this.gender = gender;
            return this;
        }

        public PatientResponseBuilder address(String address) {
            this.address = address;
            return this;
        }

        public PatientResponse build() {
            return new PatientResponse(id, name, email, phone, dateOfBirth, gender, address);
        }
    }
}
