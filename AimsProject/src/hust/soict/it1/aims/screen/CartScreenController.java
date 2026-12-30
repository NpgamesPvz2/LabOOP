package hust.soict.it1.aims.screen;

import java.awt.GridLayout;

import javax.swing.JDialog;
import javax.swing.JLabel;

import hust.soict.it1.aims.cart.Cart;
import hust.soict.it1.aims.exception.PlayerException;
import hust.soict.it1.aims.media.Media;
import hust.soict.it1.aims.media.Playable;
import hust.soict.it1.aims.store.Store;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.ListChangeListener;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class CartScreenController {
	private Cart cart;
	private Store store;
	@FXML
	private TableView<Media> tblMedia;
	@FXML
	private TableColumn<Media,String> colMediaTitle;
	@FXML
	private TableColumn<Media,String> colMediaCategory;
	@FXML
	private TableColumn<Media,Float> colMediaCost;
	@FXML
	private Button btnPlay;
	@FXML
	private Button btnRemove;
	@FXML 
	private TextField tfFilter;
	@FXML
	private RadioButton radioBtnFilterId;
	@FXML
	private RadioButton radioBtnFilterTitle;
	@FXML
	private Button btnPlaceOrder;
	@FXML
	private Label lbTotalCost;
	
	public CartScreenController(Cart cart, Store store) {
		super();
		this.cart = cart;
		this.store = store;
	}
	
	@FXML
	private void initialize() {
		colMediaTitle.setCellValueFactory(
				new PropertyValueFactory<Media,String>("title"));
		colMediaCategory.setCellValueFactory(
				new PropertyValueFactory<Media,String>("category"));
		colMediaCost.setCellValueFactory(
				new PropertyValueFactory<Media,Float>("cost"));
		tblMedia.setItems(this.cart.getItemsOrdered());
		
		btnPlay.setVisible(false);
		btnRemove.setVisible(false);
		
		lbTotalCost.setText(cart.totalCost()+" $");
		
		tblMedia.getSelectionModel().selectedItemProperty().addListener(
				new ChangeListener<Media>() {
					@Override
					public void changed(ObservableValue<? extends Media> observable, Media oldValue,
							Media newValue) {
						if (newValue!=null) {
							updateButtonBar(newValue);
						}
					}					
				});
		
		tfFilter.textProperty().addListener(new ChangeListener<String>() {
			@Override
			public void changed(ObservableValue<? extends String> observable, String oldValue, 
					String newValue) {
				showFilteredMedia(newValue);				
			}
		});
		
		cart.getItemsOrdered().addListener(
				new ListChangeListener<Media>() {
					@Override
					public void onChanged(ListChangeListener.Change<? extends Media> change) {
						lbTotalCost.setText(cart.totalCost()+" $");
					}
				});
	}
	
	void updateButtonBar(Media media) {
		btnRemove.setVisible(true);
		if (media instanceof Playable) {
			btnPlay.setVisible(true);
		}
		else {
			btnPlay.setVisible(false);
		}
	}
	
	@FXML
	void btnRemovePressed() {
		Media media = tblMedia.getSelectionModel().getSelectedItem();
		cart.removeMedia(media);
	}
	
	void showFilteredMedia(String title) {
		FilteredList<Media> fMediaList = null;
		if (radioBtnFilterId.isSelected()) {
			fMediaList = cart.searchByIdInCart(Integer.parseInt(title));
		}
		else {
			fMediaList = cart.searchByTitleInCart(title);
		}
		tblMedia.setItems(fMediaList);
	}
	
	@FXML
	void btnPlaceOrderPressed() {
		JDialog dialog = new JDialog();
		dialog.add(new JLabel("Total cost:"+cart.totalCost()));
		
		cart.emptyCart();
		
		dialog.setTitle("Delivery Information gathering & Payment");
		dialog.setSize(500,300);
		dialog.setVisible(true);
	}
	
	@FXML
	public void btnPlayPressed() throws PlayerException {
		JDialog dialog = new JDialog();
		dialog.setLayout(new GridLayout(10,1));
		Media media = tblMedia.getSelectionModel().getSelectedItem();
		((Playable) media).play(dialog);
		
		dialog.setTitle("Media Player");
		dialog.setSize(500,200);
		dialog.setVisible(true);
	}
}
