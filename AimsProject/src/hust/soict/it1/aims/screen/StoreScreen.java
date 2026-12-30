package hust.soict.it1.aims.screen;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

import hust.soict.it1.aims.cart.Cart;
import hust.soict.it1.aims.media.Media;
import hust.soict.it1.aims.store.Store;

public class StoreScreen extends JFrame {
	private Store store;
	private Cart cart;
	private ButtonListener btnListener;
	
	public StoreScreen(Store store, Cart cart) {
		this.store = store;
		this.cart = cart;
		btnListener = new ButtonListener();
		Container cp = getContentPane();
		cp.setLayout(new BorderLayout());
		
		cp.add(createNorth(),BorderLayout.NORTH);
		cp.add(createCenter(),BorderLayout.CENTER);
		
		setVisible(true);
		setTitle("Store");
		setSize(1024,768);
	}
	
	JPanel createNorth() {
		JPanel north = new JPanel();
		north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
		north.add(createMenuBar());
		north.add(createHeader());
		return north;
	}
	
	JMenuBar createMenuBar() {
		JMenu menu = new JMenu("Options");
		
		JMenu smUpdateStore = new JMenu("Update Store");
		JMenuItem tmp=null;
		
		tmp=new JMenuItem("Add Book");
		tmp.addActionListener(btnListener);
		smUpdateStore.add(tmp);
		
		tmp=new JMenuItem("Add CD");
		tmp.addActionListener(btnListener);
		smUpdateStore.add(tmp);
		
		tmp=new JMenuItem("Add DVD");
		tmp.addActionListener(btnListener);
		smUpdateStore.add(tmp);
		
		menu.add(smUpdateStore);
		
		tmp=new JMenuItem("View store");
		menu.add(tmp);
		tmp.addActionListener(btnListener);
		
		tmp=new JMenuItem("View cart");
		menu.add(tmp);
		tmp.addActionListener(btnListener);
		
		JMenuBar menuBar = new JMenuBar();
		menuBar.setLayout(new FlowLayout(FlowLayout.LEFT));
		menuBar.add(menu);
		
		return menuBar;
	}
	
	JPanel createHeader() {
		JPanel header = new JPanel();
		header.setLayout(new BoxLayout(header,BoxLayout.X_AXIS));
		
		JLabel title = new JLabel("AIMS");
		title.setFont(new Font(title.getFont().getName(),Font.PLAIN,50));
		title.setForeground(Color.CYAN);
		
		JButton cart = new JButton("View cart");
		cart.addActionListener(btnListener);
		cart.setPreferredSize(new Dimension(100,50));
		cart.setMaximumSize(new Dimension(100,50));
		
		header.add(Box.createRigidArea(new Dimension(10,10)));
		header.add(title);
		header.add(Box.createHorizontalGlue());
		header.add(cart);
		header.add(Box.createRigidArea(new Dimension(10,10)));
		
		return header;
	}
	
	JPanel createCenter() {
		JPanel center = new JPanel();
		center.setLayout(new GridLayout(3,3,2,2));
		
		ArrayList<Media> mediaInStore = store.getItemsInStore();
		for (int i=0;i<9;++i) {
			MediaStore cell;
			if (i<mediaInStore.size()) cell=new MediaStore(mediaInStore.get(i),cart);
			else cell=new MediaStore(null,cart);
			center.add(cell);
		}
		
		return center;
	}
	
	private class ButtonListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent e) {
			String button = e.getActionCommand();
			if (button.equals("Add Book")) {
				new AddBookToStoreScreen(store,cart);
			}
			else if (button.equals("Add CD")) {
				new AddCompactDiscToStoreScreen(store,cart);
			}
			else if (button.equals("Add DVD")) {
				new AddDigitalVideoDiscToStoreScreen(store,cart);
			}
			else if (button.equals("View cart")) {
				new CartScreen(cart,store);
			}
			else if (button.equals("View store")) {
				new StoreScreen(store,cart);
			}
		}
	}
}
