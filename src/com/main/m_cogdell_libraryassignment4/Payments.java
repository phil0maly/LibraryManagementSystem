package com.main.m_cogdell_libraryassignment4;

import java.time.LocalDate;
import java.math.BigDecimal;

public class Payments {
    private Integer paymentID;
    private Integer fineID;
    private Integer memberID;
    private LocalDate paymentDate;
    private String method;
    private BigDecimal amountPaid;

    public Payments(Integer paymentID, Integer fineID,
                    Integer memberID, LocalDate paymentDate, String method, BigDecimal amountPaid) {
        this.paymentID = paymentID;
        this.fineID = fineID;
        this.memberID = memberID;
        this.paymentDate = paymentDate;
        this.method = method;
        this.amountPaid = amountPaid;
    }

    public Payments( ) { }

    //Getters/Setters
    public Integer getPaymentID(){ return paymentID; }
    public void setPaymentID(Integer paymentID) { this.paymentID = paymentID; }
    public Integer getFineID() { return fineID; }
    public void setFineID(Integer fineID) { this.fineID = fineID; }
    public Integer getMemberID() { return memberID; }
    public void setMemberID(Integer memberID) { this.memberID = memberID; }
    public LocalDate getPaymentDate() { return paymentDate; }
    public void setPaymentDate(LocalDate paymentDate) { this.paymentDate = paymentDate; }
    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }
    public BigDecimal getAmountPaid() { return amountPaid; }
    public void setAmountPaid(BigDecimal amountPaid) { this.amountPaid = amountPaid; }
}
