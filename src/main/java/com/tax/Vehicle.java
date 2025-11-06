package com.tax;

import java.sql.*;
import java.util.*;

import com.tax.Base;

//Vehicle.java
public class Vehicle extends Base {
 private String registrationNumber;
 private String brand;
 private double purchaseCost;
 private int maxVelocity;
 private int capacity;
 private int vehicleType; // 1=Petrol, 2=Diesel, 3=CNG/LPG
 
 public Vehicle(String registrationNumber, String brand, double purchaseCost, 
                int maxVelocity, int capacity, int vehicleType) {
     this.registrationNumber = registrationNumber;
     this.brand = brand;
     this.purchaseCost = purchaseCost;
     this.maxVelocity = maxVelocity;
     this.capacity = capacity;
     this.vehicleType = vehicleType;
     this.taxAmount = 0.0;
 }
 
 @Override
 public double calculateTax() {
     double costPercentage = 0;
     
     switch(vehicleType) {
         case 1: // Petrol
             costPercentage = 0.10;
             break;
         case 2: // Diesel
             costPercentage = 0.11;
             break;
         case 3: // CNG/LPG
             costPercentage = 0.12;
             break;
     }
     
     // Vehicle tax = velocity + capacity + percentage of purchase cost
     taxAmount = maxVelocity + capacity + (costPercentage * purchaseCost);
     return taxAmount;
 }
 
 @Override
 public void displayDetails() {
     System.out.println("Registration Number: " + registrationNumber);
     System.out.println("Brand: " + brand);
     System.out.println("Purchase Cost: Rs." + purchaseCost);
     System.out.println("Max Velocity: " + maxVelocity + " kmph");
     System.out.println("Capacity: " + capacity + " seats");
     String type = vehicleType == 1 ? "Petrol" : (vehicleType == 2 ? "Diesel" : "CNG/LPG");
     System.out.println("Vehicle Type: " + type);
     System.out.printf("Vehicle Tax: Rs.%.2f\n", taxAmount);
 }
 
 public String getRegistrationNumber() {
     return registrationNumber;
 }
 
 public String getBrand() {
     return brand;
 }
 
 public double getPurchaseCost() {
     return purchaseCost;
 }
 
 public int getMaxVelocity() {
     return maxVelocity;
 }
 
 public int getCapacity() {
     return capacity;
 }
 
 public int getVehicleType() {
     return vehicleType;
 }
 public void saveToDB() {
	    Connection conn = null;
	    PreparedStatement ps = null;
	    try {
	        conn = DBUtil.getConnection();
	        ps = conn.prepareStatement(
	            "INSERT INTO Vehicle (registrationNumber, brand, purchaseCost, maxVelocity, capacity, vehicleType, taxAmount) VALUES (?, ?, ?, ?, ?, ?, ?)"
	        );
	        ps.setString(1, registrationNumber);
	        ps.setString(2, brand);
	        ps.setDouble(3, purchaseCost);
	        ps.setInt(4, maxVelocity);
	        ps.setInt(5, capacity);
	        ps.setInt(6, vehicleType);
	        ps.setDouble(7, taxAmount);
	        ps.executeUpdate();
	    } catch(SQLException e) {
	        e.printStackTrace();
	    } finally {
	        DBUtil.close(conn, ps, null);
	    }
	}

	public static void loadFromDB(ArrayList<Vehicle> vehicles) {
	    Connection conn = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    try {
	        conn = DBUtil.getConnection();
	        ps = conn.prepareStatement("SELECT * FROM Vehicle");
	        rs = ps.executeQuery();
	        while(rs.next()) {
	            Vehicle v = new Vehicle(
	                rs.getString("registrationNumber"),
	                rs.getString("brand"),
	                rs.getDouble("purchaseCost"),
	                rs.getInt("maxVelocity"),
	                rs.getInt("capacity"),
	                rs.getInt("vehicleType")
	            );
	            v.taxAmount = rs.getDouble("taxAmount");
	            vehicles.add(v);
	        }
	    } catch(SQLException e) {
	        e.printStackTrace();
	    } finally {
	        DBUtil.close(conn, ps, rs);
	    }
	}
	public void updateTaxInDB() {
	    Connection conn = null;
	    PreparedStatement ps = null;
	    try {
	        conn = DBUtil.getConnection();
	        ps = conn.prepareStatement("UPDATE Vehicle SET taxAmount = ? WHERE registrationNumber = ?");
	        ps.setDouble(1, taxAmount);
	        ps.setString(2, registrationNumber);
	        ps.executeUpdate();
	    } catch(SQLException e) {
	        e.printStackTrace();
	    } finally {
	        DBUtil.close(conn, ps, null);
	    }
	}

}
