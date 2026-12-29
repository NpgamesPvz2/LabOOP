package hust.soict.it1.aims.media;

public class DigitalVideoDisc extends Disc implements Playable {
	private static int nbDigitalVideoDisc=0;
	
	public DigitalVideoDisc() {
		super();
		this.setId(++nbDigitalVideoDisc);
	}
	
	public DigitalVideoDisc(String title) {
		super();
		this.setTitle(title);
		this.setId(++nbDigitalVideoDisc);
	}
	
	public DigitalVideoDisc(String title, String category, float cost) {
		super();
		this.setTitle(title);
		this.setCategory(category);
		this.setCost(cost);
		this.setId(++nbDigitalVideoDisc);
	}

	public DigitalVideoDisc(String title, String category, String director, float cost) {
		super();
		this.setTitle(title);
		this.setCategory(category);
		this.setDirector(director);
		this.setCost(cost);
		this.setId(++nbDigitalVideoDisc);
	}

	public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
		super();
		this.setTitle(title);
		this.setCategory(category);
		this.setLength(length);
		this.setDirector(director);
		this.setCost(cost);
		this.setId(++nbDigitalVideoDisc);
	}
	
	public boolean isMatch(String title) {
		String[] TitleWords=title.split(" ");
		String[] Words=this.getTitle().split(" ");
		for (String Word:Words) {
			for (String WordT:TitleWords) 
				if (Word.compareToIgnoreCase(WordT)==0) return true;
		}
		return false;
	}
	
	public void play() {
		System.out.println("Playing DVD: " + this.getTitle());
		System.out.println("DVD length: " + this.getLength());
	}
}
