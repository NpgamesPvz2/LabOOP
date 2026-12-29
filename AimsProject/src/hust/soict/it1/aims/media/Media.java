package hust.soict.it1.aims.media;

public abstract class Media {
	private int id;
	private String title;
	private String category;
	private float cost;
	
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
	
	public boolean equals(Media obj) {
		if (obj.getTitle()==this.title) return true;
		return false;
	}
}
