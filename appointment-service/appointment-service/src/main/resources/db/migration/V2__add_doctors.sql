CREATE TABLE public.doctors (
                                doctor_id TEXT PRIMARY KEY,
                                display_name TEXT NOT NULL,
                                specialty TEXT NOT NULL
);

INSERT INTO public.doctors (doctor_id, display_name, specialty)
VALUES ('doctor-01', 'Dr. Rao', 'General Medicine');

ALTER TABLE public.appointment_slots
    ADD CONSTRAINT appointment_slots_doctor_fk
        FOREIGN KEY (doctor_id) REFERENCES public.doctors (doctor_id);