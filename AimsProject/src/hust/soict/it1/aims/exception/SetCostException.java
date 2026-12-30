package hust.soict.it1.aims.exception;

import javax.swing.JOptionPane;

public class SetCostException extends Exception {

	public SetCostException() {
		
	}

	public SetCostException(String message) {
		super(message);
		
	}

	public SetCostException(Throwable cause) {
		super(cause);
		
	}

	public SetCostException(String message, Throwable cause) {
		super(message, cause);
		
	}

	public SetCostException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
		
	}
	
	public static void getErrorMessage() {
		JOptionPane.showMessageDialog(null,"ERROR: Cost is not valid","Illegal Item Cost",
				JOptionPane.ERROR_MESSAGE);
	}
}
