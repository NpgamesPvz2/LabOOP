package hust.soict.it1.aims.exception;

import javax.swing.JOptionPane;

public class SetLengthException extends Exception {

	public SetLengthException() {
		
	}

	public SetLengthException(String message) {
		super(message);
		
	}

	public SetLengthException(Throwable cause) {
		super(cause);
		
	}

	public SetLengthException(String message, Throwable cause) {
		super(message, cause);
		
	}

	public SetLengthException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
		
	}
	
	public static void getErrorMessage() {
		JOptionPane.showMessageDialog(null,"ERROR: Length is not valid","Illegal Item Length",
			    JOptionPane.ERROR_MESSAGE);
	}
}
