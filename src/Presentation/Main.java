package Presentation;

import Business.BorrowCard;
import Business.BorrowCardDAO;


import java.sql.Timestamp;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final BorrowCardDAO borrowCardDAO = new BorrowCardDAO();

    public static void main(String[] args) {
        do{
            showMenu();

                int option = Integer.parseInt(sc.nextLine());
                switch (option){
                    case 1 -> showBorrowCard();
                    case 2 -> addBorrowCard();
                    case 3 -> updateBorrowCard();
                    case 4 -> deleteBorrowCard();
                    case 5 -> searchBorrowByBorrowerName();
                    case 6 -> searchBorrowByBookTitle();
                    case 7 ->{
                        System.out.println("Cảm ơn bạn!");
                        System.exit(0);
                    }
                    default -> System.out.println("Nhập chức năng từ 1-7");
                }


        }while (true);
    }

    private static void showMenu(){
        System.out.println("=================== LIBRARY MANAGEMENT =======================");
        System.out.println("1. Danh sách tất cả phiếu mượn");
        System.out.println("2. Thêm mới phiếu mượn");
        System.out.println("3. Cập nhật thông tin phiếu mượn");
        System.out.println("4. Xóa phiếu mượn");
        System.out.println("5. Tìm kiếm phiếu mượn theo tên độc giả");
        System.out.println("6. Tìm kiếm phiếu mượn theo tên sách");
        System.out.println("7. Thoát");
        System.out.print("Lựa chọn của bạn: ");
    }

    private static void showBorrowCard(){
        List<BorrowCard> card = borrowCardDAO.getAllBorrowCard();
        if (card.isEmpty()){
            System.out.println("Danh sách rỗng!");
            return;
        }
        System.out.println("=================================== DANH SÁCH PHIẾU MƯỢN ========================================================");
        System.out.printf("%-10s %-30s %-30s %-30s %-30s %-30s %10s","Mã phiếu","Tên sách","Tên độc giả","Ngày mượn","Hạn trả","Số lượng mượn",
                "Trạng thái");
        card.forEach(System.out::println);
        System.out.println("===================================================================================================================");
    }

    private static void addBorrowCard(){

        try {
            List<BorrowCard> card = borrowCardDAO.getAllBorrowCard();
            System.out.println("MỜI THÊM PHIẾU MƯỢN");
            String bookTitle;
            do {
                System.out.print("Nhập tên sách: ");
                bookTitle = sc.nextLine();
                if (bookTitle.isEmpty()) {
                    System.out.println("Tên sách không để trống!");
                }
            } while (bookTitle.isEmpty());

            String borrowerName;
            do {
                System.out.print("Tên độc giả: ");
                borrowerName = sc.nextLine();
                if (borrowerName.isEmpty()) {
                    System.out.println("Tên độc giả không để trống!");
                }
            } while (borrowerName.isEmpty());


            String input;
            Timestamp borrowDate = null;
            do {
                System.out.print("Nhập ngày mượn sách (yyyy-mm-dd hh:mm:ss): ");
                input = sc.nextLine();
                if (input.isEmpty()) {
                    System.out.println("Ngày mượn không được để trống!");
                } else {
                    borrowDate = Timestamp.valueOf(input);
                }
            } while (input.isEmpty());

            System.out.println("Hạn trả sách(yyyy-mm-dd hh:mm:ss): ");
            Timestamp returnDate = Timestamp.valueOf(sc.nextLine());

            int quantity;
            do {
                System.out.println("Số lượng mượn: ");
                quantity = Integer.parseInt(sc.nextLine());
                if (quantity <= 0) {
                    System.out.println("Số lượng mượn lớn hơn hoặc bằng 0");

                }
                break;
            } while (true);

            System.out.print("Nhập trạng thái mượn: ");
            String status =  sc.nextLine();

            BorrowCard b = new BorrowCard(0,bookTitle,borrowerName,borrowDate,returnDate,quantity,status);
            borrowCardDAO.addBorrowCard(b);

        }catch (NumberFormatException e){
            System.out.println("Lỗi: Nhập định dạng số");
        }catch (IllegalArgumentException e){
            System.out.println("Lỗi: định dạng ngày không đúng!");
        }catch (Exception e){
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    private static void updateBorrowCard(){
        List<BorrowCard> card = borrowCardDAO.getAllBorrowCard();
        System.out.println("Danh sách trước khi sửa");
        showBorrowCard();
        if(card.isEmpty()){
            System.out.println("Danh sách rỗng, không có gì sửa");
            return;
        }

        BorrowCard borrowCardUpdate = null;
        System.out.print("Nhập ID cần sửa: ");
        int borrowCardID = Integer.parseInt(sc.nextLine());
        for(BorrowCard b : card){
            if(b.getCardId() == borrowCardID){
                System.out.println("Mời sửa thông tin ID: " +  borrowCardID);
                borrowCardUpdate = b;
                break;
            }
        }
        if(borrowCardUpdate == null){
            System.out.println("Không tìm thấy ID " + borrowCardID + " cần sửa");
        }

    try {
        String bookTitleOld = borrowCardUpdate.getBookTitle();
        System.out.print("Nhập tên sách (Ấn enter để giữ nguyên): ");
        String bookTitle = sc.nextLine();
        if (bookTitle.isEmpty()) {
            bookTitle = bookTitleOld;
        }
        borrowCardUpdate.setBookTitle(bookTitle);

        String borrowerNameOld = borrowCardUpdate.getBorrowerName();
        System.out.print("Tên độc giả ( Ấn enter để giữ nguyên): ");
        String borrowerName = sc.nextLine();
        if (borrowerName.isEmpty()) {
            borrowerName = borrowerNameOld;
        }
        borrowCardUpdate.setBorrowerName(borrowerName);


        Timestamp borrowDate = borrowCardUpdate.getBorrowDate();
        System.out.print("Ngày mượn sách(yyyy-mm-dd hh:mm:ss): ");
        String borrowDateInput = sc.nextLine();
        if (borrowDateInput.isEmpty()) {
            borrowDateInput = borrowDate.toString();
        }
        Timestamp borrowDateNew = Timestamp.valueOf(borrowDateInput);
        borrowCardUpdate.setBorrowDate(borrowDateNew);


        Timestamp returnDeadLine = borrowCardUpdate.getReturnDateline();
        System.out.print("Hạn trả sách(yyyy-mm-dd hh:mm:ss): ");
        String returnDeadLineInput = sc.nextLine();
        if (returnDeadLineInput.isEmpty()) {
            returnDeadLineInput = returnDeadLine.toString();
        }
        Timestamp returnDeadLineNew = Timestamp.valueOf(borrowDateInput);
        borrowCardUpdate.setReturnDateline(returnDeadLineNew);

        int quantityOld = borrowCardUpdate.getQuantity();
        System.out.println("Số lượng mượn ( Ấn enter để giữ nguyên): ");
        String quantityInput = sc.nextLine();
        int quantityNew = quantityOld;
        if (quantityInput.isEmpty()) {
            try {
                quantityNew = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên!");
            }
        }
        borrowCardUpdate.setQuantity(quantityNew);

        String statusOld = borrowCardUpdate.getStatus();
        System.out.print("Nhập trạng thái: ");
        String status = sc.nextLine();
        if (status.isEmpty()) {
            status = statusOld;
        }
        borrowCardUpdate.setStatus(status);

        BorrowCard updateBorrowCard = new BorrowCard(borrowCardID,bookTitle,borrowerName,borrowDateNew,returnDeadLineNew,quantityNew,status);
        borrowCardDAO.updateBorrowCard(updateBorrowCard);
        System.out.println("Cập nhật thành công!");

    }catch (IllegalArgumentException e){
        System.out.println(" Định dạng dữ liệu không hợp lệ!");
    }
    }

    private static void deleteBorrowCard(){
        List<BorrowCard> card = borrowCardDAO.getAllBorrowCard();
        boolean found = false;
        System.out.print("Nhập ID cần xóa: ");
        int bookID = Integer.parseInt(sc.nextLine());
        for(BorrowCard b : card){
            if(b.getCardId() == bookID){
                borrowCardDAO.deleteBorrowCard(bookID);
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("Không tìm thấy ID " + bookID + " cần xóa");
        }
        System.out.println("Xóa thành công!");
    }

    private static void searchBorrowByBorrowerName(){
        String borrowerName;
        do{
            System.out.print("Nhập tên độc giả: ");
            borrowerName = sc.nextLine();
            if(borrowerName.isEmpty()) {
                System.out.println("Tên độc giả không để trống!");
            }
        }while (borrowerName.isEmpty());

        List<BorrowCard> result = borrowCardDAO.searchBorrowCardByBorrowerName(borrowerName);

        if(result.isEmpty()){
            System.out.println("Không tìm thấy độc giả có tên: " + borrowerName);
        }else {
            result.forEach(System.out::println);
        }
    }

    private static void searchBorrowByBookTitle(){
        String bookTitle;
        do{
            System.out.print("Nhập tên sách: ");
            bookTitle = sc.nextLine();
            if(bookTitle.isEmpty()) {
                System.out.println("Tên sách không để trống!");
            }
        }while (bookTitle.isEmpty());

        List<BorrowCard> results = borrowCardDAO.searchBorrowCardByBookTitle(bookTitle);
        if(results.isEmpty()){
            System.out.println("Không tìm thấy sách nào có tên: " + bookTitle);
        }else {
            results.forEach(System.out::println);
        }

    }
}