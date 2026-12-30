package hust.soict.it1.aims.store;

import java.util.ArrayList;

import hust.soict.it1.aims.media.Media;

public class Store {
	private ArrayList<Media> itemsInStore = new ArrayList<Media>();
	
	public ArrayList<Media> getItemsInStore() {
		return itemsInStore;
	}
	
	public boolean contains(Media media) {
		for (Media m: itemsInStore) {
			if (m.equals(media)) return true;
		}
		return false;
	}
	
	public void addMedia(Media media) {
		if (contains(media)) {
			System.out.println("This item already exists!");
			return;
		}
		itemsInStore.add(media);
		System.out.println("This item has been added!");
	}
	
	public void removeMedia(Media media) {
		if (contains(media)==false) {
			System.out.println("This item doesn't exist!");
			return;
		}
		itemsInStore.remove(media);
		System.out.println("This item has been removed!");
	}
	
	public void print() {
		System.out.println("***********************STORE***********************");
		System.out.println("Items:");
		int Num=0;
		for (Media m: itemsInStore) {
			++Num;
			System.out.println(Num+". "+m.toString());
		}
		System.out.println("***************************************************");
	}
	
	public Media searchWholeTitleInStore(String title) {
		for (Media m:itemsInStore) {
			if (m.getTitle().equals(title)) return m;
		}
		return null;
	}
}
