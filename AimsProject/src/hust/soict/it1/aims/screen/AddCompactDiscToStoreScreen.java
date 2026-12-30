package hust.soict.it1.aims.screen;

import java.awt.GridLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.it1.aims.cart.Cart;
import hust.soict.it1.aims.exception.SetCostException;
import hust.soict.it1.aims.media.DigitalVideoDisc;
import hust.soict.it1.aims.store.Store;

public class AddCompactDiscToStoreScreen extends AddItemToStoreScreen {
	protected JTextField tfArtist;
	
	public AddCompactDiscToStoreScreen(Store store,Cart cart) {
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
		
		center.add(new JLabel("Artist"));
		tfArtist = new JTextField();
		center.add(tfArtist);
		
		center.add(new JLabel("Cost"));
		tfCost = new JTextField();
		center.add(tfCost);
		
		return center;
	}
	
	public boolean addMedia() {
		String title = tfTitle.getText();
		String category = tfCategory.getText();
		String artist = tfArtist.getText();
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
		return store.addMedia(new DigitalVideoDisc(title,category,artist,cost));
	}
}
