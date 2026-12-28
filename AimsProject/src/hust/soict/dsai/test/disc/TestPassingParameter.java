package hust.soict.dsai.test.disc;

import hust.soict.dsai.aims.disc.DigitalVideoDisc;

public class TestPassingParameter {

	public static void main(String[] args) {
		DigitalVideoDisc jungleDVD = new DigitalVideoDisc("Jungle");
		DigitalVideoDisc cinderellaDVD = new DigitalVideoDisc("Cinderella");
		
		DigitalVideoDisc dvdList[] = {jungleDVD,cinderellaDVD};
		swap(dvdList);
		jungleDVD=dvdList[0];
		cinderellaDVD=dvdList[1];
		System.out.println("jungle dvd title: "+jungleDVD.getTitle());
		System.out.println("cinderella dvd title: "+cinderellaDVD.getTitle());
		
		changeTitle(jungleDVD,cinderellaDVD.getTitle());
		System.out.println("jungle dvd title: "+jungleDVD.getTitle());
	}
	
	public static void changeTitle(DigitalVideoDisc dvd,String title) {
		String oldTitle=dvd.getTitle();
		dvd.setTitle(title);
		dvd=new DigitalVideoDisc(oldTitle);
	}
	
	public static void swap(Object... oList) {
		Object tmp=oList[0];
		oList[0]=oList[1];
		oList[1]=tmp;
	}
}
