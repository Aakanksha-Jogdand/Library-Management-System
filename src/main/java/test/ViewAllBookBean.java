package test;

import java.io.Serializable;

@SuppressWarnings("serial")
public class ViewAllBookBean implements Serializable  {
	private int BookId;
	private String BookName;
	private String BookAuthorName;
	private double BookPrice;
	private int BookQty;
	public ViewAllBookBean() {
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
	public double getBookPrice() {
		return BookPrice;
	}
	public void setBookPrice(double bookPrice) {
		BookPrice = bookPrice;
	}
	public int getBookQty() {
		return BookQty;
	}
	public void setBookQty(int bookQty) {
		BookQty = bookQty;
	}
	@Override
	public String toString() {
		return "ViewAllBookBean [BookId=" + BookId + ", BookName=" + BookName + ", BookAuthorName=" + BookAuthorName
				+ ", BookPrice=" + BookPrice + ", BookQty=" + BookQty + "]";
	}	
	
}
