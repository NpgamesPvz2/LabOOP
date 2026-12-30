package hust.soict.it1.aims.media;

import javax.swing.JDialog;
import javax.swing.JLabel;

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
	
	public void play(JDialog dialog) {
		dialog.add(new JLabel("Playing Track: " + this.getTitle()));
		dialog.add(new JLabel("Track length: " + this.getLength()));
	}
	
	public boolean equals(Track obj) {
		if (obj.getTitle()==this.title&&obj.getLength()==this.length) return true;
		return false;
	}
}
