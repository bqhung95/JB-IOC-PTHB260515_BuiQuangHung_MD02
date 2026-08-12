package Business;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BorrowCardDAO {

    public List<BorrowCard> getAllBorrowCard(){
        List<BorrowCard> borrowCards = new ArrayList<>();
        try(Connection conn = ConnectionDB.getConnection();
            CallableStatement stmt = conn.prepareCall("select * from lim.show_borrow_card()");
            ResultSet rs = stmt.executeQuery();){

            while(rs.next()){
                BorrowCard borrowCard = new BorrowCard();
                borrowCard.setCardId(rs.getInt("card_id"));
                borrowCard.setBookTitle(rs.getString("book_title"));
                borrowCard.setBorrowerName(rs.getString("borrower_name"));
                borrowCard.setBorrowDate(rs.getTimestamp("borrow_date"));
                borrowCard.setReturnDateline(rs.getTimestamp("return_deadline"));
                borrowCard.setQuantity(rs.getInt("quantity"));
                borrowCard.setStatus(rs.getString("status"));
                borrowCards.add(borrowCard);
            }

        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return borrowCards;
    }


    public void addBorrowCard(BorrowCard borrowCard){
        try(Connection conn = ConnectionDB.getConnection();
            CallableStatement stmt = conn.prepareCall("call lim.add_borrow_card(?,?,?,?,?,?)")){

            stmt.setString(1, borrowCard.getBookTitle());
            stmt.setString(2, borrowCard.getBorrowerName());
            stmt.setTimestamp(3,borrowCard.getBorrowDate());
            stmt.setTimestamp(4,borrowCard.getReturnDateline());
            stmt.setInt(5,borrowCard.getQuantity());
            stmt.setString(6,borrowCard.getStatus());
            stmt.execute();
            System.out.println("Thêm thành công!");
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    public void updateBorrowCard(BorrowCard borrowCard){
        try(Connection conn = ConnectionDB.getConnection();
            CallableStatement stmt = conn.prepareCall("call lim.update_borrow_card_by_card_id(?,?,?,?,?,?,?)")){
            stmt.setInt(1, borrowCard.getCardId());
            stmt.setString(2, borrowCard.getBookTitle());
            stmt.setString(3, borrowCard.getBorrowerName());
            stmt.setTimestamp(4,borrowCard.getBorrowDate());
            stmt.setTimestamp(5,borrowCard.getReturnDateline());
            stmt.setInt(6,borrowCard.getQuantity());
            stmt.setString(7,borrowCard.getStatus());
            stmt.execute();

            System.out.println("Cập nhật thành công!");
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    public void deleteBorrowCard(int cardID){
        List<BorrowCard> borrowCards = new ArrayList<>();
        try(Connection conn = ConnectionDB.getConnection();
            CallableStatement stmt = conn.prepareCall("call lim.delete_borrow_card(?)")){

            stmt.setInt(1, cardID);
            stmt.executeUpdate();

        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }


    public List<BorrowCard> searchBorrowCardByBookTitle(String bookTitle){
        List<BorrowCard> borrowCards = new ArrayList<>();
        try(Connection conn = ConnectionDB.getConnection();
            CallableStatement stmt = conn.prepareCall("select * from lim.searh_borrow_card_by_book_title(?)")){

            stmt.setString(1, bookTitle);
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                BorrowCard borrowCard = new BorrowCard();
                borrowCard.setCardId(rs.getInt("card_id"));
                borrowCard.setBookTitle(rs.getString("book_title"));
                borrowCard.setBorrowerName(rs.getString("borrower_name"));
                borrowCard.setBorrowDate(rs.getTimestamp("borrow_date"));
                borrowCard.setReturnDateline(rs.getTimestamp("return_deadline"));
                borrowCard.setQuantity(rs.getInt("quantity"));
                borrowCard.setStatus(rs.getString("status"));
                borrowCards.add(borrowCard);
            }

        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return borrowCards;
    }

    public List<BorrowCard> searchBorrowCardByBorrowerName(String borrowerName){
        List<BorrowCard> borrowCards = new ArrayList<>();
        try(Connection conn = ConnectionDB.getConnection();
            CallableStatement stmt = conn.prepareCall("select * from lim.search_borrow_card_by_borrower_name(?)")){

            stmt.setString(1, borrowerName);
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                BorrowCard borrowCard = new BorrowCard();
                borrowCard.setCardId(rs.getInt("card_id"));
                borrowCard.setBookTitle(rs.getString("book_title"));
                borrowCard.setBorrowerName(rs.getString("borrower_name"));
                borrowCard.setBorrowDate(rs.getTimestamp("borrow_date"));
                borrowCard.setReturnDateline(rs.getTimestamp("return_deadline"));
                borrowCard.setQuantity(rs.getInt("quantity"));
                borrowCard.setStatus(rs.getString("status"));
                borrowCards.add(borrowCard);
            }

        }catch (SQLException e){
            throw new RuntimeException(e);
        }
        return borrowCards;
    }

}
