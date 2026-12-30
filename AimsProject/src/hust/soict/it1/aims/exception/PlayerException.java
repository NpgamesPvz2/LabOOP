package hust.soict.it1.aims.exception;

import javax.swing.JOptionPane;

public class PlayerException extends Exception {

	public PlayerException() {

	}

	public PlayerException(String message) {
		super(message);

	}

	public PlayerException(Throwable cause) {
		super(cause);

	}

	public PlayerException(String message, Throwable cause) {
		super(message, cause);
		
	}

	public PlayerException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);

	}
	
	public static void getErrorMessage() {
		JOptionPane.showMessageDialog(null,"ERROR: Cost is not valid","Illegal Item Cost",
			    JOptionPane.ERROR_MESSAGE);
	}
}
