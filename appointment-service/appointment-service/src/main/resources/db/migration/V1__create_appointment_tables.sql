CREATE TABLE appointment_slots (
                                   slot_id UUID PRIMARY KEY,
                                   doctor_id TEXT NOT NULL,
                                   starts_at TIMESTAMPTZ NOT NULL,
                                   UNIQUE (doctor_id, starts_at)
);

CREATE TABLE appointments (
                              appointment_id UUID PRIMARY KEY,
                              slot_id UUID NOT NULL REFERENCES appointment_slots(slot_id),
                              patient_id TEXT NOT NULL,
                              booked_at TIMESTAMPTZ NOT NULL DEFAULT now(),
                              UNIQUE (slot_id)
);