package service;

import java.time.LocalDate;
import java.util.ArrayList;
import model.Officer;
import model.Soldier;

public class PersonnelService {
    public static final String[] RANKS = {
        "Sepoy", "Lance Corporal", "Corporal", "Sergeant",
        "Lieutenant", "Captain", "Major", "Colonel",
        "Brigadier", "General"
    };

    private ArrayList<Soldier> personnel = new ArrayList<>();

    public boolean addPerson(Soldier soldier) {
        if (searchSoldier(soldier.getId()) != null) {
            return false;
        }
        personnel.add(soldier);
        return true;
    }

    public ArrayList<Soldier> getAllPersonnel() {
        return personnel;
    }

    public Soldier searchSoldier(String id) {
        for (Soldier s : personnel) {
            if (s.getId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    public boolean updateSoldier(String id, String name, String phone,
                                 String rank, String unit) {
        Soldier s = searchSoldier(id);
        if (s != null) {
            if (!s.getRank().equals(rank)) {
                s.addHistory(LocalDate.now() + " - Rank changed from "
                        + s.getRank() + " to " + rank);
            }
            s.setName(name);
            s.setPhone(phone);
            s.setRank(rank);
            s.setUnit(unit);
            return true;
        }
        return false;
    }

    public boolean deleteSoldier(String id) {
        Soldier s = searchSoldier(id);
        if (s != null) {
            personnel.remove(s);
            return true;
        }
        return false;
    }

    // Rank Management: promote to next rank
    public boolean promoteSoldier(String id) {
        Soldier s = searchSoldier(id);
        if (s == null) {
            return false;
        }
        for (int i = 0; i < RANKS.length - 1; i++) {
            if (RANKS[i].equals(s.getRank())) {
                String newRank = RANKS[i + 1];
                s.addHistory(LocalDate.now() + " - Promoted from "
                        + s.getRank() + " to " + newRank);
                s.setRank(newRank);
                return true;
            }
        }
        return false;
    }

    public int countOfficers() {
        int count = 0;
        for (Soldier s : personnel) {
            if (s instanceof Officer) {
                count++;
            }
        }
        return count;
    }

    public int countSoldiers() {
        return personnel.size() - countOfficers();
    }
}
