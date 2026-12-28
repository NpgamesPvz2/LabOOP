package hust.soict.dsai.aims.store;

import hust.soict.dsai.aims.disc.DigitalVideoDisc;

public class Store {
	public static final int MAX_NUMBERS_STORED = 1000;
	private DigitalVideoDisc itemsInStore[] = new DigitalVideoDisc[MAX_NUMBERS_STORED];
	
	public void addDVD(DigitalVideoDisc dvd) {
		for (int i=0;i<MAX_NUMBERS_STORED;++i) {
			if (itemsInStore[i]==null) {
				itemsInStore[i]=dvd;
				System.out.println("The disc has been added!");
				return;
			}
		}
		System.out.println("The store is already full!");
	}
	
	public void removeDVD(DigitalVideoDisc dvd) {
		for (int i=0;i<MAX_NUMBERS_STORED;++i) {
			if (itemsInStore[i]!=null&&itemsInStore[i].equals(dvd)) {
				itemsInStore[i]=null;
				System.out.println("The disc has been removed!");
				for (int j=i+1;j<MAX_NUMBERS_STORED;++j) {
					itemsInStore[j-1]=itemsInStore[j];
				}
				itemsInStore[MAX_NUMBERS_STORED-1]=null;
				return;
			}
		}
		System.out.println("Couldn't find the disc!");
	}
}
