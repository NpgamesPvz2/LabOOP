package hust.soict.it1.aims.media;

public class DigitalVideoDisc extends Media {
	private String director;
	private int length;
	private static int nbDigitalVideoDisc=0;
	
	public DigitalVideoDisc() {
		super();
		this.id = ++nbDigitalVideoDisc;
	}
	
	public DigitalVideoDisc(String title) {
		super();
		this.title = title;
		this.id = ++nbDigitalVideoDisc;
	}
	
	public DigitalVideoDisc(String title, String category, float cost) {
		super();
		this.title = title;
		this.category = category;
		this.cost = cost;
		this.id = ++nbDigitalVideoDisc;
	}

	public DigitalVideoDisc(String title, String category, String director, float cost) {
		super();
		this.title = title;
		this.category = category;
		this.director = director;
		this.cost = cost;
		this.id = ++nbDigitalVideoDisc;
	}

	public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
		super();
		this.title = title;
		this.category = category;
		this.director = director;
		this.length = length;
		this.cost = cost;
		this.id = ++nbDigitalVideoDisc;
	}
	
	public void setDirector(String director) {
		this.director = director;
	}

	public void setLength(int length) {
		this.length = length;
	}

	public String getDirector() {
		return director;
	}
	
	public int getLength() {
		return length;
	}
	
	public boolean isMatch(String title) {
		String[] TitleWords=title.split(" ");
		String[] Words=this.title.split(" ");
		for (String Word:Words) {
			for (String WordT:TitleWords) 
				if (Word.compareToIgnoreCase(WordT)==0) return true;
		}
		return false;
	}
}
