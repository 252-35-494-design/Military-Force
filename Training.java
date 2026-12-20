package model;

public class Training {
    private String soldierId;
    private String course;
    private String date;
    private String status;

    public Training(String soldierId, String course,
                    String date, String status) {
        this.soldierId = soldierId;
        this.course = course;
        this.date = date;
        this.status = status;
    }

    public String getSoldierId() {
        return soldierId;
    }

    public String getCourse() {
        return course;
    }

    public String getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }
}