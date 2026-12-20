package model;

public class Leave {
    private int leaveId;
    private String soldierId;
    private String reason;
    private int days;
    private String status;

    public Leave(int leaveId, String soldierId, String reason, int days) {
        this.leaveId = leaveId;
        this.soldierId = soldierId;
        this.reason = reason;
        this.days = days;
        this.status = "Pending";
    }

    public int getLeaveId() {
        return leaveId;
    }

    public String getSoldierId() {
        return soldierId;
    }

    public String getReason() {
        return reason;
    }

    public int getDays() {
        return days;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}