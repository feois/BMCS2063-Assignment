package utils;

import adt.implementations.ArrayList;
import adt.implementations.HashMap;
import adt.implementations.LinkedQueue;
import adt.interfaces.List;
import adt.interfaces.Map;
import adt.interfaces.Queue;
import modules.consultation.entity.Appointment;
import modules.consultation.entity.Consultation;
import modules.doctor.entity.Doctor;
import modules.doctor.entity.Schedule;
import modules.doctor.entity.TimeSlot;
import modules.patient.control.MaintenanceCtrl;
import modules.patient.entity.Maintenance;
import modules.patient.entity.Patient;
import modules.patient.entity.PatientQueue;
import modules.pharmacy.entity.Medicine;
import modules.treatment.entity.Treatment;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Context {
    public final Map<String, Medicine> medicines = new HashMap<>();
    public final Map<Medicine, Integer> inventory = new HashMap<>();
    public final List<Treatment> treatments = new ArrayList<>();
    public final List<Consultation> consultations = new ArrayList<>();
    public final List<Appointment> appointments = new ArrayList<>();
    public final Map<Integer, Patient> patients = new HashMap<>();
    public final Map<Integer, Maintenance> maintenances = new HashMap<>();
    public final Counter maintenanceCounter = new Counter(2000);
    public final Counter patientCounter = new Counter(1000);
    public final Counter queueCounter = new Counter(4000);
    public final Queue<PatientQueue> queue = new LinkedQueue<>();
    public final Map<Patient, List<Integer>> patientMaintenanceMap = new HashMap<>();
    public final Map<String, Doctor> doctors = new HashMap<>();
    public final Counter doctorCounter = new Counter(1000);

    public final Schedule morningSchedule = new Schedule(LocalTime.of(7, 0), LocalTime.of(12, 0));
    public final Schedule afternoonSchedule = new Schedule(LocalTime.of(12, 0), LocalTime.of(17, 0));
    public final Schedule nightSchedule = new Schedule(LocalTime.of(17, 0), LocalTime.of(22, 0));
    public final Schedule noSchedule = new Schedule(LocalTime.of(0, 0), LocalTime.of(0, 0));

    private void add(Patient p, int y, int m, int d, String s) {
        MaintenanceCtrl.addMaintenanceRecord(this, p, LocalDate.of(y, m, d), s);
    }

    private static double randomPrice() {
        // RM 5 - RM 20
        return 5 + ((double) Math.round(Math.random() * 150)) / 10;
    }

    private static int randomInt(int max) {
        return (int) Math.round(Math.random() * max);
    }

    private Map<Medicine, Integer> randomMedication() {
        var medication = new HashMap<Medicine, Integer>();
        var meds = new ArrayList<Medicine>();

        for (var entry : medicines) meds.add(entry.value());

        for (int i = randomInt(meds.size()); i > 0; i--) {
            medication.insert(meds.get(randomInt(meds.size() - 1)), randomInt(5));
        }

        return medication;
    }

    public Context() {
        Patient[] p = {
            new Patient(patientCounter.get(), "David", 34, "012-7763343", "david223@gmail.com"),
            new Patient(patientCounter.get(), "Sally", 25, "016-8172654", "sally2103@gmail.com"),
            new Patient(patientCounter.get(), "Micheal", 56, "011-78864443", "mic5152@gmail.com"),
            new Patient(patientCounter.get(), "Emma", 28, "019-2345678", "emma.wilson@gmail.com"),
            new Patient(patientCounter.get(), "James", 42, "017-3456789", "james.brown@gmail.com"),
            new Patient(patientCounter.get(), "Olivia", 31, "013-4567890", "olivia.davis@gmail.com"),
            new Patient(patientCounter.get(), "William", 39, "014-5678901", "william.miller@gmail.com"),
            new Patient(patientCounter.get(), "Sophia", 26, "015-6789012", "sophia.garcia@gmail.com"),
            new Patient(patientCounter.get(), "Benjamin", 45, "016-7890123", "benjamin.rodriguez@gmail.com"),
            new Patient(patientCounter.get(), "Isabella", 33, "017-8901234", "isabella.martinez@gmail.com"),
            new Patient(patientCounter.get(), "Lucas", 29, "018-9012345", "lucas.anderson@gmail.com"),
            new Patient(patientCounter.get(), "Mia", 37, "019-0123456", "mia.taylor@gmail.com"),
            new Patient(patientCounter.get(), "Henry", 48, "012-1234567", "henry.thomas@gmail.com"),
            new Patient(patientCounter.get(), "Charlotte", 24, "013-2345678", "charlotte.jackson@gmail.com"),
            new Patient(patientCounter.get(), "Alexander", 41, "014-3456789", "alexander.white@gmail.com"),
            new Patient(patientCounter.get(), "Amelia", 35, "015-4567890", "amelia.harris@gmail.com"),
            new Patient(patientCounter.get(), "Daniel", 52, "016-5678901", "daniel.martin@gmail.com"),
            new Patient(patientCounter.get(), "Harper", 27, "017-6789012", "harper.thompson@gmail.com"),
            new Patient(patientCounter.get(), "Matthew", 38, "018-7890123", "matthew.garcia@gmail.com"),
            new Patient(patientCounter.get(), "Evelyn", 30, "019-8901234", "evelyn.lee@gmail.com"),
        };
        
        for (var patient : p) patients.insert(patient.getId(), patient);

        add(p[0], 2024, 12, 15, "Upper respiratory infection: Cough, runny nose, sore throat");
        add(p[0], 2025, 3, 22, "Gastroenteritis: Nausea, vomiting, diarrhea - prescribed ORS");
        add(p[0], 2025, 7, 10, "Hypertension check-up: Blood pressure 140/90 - medication adjusted");
        add(p[1], 2024, 11, 8, "Common cold: Nasal congestion, sneezing, mild fever");
        add(p[1], 2025, 5, 18, "Urinary tract infection: Dysuria, frequency - antibiotics prescribed");
        add(p[2], 2025, 1, 25, "Type 2 diabetes: Blood sugar monitoring and medication review");
        add(p[2], 2025, 6, 12, "Diabetic follow-up: HbA1c improved, diet counseling provided");
        add(p[3], 2024, 10, 30, "Migraine headache: Severe headache, nausea - pain relief provided");
        add(p[3], 2025, 4, 16, "Tension headache: Stress-related headache - relaxation techniques advised");
        add(p[4], 2024, 9, 14, "Acute bronchitis: Persistent cough, chest congestion");
        add(p[4], 2025, 2, 7, "High cholesterol: Lipid panel review - dietary changes recommended");
        add(p[4], 2025, 8, 3, "Lower back pain: Muscle strain from lifting - physiotherapy referred");
        add(p[5], 2024, 12, 28, "Seasonal allergies: Rhinitis, watery eyes - antihistamines prescribed");
        add(p[5], 2025, 6, 21, "Skin rash: Allergic dermatitis on arms - topical steroid cream given");
        add(p[6], 2025, 1, 12, "Acid reflux: Heartburn, chest pain - antacids and lifestyle advice");
        add(p[6], 2025, 7, 29, "Insomnia: Sleep difficulties, fatigue - sleep hygiene counseling");
        add(p[7], 2024, 11, 20, "Menstrual irregularities: Heavy periods, cramping - iron supplements");
        add(p[7], 2025, 4, 8, "Yeast infection: Vaginal itching, discharge - antifungal treatment");
        add(p[8], 2025, 2, 24, "Hypertension: Blood pressure 150/95 - medication initiated");
        add(p[8], 2025, 8, 15, "Gout attack: Severe toe pain, swelling - anti-inflammatory prescribed");
        add(p[9], 2024, 10, 5, "Anxiety disorder: Panic attacks, restlessness - counseling referred");
        add(p[9], 2025, 5, 14, "Depression symptoms: Low mood, fatigue - medication review");
        add(p[10], 2025, 3, 9, "Athlete's foot: Fungal infection between toes - antifungal cream");
        add(p[10], 2025, 7, 22, "Knee injury: Sports-related strain - rest and ice therapy advised");
        add(p[11], 2024, 12, 3, "Eczema flare-up: Dry, itchy skin patches - moisturizers prescribed");
        add(p[11], 2025, 6, 5, "Contact dermatitis: Allergic reaction to jewelry - avoidance advised");
        add(p[12], 2024, 11, 17, "Constipation: Infrequent bowel movements - fiber supplements recommended");
        add(p[12], 2025, 3, 26, "Enlarged prostate: Urinary frequency, weak stream - medication started");
        add(p[12], 2025, 8, 8, "Arthritis: Joint pain and stiffness - anti-inflammatory treatment");
        add(p[13], 2025, 1, 19, "Acne: Facial breakouts - topical retinoid prescribed");
        add(p[13], 2025, 5, 27, "Strep throat: Sore throat, fever, swollen glands - antibiotics given");
        add(p[14], 2024, 12, 11, "Sinusitis: Facial pain, nasal congestion - decongestants prescribed");
        add(p[14], 2025, 4, 23, "Eye strain: Computer vision syndrome - eye drops and rest advised");
        add(p[15], 2025, 2, 14, "Thyroid disorder: Fatigue, weight gain - hormone therapy started");
        add(p[15], 2025, 7, 6, "Anemia: Low iron levels, weakness - iron supplements prescribed");
        add(p[16], 2024, 10, 22, "Asthma exacerbation: Wheezing, shortness of breath - inhaler adjusted");
        add(p[16], 2025, 6, 18, "Pneumonia: Chest infection, fever - antibiotics and rest prescribed");
        add(p[17], 2025, 1, 31, "Irritable bowel syndrome: Abdominal pain, bloating - dietary advice");
        add(p[17], 2025, 5, 9, "Food poisoning: Severe nausea, diarrhea - hydration therapy");
        add(p[18], 2024, 11, 25, "Minor cut: Laceration on hand - cleaned and bandaged");
        add(p[18], 2025, 4, 12, "Muscle sprain: Neck pain from poor posture - muscle relaxants given");
        add(p[19], 2025, 3, 5, "Obesity consultation: Weight management plan - diet and exercise advice");
        add(p[19], 2025, 8, 1, "Prediabetes: Elevated blood sugar - lifestyle modification counseling");

        List<Schedule> d1weeklySchedule = new ArrayList<>(7);
        d1weeklySchedule.add(morningSchedule);
        d1weeklySchedule.add(afternoonSchedule);
        d1weeklySchedule.add(nightSchedule);
        d1weeklySchedule.add(morningSchedule);
        d1weeklySchedule.add(afternoonSchedule);
        d1weeklySchedule.add(noSchedule);
        d1weeklySchedule.add(noSchedule);

        List<Schedule> d2weeklySchedule = new ArrayList<>(7);
        d2weeklySchedule.add(afternoonSchedule);
        d2weeklySchedule.add(nightSchedule);
        d2weeklySchedule.add(morningSchedule);
        d2weeklySchedule.add(afternoonSchedule);
        d2weeklySchedule.add(nightSchedule);
        d2weeklySchedule.add(noSchedule);
        d2weeklySchedule.add(noSchedule);

        List<Schedule> d3weeklySchedule = new ArrayList<>(7);
        d3weeklySchedule.add(nightSchedule);
        d3weeklySchedule.add(morningSchedule);
        d3weeklySchedule.add(afternoonSchedule);
        d3weeklySchedule.add(nightSchedule);
        d3weeklySchedule.add(morningSchedule);
        d3weeklySchedule.add(noSchedule);
        d3weeklySchedule.add(noSchedule);

        Doctor[] d = {
            new Doctor(doctorCounter.get(), "Ben Dover", 28, "011-3468794", "bendover@gmail.com", d1weeklySchedule),
            new Doctor(doctorCounter.get(), "Sumting Wong", 35, "016-7249638", "sumtingwong@gmail.com", d2weeklySchedule),
            new Doctor(doctorCounter.get(), "Jack Orph", 31, "019-8131987", "jackorph@gmail.com", d3weeklySchedule),
        };

        TimeSlot timeslot = new TimeSlot(LocalDateTime.of(2025, 9, 1, 8, 0), LocalDateTime.of(2025, 9, 1, 9, 0));
        d[0].addBookedSlot(timeslot);

        for (var doctor : d) doctors.insert(doctor.getId(), doctor);

        consultations.add(new Consultation("C001", p[0], d[0], LocalDateTime.of(2025, 8, 24, 12, 45), "", ""));
        consultations.add(new Consultation("C002", p[1], d[1], LocalDateTime.of(2025, 7, 05, 14, 30), "", ""));
        consultations.add(new Consultation("C003", p[2], d[2], LocalDateTime.of(2025, 6, 19, 15, 20), "", ""));

        appointments.add(new Appointment("A001", p[0], d[0], LocalDateTime.of(2025, 8, 24, 12, 00), "Done"));
        appointments.add(new Appointment("A002", p[1], d[1], LocalDateTime.of(2025, 7, 05, 14, 00), "Done"));
        appointments.add(new Appointment("A003", p[2], d[2], LocalDateTime.of(2025, 6, 19, 15, 00), "Done"));

        Medicine[] m = {
            new Medicine("M001", "Ibuprofen", randomPrice()),
            new Medicine("M002", "Paracetamol", randomPrice()),
            new Medicine("M003", "Panadol", randomPrice()),
            new Medicine("M004", "Aspirin", randomPrice()),
            new Medicine("M005", "Cough Syrup", randomPrice()),
            new Medicine("M006", "Gaviscon", randomPrice()),
            new Medicine("M007", "Antibiotics", randomPrice()),
            new Medicine("M008", "Brufen", randomPrice()),
            new Medicine("M009", "Tiger Balm", randomPrice()),
        };

        for (var medicine : m) {
            medicines.insert(medicine.getId(), medicine);
            inventory.insert(medicine, randomInt(100));
        }

        inventory.insert(m[0], 3);

        var tm1 = new HashMap<Medicine, Integer>();

        tm1.insert(m[0], 5);

        treatments.add(new Treatment("T001", "fever", tm1, "2025-01-01", d[0], p[0]));
        treatments.add(new Treatment("T002", "cold", randomMedication(), "2025-02-02", d[0], p[0]));
        treatments.add(new Treatment("T003", "flu", randomMedication(), "2025-03-03", d[0], p[0]));
        treatments.add(new Treatment("T004", "cough", randomMedication(), "2025-04-04", d[1], p[1]));
        treatments.add(new Treatment("T005", "allergy", randomMedication(), "2025-05-05", d[1], p[1]));
    }
}
