package hust.soict.it1.aims.media;

public class DigitalVideoDisc extends Disc implements Playable {
	private static int nbDigitalVideoDisc=0;
	
	public DigitalVideoDisc() {
		this.setId(++nbDigitalVideoDisc);
	}
	
	public DigitalVideoDisc(String title) {
		this.setTitle(title);
		this.setId(++nbDigitalVideoDisc);
	}
	
	public DigitalVideoDisc(String title, String category, float cost) {
		this.setTitle(title);
		this.setCategory(category);
		this.setCost(cost);
		this.setId(++nbDigitalVideoDisc);
	}
	
	public DigitalVideoDisc(String title, String category, String director, float cost) {
		this.setTitle(title);
		this.setCategory(category);
		this.setDirector(director);
		this.setCost(cost);
		this.setId(++nbDigitalVideoDisc);
	}

	public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
		this.setTitle(title);
		this.setCategory(category);
		this.setLength(length);
		this.setDirector(director);
		this.setCost(cost);
		this.setId(++nbDigitalVideoDisc);
	}
	
	public void play() {
		System.out.println("Playing DVD: " + this.getTitle());
		System.out.println("DVD length: " + this.getLength());
	}
	
	public String toString() {
		return "DVD - "+this.getTitle()+" - "+this.getCategory()+" - "+
				this.getDirector()+" - "+this.getLength()+": "+this.getCost()+" $";
	}
}
