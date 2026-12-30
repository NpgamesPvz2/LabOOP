package hust.soict.it1.aims.exception;

import javax.swing.JOptionPane;

public class ComparisonException extends Exception {

	public ComparisonException() {
		
	}

	public ComparisonException(String message) {
		super(message);
	}

	public ComparisonException(Throwable cause) {
		super(cause);

	}

	public ComparisonException(String message, Throwable cause) {
		super(message, cause);

	}

	public ComparisonException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);

	}
	
	public static void getErrorMessage() {
		JOptionPane.showMessageDialog(null,"ERROR: Object in comparison is not an instance of the class type",
				"Illegal Comparison", JOptionPane.ERROR_MESSAGE);
	}
}
