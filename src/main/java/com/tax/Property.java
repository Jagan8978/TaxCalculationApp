package com.tax;

import java.sql.*;
import java.util.*;

import com.tax.Base;

public class Property extends Base {
 private double builtUpArea;
 private double ageFactor;
 private double baseValue;
 private boolean isInCity;
 
 public Property(double builtUpArea, double ageFactor, double baseValue, boolean isInCity) {
     this.builtUpArea = builtUpArea;
     this.ageFactor = ageFactor;
     this.baseValue = baseValue;
     this.isInCity = isInCity;
     this.taxAmount = 0.0;
 }
 
 @Override
 public double calculateTax() {
     if (isInCity) {
         // Property tax = (built-up area × age factor × base value) + (½ × built-up area)
         taxAmount = (builtUpArea * ageFactor * baseValue) + (0.5 * builtUpArea);
     } else {
         // Property tax = built-up area × age factor × base value
         taxAmount = builtUpArea * ageFactor * baseValue;
     }
     return taxAmount;
 }
 
 @Override
 public void displayDetails() {
     System.out.println("Built-up Area: " + builtUpArea + " sq.ft");
     System.out.println("Age Factor: " + ageFactor);
     System.out.println("Base Value: Rs." + baseValue);
     System.out.println("Location: " + (isInCity ? "In City" : "Outside City"));
     System.out.printf("Property Tax: Rs.%.2f\n", taxAmount);
 }
 
 public double getBuiltUpArea() {
     return builtUpArea;
 }
 
 public double getAgeFactor() {
     return ageFactor;
 }
 
 public double getBaseValue() {
     return baseValue;
 }
 
 public boolean isInCity() {
     return isInCity;
 }
 public void saveToDB() {
	    Connection conn = null;
	    PreparedStatement ps = null;
	    try {
	        conn = DBUtil.getConnection();
	        ps = conn.prepareStatement(
	            "INSERT INTO Property (builtUpArea, ageFactor, baseValue, isInCity, taxAmount) VALUES (?, ?, ?, ?, ?)"
	        );
	        ps.setDouble(1, builtUpArea);
	        ps.setDouble(2, ageFactor);
	        ps.setDouble(3, baseValue);
	        ps.setBoolean(4, isInCity);
	        ps.setDouble(5, taxAmount);
	        ps.executeUpdate();
	    } catch(SQLException e) {
	        e.printStackTrace();
	    } finally {
	        DBUtil.close(conn, ps, null);
	    }
	}

	public static void loadFromDB(ArrayList<Property> properties) {
	    Connection conn = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;
	    try {
	        conn = DBUtil.getConnection();
	        ps = conn.prepareStatement("SELECT * FROM Property");
	        rs = ps.executeQuery();
	        while(rs.next()) {
	            Property p = new Property(
	                rs.getDouble("builtUpArea"),
	                rs.getDouble("ageFactor"),
	                rs.getDouble("baseValue"),
	                rs.getBoolean("isInCity")
	            );
	            p.taxAmount = rs.getDouble("taxAmount");
	            properties.add(p);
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
	        ps = conn.prepareStatement("UPDATE Property SET taxAmount = ? WHERE builtUpArea = ? AND ageFactor = ? AND baseValue = ? AND isInCity = ?");
	        ps.setDouble(1, taxAmount);
	        ps.setDouble(2, builtUpArea);
	        ps.setDouble(3, ageFactor);
	        ps.setDouble(4, baseValue);
	        ps.setBoolean(5, isInCity);
	        ps.executeUpdate();
	    } catch(SQLException e) {
	        e.printStackTrace();
	    } finally {
	        DBUtil.close(conn, ps, null);
	    }
	}

}
