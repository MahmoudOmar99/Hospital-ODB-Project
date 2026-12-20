package hospital_odb;

import javax.persistence.*;

@Entity
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @ManyToOne
    @JoinColumn(name = "doctor", nullable = false)
    private Doctor doctor;

    @ManyToOne
    @JoinColumn(name = "patient", nullable = false)
    private Patient patient;

    private double fee;

    public Appointment() {}

    public Appointment(Doctor doctor, Patient patient, double fee) {
        this.doctor = doctor;
        this.patient = patient;
        this.fee = fee;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Doctor getDoctor() { return doctor; }
    public void setDoctor(Doctor doctor) { this.doctor = doctor; }

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }

    public double getFee() { return fee; }
    public void setFee(double fee) { this.fee = fee; }

    @Override
    public String toString() {
        String dName = (doctor != null) ? doctor.getName() : "N/A";
        String pName = (patient != null) ? patient.getName() : "N/A";
        return "Appointment [ID=" + id + ", Doctor=" + dName + ", Patient=" + pName + ", Fee=" + fee + " EGP]";
    }
}
