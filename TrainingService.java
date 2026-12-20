package service;

import java.util.ArrayList;
import model.Training;

public class TrainingService {
    private ArrayList<Training> trainings = new ArrayList<>();

    public void addTraining(Training training) {
        trainings.add(training);
    }

    public ArrayList<Training> getAllTrainings() {
        return trainings;
    }
}
