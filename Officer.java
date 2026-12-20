package model;

public class Officer extends Soldier {

    public Officer(String id, String name, String phone,
                   String rank, String unit) {
        super(id, name, phone, rank, unit);
    }

    @Override
    public String getCategory() {
        return "Officer";
    }

    @Override
    public void displayDetails() {
        System.out.println("--- Officer ---");
        super.displayDetails();
    }
}