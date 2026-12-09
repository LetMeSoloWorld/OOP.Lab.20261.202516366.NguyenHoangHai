package lab01;

import java.util.Scanner;

public class DisplayNumOfMonth{
    public static void main(String[] args){
        Scanner keyboard = new Scanner(System.in);

        while (true) {
            System.out.print("Nhập tháng: ");
            String month = keyboard.nextLine();
            
            System.out.print("Nhập năm: ");
            int year = keyboard.nextInt();
            keyboard.nextLine(); // Dọn dẹp phím Enter thừa sau nextInt()
            
            // Validate năm
            if (year < 0) {
                System.out.println("Năm không hợp lệ. Vui lòng nhập lại!");
                continue; // Bắt đầu lại vòng lặp
            }
            
            int days = 0;
            boolean isValidMonth = true;
            
            switch (month) {
                case "January": case "Jan.": case "Jan": case "1":
                case "March": case "Mar.": case "Mar": case "3":
                case "May": case "5":
                // ... (gộp các tháng có 31 ngày vào đây)
                    days = 31;
                    break;
                    
                case "April": case "Apr.": case "Apr": case "4":
                // ... (gộp các tháng có 30 ngày vào đây)
                    days = 30;
                    break;
                    
                case "February": case "Feb.": case "Feb": case "2":
                    // Xử lý logic năm nhuận (Leap year) tại đây
                    boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
                    days = isLeap ? 29 : 28;
                    break;
                    
                default:
                    isValidMonth = false;
            }
            
            if (isValidMonth) {
                System.out.println("Tháng " + month + " năm " + year + " có " + days + " ngày.");
                break; // Thoát vòng lặp khi dữ liệu đã chuẩn
            } else {
                System.out.println("Tháng không hợp lệ. Vui lòng nhập lại!");
            }
        }
        keyboard.close();
    }
}