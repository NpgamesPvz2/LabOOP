package hust.soict.it1.aims.media;

import java.util.ArrayList;

import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import hust.soict.it1.aims.exception.ComparisonException;
import hust.soict.it1.aims.exception.PlayerException;

public class CompactDisc extends Media implements Playable {
	private String artist;
	private ArrayList<Track> tracks = new ArrayList<Track>();
	private static int nbCD=0;
	
	public CompactDisc() {
		this.setId(++nbCD);
	}
	
	public CompactDisc(String title, String category, float cost) {
		this.setTitle(title);
		this.setCategory(category);
		this.setCost(cost);
		this.setId(++nbCD);
	}
	
	public CompactDisc(String title, String category, String artist, float cost) {
		this.setTitle(title);
		this.setCategory(category);
		this.artist = artist;
		this.setCost(cost);
		this.setId(++nbCD);
	}

	public String getArtist() {
		return artist;
	}
	
	public int getLength() {
		int sum=0;
		for (Track t: tracks) {
			sum+=t.getLength();
		}
		return sum;
	}
	
	public boolean contains(Track track) throws ComparisonException {
		for (Track t:tracks) if (track.equals(t)) return true;
		return false;
	}
	
	public void addTrack(Track track) throws ComparisonException {
		if (contains(track)) {
			System.out.println("This track already exists!");
			return;
		}
		tracks.add(track);
		System.out.println("This track has been added!");
	}
	
	public void removeTrack(Track track) throws ComparisonException {
		if (contains(track)==false) {
			System.out.println("This author name doesn't exist!");
			return;
		}
		tracks.remove(track);
		System.out.println("This track has been removed!");
	}
	
	public void play(JDialog dialog) throws PlayerException {
		if (this.getLength()>0) {
			dialog.add(new JLabel("Playing CD: " + this.getTitle()));
			dialog.add(new JLabel("CD length: " + this.getLength()));
			int Num=0;
			for (Track t: tracks) {
				dialog.add(new JLabel("Track Number "+(++Num)+":"));
				try {
					t.play(dialog);
				}
				catch(PlayerException e) {
					throw e;
				}
			}
		}
		else {
			PlayerException.getErrorMessage();
		}
	}
	
	public String toString() {
		return "CD - "+this.getTitle()+" - "+this.getCategory()+" - "+
				this.getArtist()+" - "+this.getLength()+": "+this.getCost()+" $";
	}
}
