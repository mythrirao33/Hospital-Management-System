package com.learnJDBC;
import java.sql.*;//importing
public class Doctor {//Class to manage Doctor-related operations in the database
	private Connection connection;// JDBC connection to the database
	public Doctor(Connection connection) {// Constructor: Initializes the Doctor object with a database connection
		this.connection=connection;
	}
	public void viewDoctors()// Method to view all doctors stored in the database
	{
		String query = "select * from doctors";//SQL Query to retrieve all doctors
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(query);// Prepare SQL statement to avoid SQL injection
			ResultSet resultset = preparedStatement.executeQuery();// Execute the query and store the result in ResultSet
			 // Print table headers
			System.out.println("Doctors: ");
			System.out.println("+--------------+----------------------+-------------------+");
			System.out.println("| Doctors ID   |  Name                | Specilization      |");
			System.out.println("+--------------+----------------------+-------------------+");
			// Loop through each doctor record in the ResultSet
			while(resultset.next())
			{
				int id = resultset.getInt("id");
				String name = resultset.getString("name");
				String Specialization = resultset.getString("Specialization");
				System.out.printf("|%-13s|%-21s|%-10s|\n", id, name, Specialization);
				System.out.println("+--------------+----------------------+-------------------+");
			}
		}catch(SQLException e)
			{
			
			    e.printStackTrace();
			}
			
			
		}
	public boolean getDoctorByID(int id)// Method to check if a doctor exists in the database by their ID
	{
		String query = "select * from doctors where ID =?";// SQL query with placeholder for ID
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(query);
			preparedStatement.setInt(1, id);
			ResultSet resultset = preparedStatement.executeQuery();
			if(resultset.next())// If the ResultSet has data, the doctor exists
			{
				return true;
			}
			else {
				return false;// Doctor not found
			}
		}catch(SQLException e) {e.printStackTrace();}
		return false;// Default return if exception occurs or doctor not found
	}

}
