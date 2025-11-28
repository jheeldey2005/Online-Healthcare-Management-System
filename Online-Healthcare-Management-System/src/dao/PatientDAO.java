package dao;

import model.Patient;
import java.util.List;

public interface PatientDAO {
    boolean addPatient(Patient p);
    Patient getPatientById(int id);
    List<Patient> getAllPatients();
    boolean updatePatient(Patient p);
    boolean deletePatient(int id);
}