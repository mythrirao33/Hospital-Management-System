package com.learnJDBC;
import java.sql.*;
import java.util.Scanner;//importing

public class Patient {// Class representing a Patient management system (adding, viewing, and checking patients)
	
	private Connection connection;// JDBC connection to the database
	private Scanner scanner;// Scanner to read user input from console
	// Constructor: initializes the Patient object with a database connection and scanner
	
	public Patient(Connection connection, Scanner scanner)
	{
		this.connection=connection;
		this.scanner=scanner;
	}
	public void addPatient()// Method to add a new patient into the database
	{
		// Get patient details from user input
		System.out.println("Enter Patient's Name");// Get patient name from user input
		String name=scanner.next();
		System.out.println("Enter Patient's Age");
		int age=scanner.nextInt();
		System.out.println("Enter Patient's Gender");
		String gender=scanner.next();
		try {
			// SQL query with placeholders (?) to insert a new patient record
			String Query="Insert into patients(name,age,gender) values (?,?,?)";//? represents placeholder
			PreparedStatement preparedStatement=connection.prepareStatement(Query);// Prepare the SQL statement to avoid SQL injection
			preparedStatement.setString(1,name);
			preparedStatement.setInt(2,age);
			preparedStatement.setString(3,gender);
			int affectedRows=preparedStatement.executeUpdate();// Execute the insert query and get number of affected rows
			// Check if insert was successful
			if(affectedRows>0) {
				System.out.println("Patient Added successfully");
			}
			else {
				System.out.println("Failed to add Patient!!");
			}
		}catch(SQLException e) {
			// Print any SQL-related error details
			e.printStackTrace();
		}
	}
	// Method to display all patients from the database
	public void viewPatients()
	{
		String query="select * from patients";// SQL query to fetch all patients
		try {
			PreparedStatement preparedStatement=connection.prepareStatement(query);
			ResultSet resultset=preparedStatement.executeQuery();
			// Display table header
			System.out.println("Patients: ");
			System.out.println("+----+-----------+----------------+------+-----------+");
			System.out.println("| Patient ID     | Name           | Age  | Gender    |");
			System.out.println("+----+-----------+----------------+------+-----------+");
			// Loop through all rows in the result set
			while(resultset.next())
			{
				int id = resultset.getInt("id");
				String name = resultset.getString("name");
				int age = resultset.getInt("age");
				String gender = resultset.getString("gender");
				
				System.out.printf("|%-13s|%-21s|%-6s|%-10s|\n", id, name, age, gender);
				System.out.println("+------------+-----------------+------+-----------+");
			}
		}catch(SQLException e)
		{
			e.printStackTrace();
		}
	}
	// Method to check if a patient exists by ID
	public boolean getPatientByID(int id)
	{
		String query = "select * from patients where ID =?";// SQL query to find patient by ID
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			preparedStatement.setInt(1, id);// Assign ID to the placeholder
			ResultSet resultset = preparedStatement.executeQuery();
			 // If the query returns a record, patient exists
			if(resultset.next())
			{
				return true;
			}
			else {
				return false;
			}
		}catch(SQLException e) 
		{
			e.printStackTrace();
		}
		return false;// Return false in case of exception or no patient found 
		}

}
