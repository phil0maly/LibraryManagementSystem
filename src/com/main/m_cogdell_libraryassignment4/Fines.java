package com.main.m_cogdell_libraryassignment4;

import java.time.LocalDate;
import java.math.BigDecimal;

public class Fines {

    private Integer fineID;
    private Integer memberID;
    private LocalDate borrowDate;
    private BigDecimal amount;
    private Boolean paidStatus;
    private LocalDate paymentDueDate;
    private Integer bookID;

    public Fines ( ){}

    // Getters/Setters
    public Integer getFineID() { return fineID; }
    public void setFineID(Integer fineID) {this.fineID = fineID; }
    public Integer getMemberID() { return memberID; }
    public void setMemberID(Integer memberID) { this.memberID = memberID; };
    public LocalDate getBorrowDate() { return borrowDate; }
    public void setBorrowDate(LocalDate borrowDate) { this.borrowDate = borrowDate; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public Boolean getPaidStatus() { return paidStatus; }
    public void setPaidStatus(Boolean paidStatus) { this.paidStatus = paidStatus; }
    public LocalDate getPaymentDate(){ return paymentDueDate; }
    public void setPaymentDate(LocalDate paymentDate) {this.paymentDueDate = paymentDate;}
    public Integer getBookID() { return bookID; }
    public void setBookID() { this.bookID = bookID; }

}
