package hust.soict.it1.aims.media;

import java.util.ArrayList;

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
	
	public void addTrack(Track track) {
		if (tracks.contains(track)==true) {
			System.out.println("This track already exists!");
			return;
		}
		tracks.add(track);
		System.out.println("This track has been added!");
	}
	
	public void removeTrack(Track track) {
		if (tracks.contains(track)==false) {
			System.out.println("This author name doesn't exist!");
			return;
		}
		tracks.remove(track);
		System.out.println("This track has been removed!");
	}
	
	public void play() {
		System.out.println("Playing CD: " + this.getTitle());
		System.out.println("CD length: " + this.getLength());
		int Num=0;
		for (Track t: tracks) {
			System.out.println("Track Number "+(++Num)+":");
			t.play();
		}
	}
	
	public String toString() {
		return "CD - "+this.getTitle()+" - "+this.getCategory()+" - "+
				this.getArtist()+" - "+this.getLength()+": "+this.getCost()+" $";
	}
}
