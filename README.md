

# DermaDesk: Dermatology Clinic Appointment and Service Booking System

## Overview

DermaDesk is a Java-based desktop application designed to simplify appointment scheduling and service booking for dermatology clinics. It provides customers with a convenient way to explore available clinic services, review their prices and estimated durations, and request appointments based on their preferred schedules.

The system also provides clinic staff with tools to manage service information and appointment requests. Staff can review bookings and confirm, reschedule, reject, or cancel appointments. A scheduling conflict checker helps prevent overlapping appointments by considering existing pending, confirmed, and rescheduled bookings.

## General Objectives
The general objective of this project is to develop a simple Java-based dermatology clinic appointment system that allows customers to browse services and prices, book available schedules, and view booking status, while enabling clinic staff to manage appointments and prevent scheduling conflicts.

## Specific Onjectives
The specific objectives of this project are: 
1. To provide separate customer and staff interfaces with access to functions based on the 
selected account role. 
2. To display the clinic's available dermatology services, descriptions, prices, and estimated 
service durations. 
3. To allow customers to select a service and choose a preferred appointment date and time. 
4. To check the appointment schedule and prevent bookings that overlap with an existing 
active appointment. 
5. To allow clinic staff to confirm, reschedule, reject, or cancel customer appointments. 
6. To allow customers to view their appointment details and the latest booking status. 
7. To allow authorized staff to add, update, or mark clinic services as unavailable and 
maintain the displayed price list. 

## Key Features

- **Service Catalog** – Displays available dermatology services, including their descriptions, prices, and estimated durations.
- **Appointment Booking** – Allows customers to select a service and request an appointment based on an available date and time.
- **Appointment Status Tracking** – Enables customers to view the current status of their appointment requests.
- **Appointment Management** – Allows clinic staff to confirm, reschedule, reject, or cancel customer bookings.
- **Schedule Conflict Checking** – Prevents overlapping appointments by checking existing reservations before accepting a requested schedule.
- **Service Management** – Allows authorized staff to maintain the clinic's service list and update service prices.

## Target Users

- **Customers** – Individuals who want to browse dermatology services and schedule clinic appointments.
- **Clinic Owner and Staff** – Personnel responsible for maintaining service information and handling appointment requests.


## JAVA AND OOP CONCEPTS

This section explains how the project will apply the concepts learned in OOP 101.

| OOP Concept | How It Will Be Used |
|---|---|
| **Classes and Objects** | Use classes such as `UserAccount`, `Service`, `Appointment`, `BookingManager`, `ServiceCatalog`, and `DermaDeskApp` to represent users, clinic services, bookings, and the system's main functions. |
| **Methods** | Use methods to display services, calculate appointment end times, check schedule availability, create bookings, update appointment status, reschedule appointments, and manage service prices. |
| **Encapsulation** | Keep user details, service information, and appointment data in private attributes. Use public getters, setters, and methods to access or update the data. |
| **Inheritance** | Inheritance is not required for the basic version If the team has enough time, `CustomerAccount` and `StaffAccount` may extend a common `UserAccount` class. |
| **Polymorphism** | Polymorphism may be demonstrated if `CustomerAccount` and `StaffAccount` are implemented as subclasses with their own `displayMenu()` methods. It can be omitted if the basic design does not need it. |
| **Abstraction** | Provide methods such as `checkAvailability()` and `rescheduleAppointment()` so the user interface does not need to handle the internal scheduling checks. |
| **Exception Handling** | Handle empty customer details, invalid date or time formats, invalid prices, and attempts to book or reschedule an unavailable time to prevent errors and keep the system running properly. |
| **Arrays / Collections** | Use `ArrayList` or other suitable Java collections to store user accounts, available services, and appointment records. |


## TEAM RESPONSIBILITIES

The following table shows the assigned tasks and responsibilities of each team member in preparing the project proposal.

| Team Member | Assigned Tasks |
|---|---|
| **Borabo, Aljay Emmanuel O.** | - |
| **Marquez, Aaron Ezekiel C.** | Leader - Programmer/organization of content/System Outline |
| **Pajarillo, John Micheal C.** | Programmer/Proofreader/Documentation |


## Applicant Module

This section presents the main interfaces and features of the DermaDesk Dermatology Clinic Appointment System.

<p align="center">
  <img width="1230" height="800" alt="HP" ![Homepage](https://raw.githubusercontent.com/25-07940-cipher/OOP-JAVA-APPOINTMENTSYSTEM-DERMADESK/main/images/Screenshots-Sample/HP.png) />

</p>

### 1. Customer Portal – Appointment Request

<p align="center">
  <img width="1230" height="800" alt="AppointmentRequesting" src="https://github.com/user-attachments/assets/09c99e5b-a949-4d46-907d-cc054f474310" />

</p>

<p align="center">
  <i>
    The Customer Portal allows customers to request an appointment by entering their name, selecting a dermatology service, and choosing their preferred date and time. It also displays appointment history, including the service, schedule, duration, and booking status. Customers can refresh their bookings or return to the home page.
  </i>
</p>

---
## Staff Module

This section presents the features of the DermaDesk Dermatology Clinic Staff Section System.

### Clinic Staff Login

<p align="center">
  <img width="1226" height="797" alt="StaffLogIn" src="https://github.com/user-attachments/assets/fed865ca-d0f4-4d74-8111-95d09c900faf" />

</p>

<br>

<p align="center">
  <i>
    The Clinic Staff Login requires password verification before staff can access appointment management features. It helps restrict access to staff functions and prevents unauthorized users from managing clinic appointments.
  </i>
</p>

<br>

### Clinic Staff Dashboard – Confirmed Appointments

<p align="center">
  <img width="1227" height="793" alt="Status_Confirmed" src="https://github.com/user-attachments/assets/8aa2225e-4d44-46c3-83be-7881a684235f" />

</p>

<p align="center">
  <i>
    The Clinic Staff Dashboard allows staff to manage customer appointment requests. It displays customer information, selected services, appointment dates, times, durations, and booking statuses. Staff can confirm, reschedule, reject, cancel, or refresh appointments. They can also manage clinic services through the Service Catalog.
  </i>
</p>

---

### Clinic Staff Dashboard – Pending Appointments

<p align="center">
 <img width="1232" height="800" alt="Status_Pending" src="https://github.com/user-attachments/assets/b839b61b-c3f9-4807-a327-6a27a0b5e9ba" />

</p>

<br>

<p align="center">
  <i>
    This interface displays appointment requests with a Pending status. These appointments are waiting for staff action. Staff can select an appointment and confirm, reschedule, reject, or cancel the booking. This feature helps organize and manage customer appointment requests.
  </i>
</p>

<br>

## Technologies and Concepts

The system will be developed using Java and its object-oriented programming principles.

- Java Swing for the desktop graphical user interface.
- Classes and objects for organizing system components.
- Encapsulation and abstraction for managing data and system operations.
- Methods for implementing system functionalities.
- Arrays or collections for storing and managing records.
- Exception handling for managing invalid inputs and unexpected operations.

## Limitations

- The system does not support online payments or refunds.
- It does not integrate with external appointment booking platforms.
- It does not support multiple clinic branches, rooms, or separate scheduling calendars.
- It does not provide cloud-based or multi-device access.
- It does not send SMS or email notifications.
- It does not provide online consultations, medical records management, or medical diagnosis.

