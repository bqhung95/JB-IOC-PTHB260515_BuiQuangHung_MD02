package Business;

import java.sql.Timestamp;

public class BorrowCard {
    private int cardId;
    private String bookTitle;
    private String borrowerName;
    private Timestamp borrowDate;
    private Timestamp returnDateline;
    private int quantity;
    private String status;

    public BorrowCard() {
    }

    public BorrowCard(int cardId, String bookTitle, String borrowerName, Timestamp borrowDate, Timestamp returnDateline, int quantity, String status) {
        this.cardId = cardId;
        this.bookTitle = bookTitle;
        this.borrowerName = borrowerName;
        this.borrowDate = borrowDate;
        this.returnDateline = returnDateline;
        this.quantity = quantity;
        this.status = status;
    }

    public int getCardId() {
        return cardId;
    }

    public void setCardId(int cardId) {
        this.cardId = cardId;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public String getBorrowerName() {
        return borrowerName;
    }

    public void setBorrowerName(String borrowerName) {
        this.borrowerName = borrowerName;
    }

    public Timestamp getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(Timestamp borrowDate) {
        this.borrowDate = borrowDate;
    }

    public Timestamp getReturnDateline() {
        return returnDateline;
    }

    public void setReturnDateline(Timestamp returnDateline) {
        this.returnDateline = returnDateline;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("%-10s %-30s %-30s %-30s %-30s %-30s %10s",cardId,bookTitle,borrowerName,borrowDate,returnDateline,quantity,status);
    }
}
