package hust.soict.it1.aims.media;

import java.util.Comparator;
import hust.soict.it1.aims.comparator.MediaComparatorByTitleCost;
import hust.soict.it1.aims.exception.ComparisonException;
import hust.soict.it1.aims.comparator.MediaComparatorByCostTitle;

public abstract class Media {
	private int id;
	private String title;
	private String category;
	private float cost;
	public static final Comparator<Media> COMPARE_BY_TITLE_COST = 
			new MediaComparatorByTitleCost();
	public static final Comparator<Media> COMPARE_BY_COST_TITLE = 
			new MediaComparatorByCostTitle();
	
	public Media() {
		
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
	
	public boolean isMatch(String title) {
		String[] TitleWords=title.split(" ");
		String[] Words=this.getTitle().split(" ");
		for (String Word:Words) {
			for (String WordT:TitleWords) 
				if (Word.compareToIgnoreCase(WordT)==0) return true;
		}
		return false;
	}
	
	public boolean equals(Object obj) {
		if (obj instanceof Media) {
			if (((Media)obj).getTitle().equals(this.title)) return true;
		}
		else {
			ComparisonException.getErrorMessage();
		}
		return false;
	}
}
