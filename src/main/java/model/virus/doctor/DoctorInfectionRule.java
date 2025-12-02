package model.virus.doctor;

import model.virus.VirusBoard;

public interface DoctorInfectionRule {
  boolean shouldInfect(Doctor doctor, VirusBoard board);
}
