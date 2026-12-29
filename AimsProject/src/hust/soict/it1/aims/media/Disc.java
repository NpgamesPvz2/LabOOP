package hust.soict.it1.aims.media;

public class Disc extends Media {
	private int length;
	private String director;
	
	public Disc() {
		
	}
	
	public Disc(String title) {
		this.setTitle(title);
	}
	
	public Disc(String title, String category, float cost) {
		this.setTitle(title);
		this.setCategory(category);
		this.setCost(cost);
	}
	
	public Disc(String title, String category, String director, int length, float cost) {
		this.setTitle(title);
		this.setCategory(category);
		this.setLength(length);
		this.setDirector(director);
		this.setCost(cost);
	}

	public void setLength(int length) {
		this.length = length;
	}

	public void setDirector(String director) {
		this.director = director;
	}

	public int getLength() {
		return length;
	}

	public String getDirector() {
		return director;
	}	
}
