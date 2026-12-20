package com.mobappdev.lostfoundapplication;

public class Report {
    private long id;
    private String itemName;
    private String reportType;
    private String description;
    private String location;
    private String contact;
    private byte[] photo;
    private String createdAt;

    public Report(String itemName, String reportType, String description,
                  String location, String contact, byte[] photo, String createdAt) {
        this.itemName = itemName;
        this.reportType = reportType;
        this.description = description;
        this.location = location;
        this.contact = contact;
        this.photo = photo;
        this.createdAt = createdAt;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getItemName() { return itemName; }
    public String getReportType() { return reportType; }
    public String getDescription() { return description; }
    public String getLocation() { return location; }
    public String getContact() { return contact; }
    public byte[] getPhoto() { return photo; }
    public String getCreatedAt() { return createdAt; }
}