package com.item.entity;

public class Item {
    private int id;
    private String name;
    private String type;
    private String contact;
    private String publish_date;

    public Item() {}

    public Item(int id, String name, String type, String contact, String publish_date) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.contact = contact;
        this.publish_date = publish_date;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
    public String getPublishDate() { return publish_date; }
    public void setPublishDate(String publish_date) { this.publish_date = publish_date; }
}
