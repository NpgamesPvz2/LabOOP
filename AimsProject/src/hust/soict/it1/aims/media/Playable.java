package hust.soict.it1.aims.media;

import javax.swing.JDialog;

import hust.soict.it1.aims.exception.PlayerException;

public interface Playable {
	public void play(JDialog dialog) throws PlayerException;
}
