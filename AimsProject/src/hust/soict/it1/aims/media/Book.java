package hust.soict.it1.aims.media;

import java.util.ArrayList;
import java.util.List;

public class Book extends Media {
	private List<String> authors = new ArrayList<String>();
	private static int nbBook=0;
	
	public Book() {
		this.setId(++nbBook);
	}
	
	public Book(String title, String category, float cost) {
		this.setTitle(title);
		this.setCategory(category);
		this.setCost(cost);
		this.setId(++nbBook);
	}

	public void addAuthor(String author) {
		if (authors.contains(author)==true) {
			System.out.println("This author name already exists!");
			return;
		}
		authors.add(author);
		System.out.println("This author name has been added!");
	}
	
	public void removeAuthor(String author) {
		if (authors.contains(author)==false) {
			System.out.println("This author name doesn't exist!");
			return;
		}
		authors.remove(author);
		System.out.println("This author name has been removed!");
	}
	
	public String toString() {
		return "Book - "+this.getTitle()+" - "+this.getCategory()+": "+this.getCost()+" $";
	}
}
