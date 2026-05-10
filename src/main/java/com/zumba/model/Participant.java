package com.zumba.model;

/**
 * Participant - POJO representing a Zumba student/participant.
 * Maps directly to the `participants` table in MySQL.
 */
public class Participant {

    private int    pid;
    private String name;
    private String phone;
    private String email;
    private int    bid;   // Foreign key → batches.bid

    public Participant() {}

    public Participant(int pid, String name, String phone, String email, int bid) {
        this.pid   = pid;
        this.name  = name;
        this.phone = phone;
        this.email = email;
        this.bid   = bid;
    }

    // ── Getters ─────────────────────────────────────────────────────────────
    public int    getPid()   { return pid; }
    public String getName()  { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public int    getBid()   { return bid; }

    // ── Setters ─────────────────────────────────────────────────────────────
    public void setPid(int pid)       { this.pid = pid; }
    public void setName(String name)  { this.name = name; }
    public void setPhone(String phone){ this.phone = phone; }
    public void setEmail(String email){ this.email = email; }
    public void setBid(int bid)       { this.bid = bid; }

    @Override
    public String toString() {
        return "Participant{pid=" + pid + ", name=" + name + ", phone=" + phone
                + ", email=" + email + ", bid=" + bid + "}";
    }
}