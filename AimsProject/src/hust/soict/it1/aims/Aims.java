package hust.soict.it1.aims;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

import hust.soict.it1.aims.cart.Cart;
import hust.soict.it1.aims.media.DigitalVideoDisc;
import hust.soict.it1.aims.media.Media;
import hust.soict.it1.aims.store.Store;
import hust.soict.it1.aims.media.Book;
import hust.soict.it1.aims.media.CompactDisc;

public class Aims {

	public static void main(String[] args) {
		Store npStore = new Store();
		
		DigitalVideoDisc dvd = new DigitalVideoDisc("The Lion King",
				"Animation", "Roger Allers", 87, 19.95f);
		npStore.addMedia(dvd);
		
		CompactDisc cd = new CompactDisc("dreamless wanderer",
				"EDM", "Camellia", 24.95f);
		npStore.addMedia(cd);
		
		Book book = new Book("Tuyen ngon cua Dang Cong San",
				"Manifesto", 18.99f);
		npStore.addMedia(book);
		
		Cart cart = new Cart();
		showMenu(npStore,cart);
	}
	
	public static int typeInt() {
		Scanner keyboard = new Scanner(System.in);
		return keyboard.nextInt();
	}
	
	public static String typeLine() {
		Scanner keyboard = new Scanner(System.in);
		return keyboard.nextLine();
	}
	
	public static float typeFloat() {
		Scanner keyboard = new Scanner(System.in);
		return keyboard.nextFloat();
	}
	
	public static Media typeTitleAndSearch(Store store) {
		String title = typeLine();
		Media result = store.searchWholeTitleInStore(title);
		return result;
	}
	
	public static void checkAndPlayMedia(Media media) {
		if (media instanceof CompactDisc) {
			((CompactDisc) media).play();
		}
		if (media instanceof DigitalVideoDisc) {
			((DigitalVideoDisc) media).play();
		}
		else {
			System.out.println("This item is not a cd or dvd");
		}
	}
	
	public static void printList(List<Media> sorted) {
		System.out.println("Results:");
		for (Media m: sorted) {
			System.out.println(m.toString());
		}
		System.out.println("--------------------------------");
	}

	public static void showMenu(Store store, Cart cart) {
		System.out.println("AIMS: ");
		System.out.println("--------------------------------");
		System.out.println("1. View store");
		System.out.println("2. Update store");
		System.out.println("3. See current cart");
		System.out.println("0. Exit");
		System.out.println("--------------------------------");
		System.out.println("Please choose a number: 0-1-2-3");
		int option = typeInt();
		if (option == 1) {
			storeMenu(store,cart);
		}
		else if (option == 2) {
			System.out.println("Options: ");
			System.out.println("--------------------------------");
			System.out.println("1. Add a media");
			System.out.println("2. Remove a media");
			System.out.println("0. Back");
			System.out.println("--------------------------------");
			System.out.println("Please choose a number: 0-1-2");
			option = typeInt();
			if (option == 1) {
				System.out.println("Input Title:");
				String title = typeLine();
				System.out.println("Input Category:");
				String category = typeLine();
				System.out.println("Input Cost:");
				float cost = typeFloat();
				System.out.println("Input Type: ");
				System.out.println("--------------------------------");
				System.out.println("1. CD");
				System.out.println("2. DVD");
				System.out.println("3. Book");
				System.out.println("0. Back");
				System.out.println("--------------------------------");
				System.out.println("Please choose a number: 0-1-2-3");
				option = typeInt();
				if (option == 1) {
					System.out.println("Input Artist name:");
					String artist = typeLine();
					store.addMedia(new CompactDisc(title,category,artist,cost));
				}
				else if (option == 2) {
					System.out.println("Input Director name:");
					String director = typeLine();
					store.addMedia(new DigitalVideoDisc(title,category,director,cost));
				}
				else if (option == 3) {
					store.addMedia(new Book(title,category,cost));
				}
			}
			else if (option == 2) {
				store.print();
				Media result = typeTitleAndSearch(store);
				store.removeMedia(result);
			}
			showMenu(store,cart);
		}
		else if (option == 3) {
			cartMenu(cart,store);
		}
	}
	
