package hust.soict.it1.aims.screen;

import java.awt.GridLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.it1.aims.cart.Cart;
import hust.soict.it1.aims.exception.SetCostException;
import hust.soict.it1.aims.exception.SetLengthException;
import hust.soict.it1.aims.media.DigitalVideoDisc;
import hust.soict.it1.aims.store.Store;

public class AddDigitalVideoDiscToStoreScreen extends AddItemToStoreScreen {
	protected JTextField tfLength;
	protected JTextField tfDirector;
	
	public AddDigitalVideoDiscToStoreScreen(Store store, Cart cart) {
		super(store,cart);
	}
	
	JPanel createCenter() {
		JPanel center = new JPanel();
		center.setLayout(new GridLayout(5,2));
		
		center.add(new JLabel("Title"));
		tfTitle = new JTextField();
		center.add(tfTitle);
		
		center.add(new JLabel("Category"));
		tfCategory = new JTextField();
		center.add(tfCategory);
		
		center.add(new JLabel("Length"));
		tfLength = new JTextField();
		center.add(tfLength);
		
		center.add(new JLabel("Director"));
		tfDirector = new JTextField();
		center.add(tfDirector);
		
		center.add(new JLabel("Cost"));
		tfCost = new JTextField();
		center.add(tfCost);
		
		return center;
	}
	
	public boolean addMedia() {
		String title = tfTitle.getText();
		String category = tfCategory.getText();
		String director = tfDirector.getText();
		float cost = 0;
		try {
			cost = Float.parseFloat(tfCost.getText());
		}
		catch (Exception e) {
			SetCostException.getErrorMessage();
			return false;
		}
		if (cost<0) {
			SetCostException.getErrorMessage();
			return false;
		}
		
		int length = 0;
		try {
			length = Integer.parseInt(tfLength.getText());
		}
		catch (Exception e) {
			SetLengthException.getErrorMessage();
			return false;
		}
		if (length<=0) {
			SetCostException.getErrorMessage();
			return false;
		}
		return store.addMedia(new DigitalVideoDisc(title,category,director,length,cost));
	}
}
