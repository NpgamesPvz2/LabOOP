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

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.it1.aims.cart.Cart;
import hust.soict.it1.aims.media.Media;
import hust.soict.it1.aims.store.Store;

public class AddItemToStoreScreen extends JFrame {
	protected Store store;
	protected Cart cart;
	protected JTextField tfTitle;
	protected JTextField tfCategory;
	protected JTextField tfCost;
	protected JButton btnAdd;
	protected ButtonListener btnListener;
	
	public AddItemToStoreScreen(Store store, Cart cart) {
		this.store = store;
		this.cart = cart;
		btnListener = new ButtonListener();
		Container cp = getContentPane();
		cp.setLayout(new BorderLayout());
		
		cp.add(createNorth(),BorderLayout.NORTH);
		cp.add(createCenter(),BorderLayout.CENTER);
		cp.add(createSouth(),BorderLayout.SOUTH);
		
		setVisible(true);
		setTitle("Add Item To Store");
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
		center.setLayout(new GridLayout(3,2));
		
		center.add(new JLabel("Title"));
		tfTitle = new JTextField();
		center.add(tfTitle);
		
		center.add(new JLabel("Category"));
		tfCategory = new JTextField();
		center.add(tfCategory);
		
		center.add(new JLabel("Cost"));
		tfCost = new JTextField();
		center.add(tfCost);
		
		return center;
	}
	
	JPanel createSouth() {
		JPanel south = new JPanel();
		south.setLayout(new FlowLayout(FlowLayout.CENTER));
		ButtonListener btnListener = new ButtonListener();
		
		btnAdd = new JButton("Add to store");
		btnAdd.setPreferredSize(new Dimension(200,100));
		btnAdd.addActionListener(btnListener);
		south.add(btnAdd);
		
		return south;
	}
	
	public boolean addMedia() {
		return true;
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
			else if (button.equals("View store")) {
				new StoreScreen(store,cart);
			}
			else if (button.equals("View cart")) {
				new CartScreen(cart,store);
			}
			else if (button.equals("Add to store")) {
				JDialog dialog = new JDialog();
				dialog.setTitle("Notification");
				if (addMedia()) {
					dialog.add(new JLabel("This item has been added"));
				}
				else {
					dialog.add(new JLabel("This item already exists"));
				}
				dialog.setSize(200,100);
				dialog.setVisible(true);
			}
		}
	}
}
