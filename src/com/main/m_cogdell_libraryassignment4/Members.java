package com.main.m_cogdell_libraryassignment4;

import java.time.LocalDate;

public class Members {
    private Integer memberID;
    private String fullName;
    private String email;
    private String phone;
    private LocalDate joinDate;
    private Boolean activeStatus;

    public Members(Integer memberID, String fullName, String email,
                   String phone, LocalDate joinDate, Boolean activeStatus) {
        this.memberID = memberID;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.joinDate = joinDate;
        this.activeStatus = activeStatus;
    }

    public Members() { }

    // Getters/Setters
    public Integer getMemberID(){ return memberID; }
    public void setMemberID(Integer memberID) { this.memberID = memberID; }
    public String getFullName(){ return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone(){ return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public LocalDate getJoinDate() { return joinDate; }
    public void setJoinDate(LocalDate joinDate) { this.joinDate = joinDate; }
    public Boolean getActiveStatus() { return activeStatus; }
    public void setActiveStatus(Boolean activeStatus) { this.activeStatus = activeStatus; }
}
