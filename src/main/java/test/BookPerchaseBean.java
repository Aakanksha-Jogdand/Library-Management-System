package test;

import java.io.Serializable;

@SuppressWarnings("serial")
public class BookPerchaseBean implements Serializable
{
private int bookId,qty;
private double booKPrice,totalBill;
private String bookName,authorName;

public BookPerchaseBean(int bookId, String bookName, String authorName, double booKPrice,  int qty,double totalBill) {
	super();
	this.bookId = bookId;
	this.qty = qty;
	this.booKPrice = booKPrice;
	this.totalBill = totalBill;
	this.bookName = bookName;
	this.authorName = authorName;
}
public int getBookId() {
	return bookId;
}
public void setBookId(int bookId) {
	this.bookId = bookId;
}
public int getQty() {
	return qty;
}
public void setQty(int qty) {
	this.qty = qty;
}
public double getBooKPrice() {
	return booKPrice;
}
public void setBooKPrice(double booKPrice) {
	this.booKPrice = booKPrice;
}
public double getTotalBill() {
	return totalBill;
}
public void setTotalBill(double totalBill) {
	this.totalBill = totalBill;
}
public String getBookName() {
	return bookName;
}
public void setBookName(String bookName) {
	this.bookName = bookName;
}
public String getAuthorName() {
	return authorName;
}
public void setAuthorName(String authorName) {
	this.authorName = authorName;
}
@Override
public String toString() {
	return "BookPerchaseBean [bookId=" + bookId + ", qty=" + qty + ", booKPrice=" + booKPrice + ", totalBill="
			+ totalBill + ", bookName=" + bookName + ", authorName=" + authorName + "]";
}
	
}
