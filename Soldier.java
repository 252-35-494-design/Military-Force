package model;

import java.util.ArrayList;

public class Soldier extends Person {
    private String id;
    private String rank;
    private String unit;
    private ArrayList<String> history = new ArrayList<>();

    public Soldier(String id, String name, String phone,
                   String rank, String unit) {
        super(name, phone);
        this.id = id;
        this.rank = rank;
        this.unit = unit;
    }

    public String getId() {
        return id;
    }

    public String getRank() {
        return rank;
    }

    public String getUnit() {
        return unit;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public void addHistory(String record) {
        history.add(record);
    }

    public ArrayList<String> getHistory() {
        return history;
    }

    public String getCategory() {
        return "Soldier";
    }

    @Override
    public void displayDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + getName());
        System.out.println("Phone: " + getPhone());
        System.out.println("Rank: " + rank);
        System.out.println("Unit: " + unit);
    }
}