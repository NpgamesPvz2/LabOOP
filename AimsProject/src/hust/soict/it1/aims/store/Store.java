package hust.soict.it1.aims.store;

import java.util.ArrayList;

import hust.soict.it1.aims.media.Media;

public class Store {
	private ArrayList<Media> itemsInStore = new ArrayList<Media>();
		
	public void addMedia(Media media) {
		itemsInStore.add(media);
		System.out.println("This item has been added!");
	}
	
	public void removeMedia(Media media) {
		if (itemsInStore.contains(media)==false) {
			System.out.println("This item doesn't exist!");
			return;
		}
		itemsInStore.remove(media);
		System.out.println("This item has been removed!");
	}
}
