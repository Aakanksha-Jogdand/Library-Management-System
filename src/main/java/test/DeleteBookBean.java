package test;

import java.io.Serializable;

@SuppressWarnings("serial")
public class DeleteBookBean implements Serializable  {
	private int BookId;
	public DeleteBookBean() {
		super();
	}
	public int getBookId() {
		return BookId;
	}
	public void setBookId(int bookId) {
		BookId = bookId;
	}
}
