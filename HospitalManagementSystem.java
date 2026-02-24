package com.learnJDBC;
import java.sql.DriverManager;
import java.util.Scanner;
import java.sql.*;
//Main class for the Hospital Management System
public class HospitalManagementSystem {
	// Database connection details
	private static final String url="jdbc:mysql://localhost:3306/hospital";
	private static final String username="root";
	private static final String password="Mythri123456$";

	public static void main(String[] args) {
		try {
			//Load JDBC Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
		}catch(ClassNotFoundException e) {
			e.printStackTrace();// Print error if driver not found
		}
		// Scanner to take user input
		Scanner scanner=new Scanner(System.in);
		try {
			//Connect to the database
			Connection connection=DriverManager.getConnection(url,username,password);
			// Create Patient and Doctor objects to handle related operations
			Patient patient=new Patient(connection,scanner);
			Doctor doctor=new Doctor(connection);
			//Menu-driven loop
			while(true) {
				System.out.println("Hospital Management System");
				System.out.println("1.Add Patient");
				System.out.println("2.View Patients");
				System.out.println("3.View Doctors");
				System.out.println("4.Book Appointments");
				System.out.println("5.Exit");
				System.out.println("Please Enter your choice");
				 // Get user's choice
				int choice=scanner.nextInt();
				// Perform action based on user choice
				switch(choice)
				{
				case 1:
					//Add Patient
					patient.addPatient();
					System.out.println();
					break;
				case 2:
					//View patient
					patient.viewPatients();
					System.out.println();
					break;
				case 3:
					//View Doctors
					doctor.viewDoctors();
					System.out.println();
					break;
				case 4:
					//Book Appointment
					bookAppointment(patient,doctor,connection,scanner);
					System.out.println();
					break;
				case 5:
					// Exit the system
					System.out.println("THANK YOU! FOR USING HOSPITAL MANAGEMENT SYSTEM!");
					return;
				default:
					//Handle invalid menu choice
					System.out.println("please Enter valid Input");
					break;
				}
				
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		// TODO Auto-generated method stub

	}
	// Method to book an appointment between patient and doctor
	public static void bookAppointment(Patient patient,Doctor doctor,Connection connection,Scanner scanner)
	{
		System.out.println("Please Enter Patient ID:");
		int patientID = scanner.nextInt();
		System.out.println("Please Enter Doctor ID:");
		int doctorID = scanner.nextInt();
		System.out.println("Please Enter Appointment Date(YYYY-MM-DD): ");
		String appointmentDate = scanner.next();
		// Check if both patient and doctor exist in the database
		if(patient.getPatientByID(patientID) && doctor.getDoctorByID(doctorID)) {
			// Check if doctor is available on the given date
			if(checkDoctorAvailability(doctorID,appointmentDate,connection)) {
				// SQL query to insert appointment
				String appointmentQuery = "INSERT INTO appointments (patients_id,doctor_id,appointment_date) values(?,?,?)";
				try {
					PreparedStatement preparedStatement = connection.prepareStatement(appointmentQuery);
					preparedStatement.setInt(1, patientID);
					preparedStatement.setInt(2, doctorID);
					preparedStatement.setString(3, appointmentDate);
					// Execute query and check if appointment was booked
					int rowsAffected = preparedStatement.executeUpdate();
					if(rowsAffected>0) {
						System.out.println("Appointment Booked");
					}else {
						System.out.println("Appointment could not be booked");
					}
				}catch(SQLException e) {
					e.printStackTrace();
				}
			}else {
				System.out.println("Doctor not availabe on this date!");// Doctor is already booked on that date
			}
		}else {
			System.out.println("Either doctor or Patient doesn't exist!!!");// Either patient or doctor does not exist
		}
	}
	// Method to check if a doctor is free on a given date
	public static boolean checkDoctorAvailability(int doctorID,String appointmentDate,Connection connection) {
		String query ="SELECT COUNT(*) FROM appointments WHERE doctor_id=? AND appointment_date=?";
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			preparedStatement.setInt(1, doctorID);
			preparedStatement.setString(2, appointmentDate);
			ResultSet resultset = preparedStatement.executeQuery();
			if(resultset.next()) {
				int count = resultset.getInt(1);// Number of existing appointments
				if(count == 0) {
					return true;// Doctor is available
				}else {
					return false;// Doctor already booked
				}
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return false;// Default to false in case of error
	}
	{
		
	}
}
