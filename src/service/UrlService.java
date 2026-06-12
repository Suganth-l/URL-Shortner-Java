package service;

import java.util.Random;

public class UrlService {
	
	private static final String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
	
	public String generateShortCode() {
		
		Random random = new Random();
		
		StringBuilder sb = new StringBuilder();
		
		for(int i=0;i<6;i++) {
			
			int index = random.nextInt(characters.length());
			
			sb.append(characters.charAt(index));
		}
		
		return sb.toString();
	}

}
