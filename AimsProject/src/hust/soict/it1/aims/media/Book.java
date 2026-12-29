package hust.soict.it1.aims.media;

import java.util.ArrayList;
import java.util.List;

public class Book {
	private int id;
	private String title;
	private String category;
	private float cost;
	private List<String> authors = new ArrayList<String>();
	
	public Book() {
		
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public float getCost() {
		return cost;
	}

	public void setCost(float cost) {
		this.cost = cost;
	}
	
	public void addAuthor(String author) {
		if (authors.contains(author)==true) {
			System.out.println("This author name already exists!");
			return;
		}
		authors.add(author);
	}
	
	public void removeAuthor(String author) {
		if (authors.contains(author)==false) {
			System.out.println("This author name doesn't exist!");
			return;
		}
		authors.remove(author);
	}
	
}
