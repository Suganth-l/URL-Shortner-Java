package model;

public class Url {
	
	private int id;
	private String originalUrl;
	private String shortCode;
	private int clickCount;
	
	public Url() {
	}

	public Url(String originalUrl, String shortCode) {
		super();
		this.originalUrl = originalUrl;
		this.shortCode = shortCode;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getOriginalUrl() {
		return originalUrl;
	}

	public void setOriginalUrl(String originalUrl) {
		this.originalUrl = originalUrl;
	}

	public String getShortCode() {
		return shortCode;
	}

	public void setShortCode(String shortCode) {
		this.shortCode = shortCode;
	}

	public int getClickCount() {
		return clickCount;
	}

	public void setClickCount(int clickCount) {
		this.clickCount = clickCount;
	}
	
	@Override
	public String toString() {
		return "Url [id=" + id +
				", originalUrl=" + originalUrl +
				", shortCode=" + shortCode +
				", clickCount=" + clickCount + "]";
	}
	

}
