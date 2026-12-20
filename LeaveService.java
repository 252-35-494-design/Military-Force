package service;

import java.util.ArrayList;
import model.Leave;

public class LeaveService {
    private ArrayList<Leave> leaves = new ArrayList<>();
    private int nextId = 1;

    public Leave applyLeave(String soldierId, String reason, int days) {
        Leave leave = new Leave(nextId++, soldierId, reason, days);
        leaves.add(leave);
        return leave;
    }

    public ArrayList<Leave> getAllLeaves() {
        return leaves;
    }

    // Only Pending leave can be approved or rejected
    public Leave updateStatus(int leaveId, String status) {
        for (Leave l : leaves) {
            if (l.getLeaveId() == leaveId && l.getStatus().equals("Pending")) {
                l.setStatus(status);
                return l;
            }
        }
        return null;
    }

    public int countByStatus(String status) {
        int count = 0;
        for (Leave l : leaves) {
            if (l.getStatus().equals(status)) {
                count++;
            }
        }
        return count;
    }
}