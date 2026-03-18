package test;
import java.io.Serializable;

@SuppressWarnings("serial")
public class BookBean implements Serializable  {
	private int BookId;
	private String BookName;
	private String AuthorName;
	private double BookPrice;
	private int BookQty;
	public BookBean() {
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
	public String getAuthorName() {
		return AuthorName;
	}
	public void setAuthorName(String authorName) {
		AuthorName = authorName;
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
		return "BookBean [BookId=" + BookId + ", BookName=" + BookName + ", AuthorName=" + AuthorName + ", BookPrice="
				+ BookPrice + ", BookQty=" + BookQty + "]";
	}
	
	
	

}