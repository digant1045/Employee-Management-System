package com.task;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class DatabaseOperation {

	private static Scanner sc = new Scanner(System.in);

	private static String driverClass = "com.mysql.cj.jdbc.Driver";
	private static String databaseUrl = "jdbc:mysql://localhost:3306/";
	private static String databaseName = "Employee";
	private static String databaseUserName = "root";
	private static String databasePassword = "Digant@1010";
	private static ResultSet resultSet = null;
	private static Connection connection = null;
	private static Statement statement = null;
	private static PreparedStatement preparedStatement = null;

	private static void openConnection() {
		try {
			Class.forName(driverClass);
			connection = DriverManager.getConnection(databaseUrl + databaseName, databaseUserName, databasePassword);
		} catch (ClassNotFoundException e) {
			System.out.println(e);
		} catch (SQLException e) {
			System.out.println(e);
		}
	}

	private static void closeConection() {
		try {
			if (resultSet != null)
				resultSet.close();

			if (preparedStatement != null)
				preparedStatement.close();

			if (statement != null)
				statement.close();

			if (connection != null)
				connection.close();
			
		} catch (SQLException e) {
			System.out.println(e);
		} catch (NullPointerException e) {
			System.out.println(e);
		}
	}

	private Employee employeeInfo() {
		Employee e = new Employee();
		System.out.println("Enter employee id:");
		e.setEmpId(sc.nextLong());
		sc.nextLine();

		System.out.println("Enter employee name:");
		e.setName(sc.nextLine());

		System.out.println("Enter employee age:");
		e.setAge(sc.nextInt());
		sc.nextLine();

		System.out.println("Enter employee gender:");
		e.setGender(sc.nextLine());

		System.out.println("Enter employee designation:");
		e.setEmpDesignation(sc.nextLine());

		System.out.println("Enter employee salary:");
		e.setSalary(sc.nextDouble());

		return e;
	}

	public static void getAllEmployeeData() {
		String query = "select * from emp";
		try {
			openConnection();
			statement = connection.createStatement();
			resultSet = statement.executeQuery(query);
			while (resultSet.next()) {
				System.out.println("Emp id          : " + resultSet.getLong(1));
				System.out.println("Emp name        : " + resultSet.getString(2));
				System.out.println("Emp age         : " + resultSet.getInt(3));
				System.out.println("Emp gender      : " + resultSet.getString(4));
				System.out.println("Emp designation : " + resultSet.getString(5));
				System.out.println("Emp salary      : " + resultSet.getDouble(6));
				System.out.println("----------------------------------------------");
			}
		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConection();
		}
	}

	public void getEmployeeById() {
		String query = "select * from emp where empid = ?";
		
		System.out.println("Enter employee id to get:");
		long id = sc.nextLong();
		try {
			openConnection();
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setLong(1, id);
			resultSet = preparedStatement.executeQuery();
			while (resultSet.next()) {
				System.out.println("Emp id          : " + resultSet.getLong(1));
				System.out.println("Emp name        : " + resultSet.getString(2));
				System.out.println("Emp age         : " + resultSet.getInt(3));
				System.out.println("Emp gender      : " + resultSet.getString(4));
				System.out.println("Emp designation : " + resultSet.getString(5));
				System.out.println("Emp salary      : " + resultSet.getDouble(6));
				System.out.println("----------------------------------------------");
			}
		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConection();
		}
	}

	public void insertEmployeeData() {

		String query = "insert into emp values(?, ?, ?, ?, ?, ?)";

		Employee emp = employeeInfo();

		try {
			openConnection();

			preparedStatement = connection.prepareStatement(query);

			preparedStatement.setLong(1, emp.getEmpId());
			preparedStatement.setString(2, emp.getName());
			preparedStatement.setInt(3, emp.getAge());
			preparedStatement.setString(4, emp.getGender());
			preparedStatement.setString(5, emp.getEmpDesignation());
			preparedStatement.setDouble(6, emp.getSalary());

			int row = preparedStatement.executeUpdate();

			if (row > 0) {
				System.out.println("Inserted successfully......");
			} else {
				System.out.println("Not inserted........");
			}

		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConection();
		}
	}

	public void updateEmployeeData() {

		String query = "update emp set name = ?, age = ?, gender = ?, desig = ?, salary = ? where empid = ?";

		System.out.println("Update employee info:");

		Employee emp;
		emp = employeeInfo();

		try {
			openConnection();

			preparedStatement = connection.prepareStatement(query);

			preparedStatement.setString(1, emp.getName());
			preparedStatement.setInt(2, emp.getAge());
			preparedStatement.setString(3, emp.getGender());
			preparedStatement.setString(4, emp.getEmpDesignation());
			preparedStatement.setDouble(5, emp.getSalary());
			preparedStatement.setLong(6, emp.getEmpId());

			int row = preparedStatement.executeUpdate();

			if (row > 0) {
				System.out.println("Updated successfully......");
			} else {
				System.out.println("Employee record not found!");
			}

		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConection();
		}
	}

	public void deleteEmployeeData() {
		String query = "delete from emp where empid = ?";

		System.out.println("Enter employee id to delete:");
		long id = sc.nextLong();
		try {
			openConnection();
			preparedStatement = connection.prepareStatement(query);
			preparedStatement.setLong(1, id);

			int row = preparedStatement.executeUpdate();

			if (row > 0)
				System.out.println("Deleted successfully......");
			else
				System.out.println("Employee record not found!");

		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConection();
		}
	}

}
