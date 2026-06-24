package com.hospital.management;

import jakarta.persistence.*;

@Entity
@Table(name="billing")
public class BillingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long billId;

    private String patientName;
    private String doctorName;
    private Double amount;
    private String paymentStatus;

    public BillingEntity() {
    }

    public BillingEntity(Long billId, String patientName,
                         String doctorName,
                         Double amount,
                         String paymentStatus) {
        this.billId = billId;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.amount = amount;
        this.paymentStatus = paymentStatus;
    }

    public Long getBillId() {
        return billId;
    }

    public void setBillId(Long billId) {
        this.billId = billId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}