	public static void storeMenu(Store store,Cart cart) {
		store.print();
		System.out.println("Options: ");
		System.out.println("--------------------------------");
		System.out.println("1. See a media’s details");
		System.out.println("2. Add a media to cart");
		System.out.println("3. Play a media");
		System.out.println("4. See current cart");
		System.out.println("0. Back");
		System.out.println("--------------------------------");
		System.out.println("Please choose a number: 0-1-2-3-4");
		int option = typeInt();
		if (option == 1) {
			Media result = typeTitleAndSearch(store);
			if (result==null) {
				System.out.println("Invalid title!");
				storeMenu(store,cart);
			}
			else {
				mediaDetailsMenu(result,cart,store);
			}
		}
		else if (option == 2) {
			Media result = typeTitleAndSearch(store);
			if (result==null) {
				System.out.println("Invalid title!");
			}
			else {
				cart.addMedia(result);
				System.out.println("Number of items ordered: "+cart.getItemsOrderedSize());
			}
			storeMenu(store,cart);
		}
		else if (option == 3) {
			Media result = typeTitleAndSearch(store);
			if (result==null) {
				System.out.println("Invalid title!");
			}
			else {
				checkAndPlayMedia(result);			
			}
			storeMenu(store,cart);
		}
		else if (option == 4) {
			cartMenu(cart,store);
		}
		else {
			showMenu(store,cart);
		}
	}
	
	public static void mediaDetailsMenu(Media media, Cart cart, Store store) {
		System.out.println(media.toString());
		System.out.println("Options: ");
		System.out.println("--------------------------------");
		System.out.println("1. Add to cart");
		System.out.println("2. Play");
		System.out.println("0. Back");
		System.out.println("--------------------------------");
		System.out.println("Please choose a number: 0-1-2");
		int option = typeInt();
		if (option == 1) {
			cart.addMedia(media);
			mediaDetailsMenu(media,cart,store);
		}
		else if (option == 2) {
			checkAndPlayMedia(media);
			mediaDetailsMenu(media,cart,store);
		}
		else {
			storeMenu(store,cart);
		}
	}
	
	public static void cartMenu(Cart cart, Store store) {
		cart.print();
		System.out.println("Options: ");
		System.out.println("--------------------------------");
		System.out.println("1. Filter medias in cart");
		System.out.println("2. Sort medias in cart");
		System.out.println("3. Remove media from cart");
		System.out.println("4. Play a media");
		System.out.println("5. Place order");
		System.out.println("0. Back");
		System.out.println("--------------------------------");
		System.out.println("Please choose a number: 0-1-2-3-4-5");
		int option = typeInt();
		if (option == 1) {
			System.out.println("Options: ");
			System.out.println("--------------------------------");
			System.out.println("1. ID");
			System.out.println("2. Title");
			System.out.println("0. Back");
			System.out.println("--------------------------------");
			System.out.println("Please choose a number: 0-1-2");
			option = typeInt();
			if (option == 1) {
				option = typeInt();
				cart.searchByIdInCart(option);
			}
			else if (option == 2) {
				String title = typeLine();
				cart.searchByTitleInCart(title);
			}
			cartMenu(cart,store);
		}
		else if (option == 2) {
			System.out.println("Options: ");
			System.out.println("--------------------------------");
			System.out.println("1. Title then cost");
			System.out.println("2. Cost then title");
			System.out.println("0. Back");
			System.out.println("--------------------------------");
			System.out.println("Please choose a number: 0-1-2");
			option = typeInt();
			if (option == 1) {
				List<Media> sorted = new ArrayList<Media>(cart.getItemsOrdered());
				Collections.sort(sorted,Media.COMPARE_BY_TITLE_COST);
				printList(sorted);
			}
			else if (option == 2) {
				List<Media> sorted = new ArrayList<Media>(cart.getItemsOrdered());
				Collections.sort(sorted,Media.COMPARE_BY_COST_TITLE);
				printList(sorted);
			}
			cartMenu(cart,store);
		}
		else if (option == 3) {
			Media result = typeTitleAndSearch(store);
			cart.removeMedia(result);
			cartMenu(cart,store);
		}
		else if (option == 4) {
			Media result = typeTitleAndSearch(store);
			if (result==null) {
				System.out.println("Invalid title!");
			}
			else {
				checkAndPlayMedia(result);
			}
			cartMenu(cart,store);
		}
		else if (option == 5) {
			if (cart.getItemsOrderedSize()==0) {
				System.out.println("This cart is empty!");
				cartMenu(cart,store);
			}
			else {
				System.out.println("The order is created!");
				cart.emptyCart();
				cartMenu(cart,store);
			}
		}
		else {
			showMenu(store,cart);
		}
	}
}
