package test;

import java.io.Serializable;

@SuppressWarnings("serial")
public class UpdateBookBean implements Serializable  {
	private int BookId;
	private String BookName;
	private String BookAuthorName;
	private int BookPrice;
	private int BookQty;
	public UpdateBookBean() {
		super();
	}
	public int getBookId() {
		return BookId;
	}
	public void setBookId(int bookId) {
		BookId = bookId;
	}
	public String getBookName() {
		return BookName;
	}
	public void setBookName(String bookName) {
		BookName = bookName;
	}
	public String getBookAuthorName() {
		return BookAuthorName;
	}
	public void setBookAuthorName(String BookauthorName) {
		BookAuthorName = BookauthorName;
	}
	public int getBookPrice() {
		return BookPrice;
	}
	public void setBookPrice(int bookPrice) {
		BookPrice = bookPrice;
	}
	public int getBookQty() {
		return BookQty;
	}
	public void setBookQty(int bookQty) {
		BookQty = bookQty;
	}	
}
