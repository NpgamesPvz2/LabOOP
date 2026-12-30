package hust.soict.it1.aims.screen;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import hust.soict.it1.aims.cart.Cart;
import hust.soict.it1.aims.exception.PlayerException;
import hust.soict.it1.aims.media.Media;
import hust.soict.it1.aims.media.Playable;

public class MediaStore extends JPanel {
	private Media media;
	private Cart cart;
	
	public MediaStore(Media media, Cart cart) {
		if (media==null||cart==null) return;
		ButtonListener btnListener = new ButtonListener();
		this.media=media;
		this.cart=cart;
		this.setLayout(new BoxLayout(this,BoxLayout.Y_AXIS));
		
		JLabel title = new JLabel(media.getTitle());
		title.setFont(new Font(title.getFont().getName(),Font.PLAIN,20));
		title.setAlignmentX(CENTER_ALIGNMENT);
		
		JLabel cost = new JLabel(""+media.getCost()+" $");
		cost.setAlignmentX(CENTER_ALIGNMENT);
		
		JPanel container = new JPanel();
		container.setLayout(new FlowLayout(FlowLayout.CENTER));
		
		JButton btnAdd=new JButton("Add to cart");
		container.add(btnAdd);
		btnAdd.addActionListener(btnListener);
		
		if (media instanceof Playable) {
			JButton btnPlay=new JButton("Play");
			container.add(btnPlay);
			btnPlay.addActionListener(btnListener);
		}
		
		this.add(Box.createVerticalGlue());
		this.add(title);
		this.add(cost);
		this.add(Box.createVerticalGlue());
		this.add(container);
		
		this.setBorder(BorderFactory.createLineBorder(Color.BLACK));
	}
	
	public void playMedia() throws PlayerException {
		JDialog dialog = new JDialog();
		dialog.setLayout(new GridLayout(10,1));
		((Playable) media).play(dialog);
		
		dialog.setTitle("Media Player");
		dialog.setSize(500,200);
		dialog.setVisible(true);
	}
	
	private class ButtonListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent event) {
			String button = event.getActionCommand();
			if (button.equals("Add to cart")) {
				JDialog dialog = new JDialog();
				dialog.setTitle("Notification");
				if (cart.addMedia(media)) {
					dialog.add(new JLabel("This item has been added"));
				}
				else {
					dialog.add(new JLabel("This item already exists"));
				}
				dialog.setSize(200,100);
				dialog.setVisible(true);
			}
			else {
				try {
					playMedia();
				} catch (PlayerException e) {
					PlayerException.getErrorMessage();
				}
			}
		}
	}
}
