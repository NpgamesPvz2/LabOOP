package hust.soict.it1.aims.cart;

import java.util.function.Predicate;

import hust.soict.it1.aims.media.Media;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;

public class Cart {
	private ObservableList<Media> itemsOrdered = FXCollections.observableArrayList();
	
	public ObservableList<Media> getItemsOrdered() {
		return itemsOrdered;
	}
	
	public boolean contains(Media media) {
		for (Media m: itemsOrdered) if (m.equals(media)) return true;
		return false;
	}
	
	public boolean addMedia(Media media) {
		if (contains(media)) {
			System.out.println("This item already exists");
			return false;
		}
		itemsOrdered.add(media);
		System.out.println("This item has been added");
		return true;
	}
	
	public boolean removeMedia(Media media) {
		if (contains(media)==false) {
			System.out.println("This item doesn't exist");
			return false;
		}
		itemsOrdered.remove(media);
		System.out.println("This item has been removed");
		return true;
	}
	
	public float totalCost() {
		float sum = 0;
		for (Media i: itemsOrdered) {
			sum+=i.getCost();
		}
		return sum;
	}
	
	public void print() {
		
	}
	
	public FilteredList<Media> searchByIdInCart(int id) {
		FilteredList<Media> fItemsOrdered = new FilteredList<>(itemsOrdered);
		Predicate<Media> predicate = media -> (media.getId()==id);
	    fItemsOrdered.setPredicate(predicate);
	    return fItemsOrdered;
	}
	
	public FilteredList<Media> searchByTitleInCart(String title) {
		FilteredList<Media> fItemsOrdered = new FilteredList<>(itemsOrdered);
		Predicate<Media> predicate = media -> (media.isMatch(title));
		fItemsOrdered.setPredicate(predicate);
	    return fItemsOrdered;
	}
	
	public void emptyCart() {
		itemsOrdered.clear();
		System.out.println("This cart has been cleared");
	}
}
