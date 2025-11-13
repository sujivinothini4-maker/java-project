package com.example.model;

import java.sql.Timestamp;

public class Fee {
    private int id;
    private String ticketId;
    private int userId;
    private String dept;
    private String sem;
    private double amount;
    private Timestamp paidAt;

    public Fee() {}

    // getters & setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTicketId() { return ticketId; }
    public void setTicketId(String ticketId) { this.ticketId = ticketId; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getDept() { return dept; }
    public void setDept(String dept) { this.dept = dept; }
    public String getSem() { return sem; }
    public void setSem(String sem) { this.sem = sem; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public Timestamp getPaidAt() { return paidAt; }
    public void setPaidAt(Timestamp paidAt) { this.paidAt = paidAt; }
}
