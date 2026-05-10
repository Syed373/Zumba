package com.zumba.model;

public class Batch {

    private int    bid;
    private String batchName;
    private String timing;
    private int    capacity;

    public Batch() {}

    public Batch(int bid, String batchName, String timing, int capacity) {
        this.bid       = bid;
        this.batchName = batchName;
        this.timing    = timing;
        this.capacity  = capacity;
    }


    public int    getBid()       { return bid; }
    public String getBatchName() { return batchName; }
    public String getTiming()    { return timing; }
    public int    getCapacity()  { return capacity; }

    public void setBid(int bid)             { this.bid = bid; }
    public void setBatchName(String name)   { this.batchName = name; }
    public void setTiming(String timing)    { this.timing = timing; }
    public void setCapacity(int capacity)   { this.capacity = capacity; }

    @Override
    public String toString() {
        return "Batch{bid=" + bid + ", name=" + batchName + ", timing=" + timing + ", capacity=" + capacity + "}";
    }
}