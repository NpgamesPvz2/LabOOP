package hust.soict.it1.aims.media;

import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import hust.soict.it1.aims.exception.ComparisonException;
import hust.soict.it1.aims.exception.PlayerException;

public class Track implements Playable {
	private String title;
	private int length;
	
	public Track() {
		
	}
	
	public Track(String title) {
		this.title = title;
	}
	
	public Track(String title, int length) {
		this.title = title;
		this.length = length;
	}

	public String getTitle() {
		return title;
	}

	public int getLength() {
		return length;
	}
	
	public void play(JDialog dialog) throws PlayerException {
		if (this.getLength()>0) {
			dialog.add(new JLabel("Playing Track: " + this.getTitle()));
			dialog.add(new JLabel("Track length: " + this.getLength()));
		}
		else {
			PlayerException.getErrorMessage();
		}
	}
	
	public boolean equals(Track obj) throws ComparisonException {
		if (obj instanceof Track) {
			if ((((Track)obj).getTitle().equals(this.title))
					&&((Track)obj).getLength()==this.length)
					return true;
		}
		else {
			ComparisonException.getErrorMessage();
		}
		return false;
	}
}
