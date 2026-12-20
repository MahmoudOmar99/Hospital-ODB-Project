package hospital_odb;

import java.util.*;
import javax.persistence.*;

public class DB {

    private static final String DB_PATH = "db/hospital.odb";

    // ==================== 1. CREATE (الإضافة) ====================
    public static void addDoctor(Doctor d) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(d);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }

    public static void addPatient(Patient p) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(p);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }

    public static boolean addAppointment(int doctorId, int patientId, double fee) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        try {
            Doctor d = em.find(Doctor.class, doctorId);
            Patient p = em.find(Patient.class, patientId);
            if (d == null || p == null) return false;

            em.getTransaction().begin();
            Appointment app = new Appointment(d, p, fee);
            d.getAppointments().add(app);
            p.getAppointments().add(app);
            em.persist(app);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
            return false;
        } finally {
            em.close();
            emf.close();
        }
    }

    public static Doctor getDoctorById(int id) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        Doctor d = em.find(Doctor.class, id);
        em.close();
        emf.close();
        return d;
    }

    public static Patient getPatientById(int id) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        Patient p = em.find(Patient.class, id);
        em.close();
        emf.close();
        return p;
    }

    public static boolean updateDoctor(int id, String newName, String newSpecialty) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        try {
            Doctor d = em.find(Doctor.class, id);
            if (d == null) return false;
            em.getTransaction().begin();
            if (newName != null && !newName.isEmpty()) d.setName(newName);
            if (newSpecialty != null && !newSpecialty.isEmpty()) d.setSpecialty(newSpecialty);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            return false;
        } finally {
            em.close();
            emf.close();
        }
    }

    public static boolean updatePatient(int id, String newName, String newPhone) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        try {
            Patient p = em.find(Patient.class, id);
            if (p == null) return false;
            em.getTransaction().begin();
            if (newName != null && !newName.isEmpty()) p.setName(newName);
            if (newPhone != null && !newPhone.isEmpty()) p.setPhone(newPhone);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            return false;
        } finally {
            em.close();
            emf.close();
        }
    }

    public static boolean updateAppointmentFee(int id, double newFee) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        try {
            Appointment app = em.find(Appointment.class, id);
            if (app == null) return false;
            em.getTransaction().begin();
            app.setFee(newFee);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            return false;
        } finally {
            em.close();
            emf.close();
        }
    }

    public static boolean deleteDoctor(int id) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        try {
            Doctor d = em.find(Doctor.class, id);
            if (d == null) return false;
            em.getTransaction().begin();
            em.remove(d);
            em.getTransaction().commit();
            return true;
        } finally {
            em.close();
            emf.close();
        }
    }

    public static boolean deletePatient(int id) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        try {
            Patient p = em.find(Patient.class, id);
            if (p == null) return false;
            em.getTransaction().begin();
            em.remove(p);
            em.getTransaction().commit();
            return true;
        } finally {
            em.close();
            emf.close();
        }
    }

    public static boolean deleteAppointment(int id) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        try {
            Appointment app = em.find(Appointment.class, id);
            if (app == null) return false;
            em.getTransaction().begin();
            em.remove(app);
            em.getTransaction().commit();
            return true;
        } finally {
            em.close();
            emf.close();
        }
    }

    // TypedQuery + NamedQuery
    public static List<Doctor> getAllDoctors() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        TypedQuery<Doctor> q = em.createNamedQuery("Doctor.findAll", Doctor.class);
        List<Doctor> list = q.getResultList();
        em.close();
        emf.close();
        return list;
    }

    public static List<Patient> getAllPatients() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        TypedQuery<Patient> q = em.createNamedQuery("Patient.findAll", Patient.class);
        List<Patient> list = q.getResultList();
        em.close();
        emf.close();
        return list;
    }

    public static List<Appointment> getAllAppointments() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        TypedQuery<Appointment> q = em.createQuery("SELECT a FROM Appointment a", Appointment.class);
        List<Appointment> list = q.getResultList();
        em.close();
        emf.close();
        return list;
    }

    // Named Parameter (:specialty)
    public static List<Doctor> getDoctorsBySpecialty(String specialty) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        TypedQuery<Doctor> q = em.createNamedQuery("Doctor.findBySpecialty", Doctor.class);
        q.setParameter("specialty", specialty);
        List<Doctor> list = q.getResultList();
        em.close();
        emf.close();
        return list;
    }

    // Ordinal Parameter (?1)
    public static List<Appointment> getAppointmentsAboveFee(double minFee) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        TypedQuery<Appointment> q = em.createQuery(
            "SELECT a FROM Appointment a WHERE a.fee >= ?1", Appointment.class);
        q.setParameter(1, minFee);
        List<Appointment> list = q.getResultList();
        em.close();
        emf.close();
        return list;
    }

    // Aggregate Queries (COUNT, SUM, AVG)
    public static long getTotalAppointmentsCount() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        TypedQuery<Long> q = em.createQuery("SELECT COUNT(a) FROM Appointment a", Long.class);
        long count = q.getSingleResult();
        em.close();
        emf.close();
        return count;
    }

    public static double getTotalRevenue() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        TypedQuery<Double> q = em.createQuery("SELECT SUM(a.fee) FROM Appointment a", Double.class);
        Double sum = q.getSingleResult();
        em.close();
        emf.close();
        return (sum != null) ? sum : 0.0;
    }

    public static double getAverageFee() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(DB_PATH);
        EntityManager em = emf.createEntityManager();
        TypedQuery<Double> q = em.createQuery("SELECT AVG(a.fee) FROM Appointment a", Double.class);
        Double avg = q.getSingleResult();
        em.close();
        emf.close();
        return (avg != null) ? avg : 0.0;
    }
}
