package model;

public class Patient {
    private int patientId;
    private String name;
    private String dob;
    private String contact;
    private String address;

    public Patient() {}

    public Patient(int patientId, String name, String dob, String contact, String address) {
        this.patientId = patientId;
        this.name = name;
        this.dob = dob;
        this.contact = contact;
        this.address = address;
    }

    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}