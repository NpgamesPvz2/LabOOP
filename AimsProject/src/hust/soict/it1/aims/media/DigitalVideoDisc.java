package hust.soict.it1.aims.media;

import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import hust.soict.it1.aims.exception.PlayerException;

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
	
	public void play(JDialog dialog) throws PlayerException {
		if (this.getLength()>0) {
			dialog.add(new JLabel("Playing DVD: " + this.getTitle()));
			dialog.add(new JLabel("DVD length: " + this.getLength()));
		}
		else {
			PlayerException.getErrorMessage();
		}
	}
	
	public String toString() {
		return "DVD - "+this.getTitle()+" - "+this.getCategory()+" - "+
				this.getDirector()+" - "+this.getLength()+": "+this.getCost()+" $";
	}
}
