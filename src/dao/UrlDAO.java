package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import model.Url;
import util.DBConnection;
public class UrlDAO {
	
	
	public void saveUrl(Url url) {

	    String sql =
	        "INSERT INTO urls(original_url, short_code) VALUES (?, ?)";

	    try {

	        Connection con =
	            DBConnection.getConnection();

	        PreparedStatement ps =
	            con.prepareStatement(sql);

	        ps.setString(1, url.getOriginalUrl());
	        ps.setString(2, url.getShortCode());

	        ps.executeUpdate();

	        System.out.println("URL Saved Successfully!");

	        con.close();

	    } catch (Exception e) {

	        e.printStackTrace();

	    }
	}
	public String getOriginalUrl(
	        String shortCode) {

	    return null;
	}
}
