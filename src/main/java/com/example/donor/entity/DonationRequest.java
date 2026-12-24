// package com.example.donor.entity;

// import jakarta.persistence.Entity;
// import jakarta.persistence.EnumType;
// import jakarta.persistence.Enumerated;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// import jakarta.persistence.JoinColumn;
// import jakarta.persistence.ManyToOne;

// @Entity
// public class DonationRequest {
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;
//     @ManyToOne
//     @JoinColumn(name = "patient_id")
//     private User patient;
//     @ManyToOne
//     @JoinColumn(name = "donor_id")
//     private User donor;
//     @Enumerated(EnumType.STRING)
//     private Status status = Status.PENDING;

//     public enum Status { PENDING, APPROVED, COMPLETED, REJECTED }

//     // Getters and setters
// }



// package com.example.donor.entity;

// import jakarta.persistence.Entity;
// import jakarta.persistence.EnumType;
// import jakarta.persistence.Enumerated;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// import jakarta.persistence.JoinColumn;
// import jakarta.persistence.ManyToOne;

// @Entity
// public class DonationRequest {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @ManyToOne
//     @JoinColumn(name = "patient_id")
//     private User patient;

//     @ManyToOne
//     @JoinColumn(name = "donor_id")
//     private User donor;

//     @Enumerated(EnumType.STRING)
//     private Status status = Status.PENDING;

//     public enum Status {
//         PENDING,
//         APPROVED,
//         COMPLETED,
//         REJECTED
//     }

//     // ----- Getters and Setters -----
//     public Long getId() {
//         return id;
//     }

//     public void setId(Long id) {
//         this.id = id;
//     }

//     public User getPatient() {
//         return patient;
//     }

//     public void setPatient(User patient) {
//         this.patient = patient;
//     }

//     public User getDonor() {
//         return donor;
//     }

//     public void setDonor(User donor) {
//         this.donor = donor;
//     }

//     public Status getStatus() {
//         return status;
//     }

//     public void setStatus(Status status) {
//         this.status = status;
//     }
// }
