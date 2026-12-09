package lab01;
import javax.swing.JOptionPane;

public class CalculateTwoNumbers {
    public static void main(String[] args) {
        String strNum1, strNum2;
        strNum1 = JOptionPane.showInputDialog(null,"Nhap vao day", "Nhap so mot",JOptionPane.INFORMATION_MESSAGE);

        strNum2 = JOptionPane.showInputDialog(null,"Nhap vao day", "Nhap so hai", JOptionPane.INFORMATION_MESSAGE);
        double num1 = Double.parseDouble(strNum1);
        double num2 = Double.parseDouble(strNum2);
        double sum = num1 + num2;
        double difference = num1 - num2;
        double product = num1 * num2;

        String strResult = "Result:\n" + "Sum: " + sum + "\n" + "Difference: " + difference + "\n" + "Product: " + product + "\n";
        // System.out.println(strResult);
        if (num2 != 0) {
            double quotient = num1 / num2;
            strResult += "Quotient: " + quotient;
        } 
        else strResult += "Khong the Chia";

        JOptionPane.showMessageDialog(null, strResult, "Result:", JOptionPane.INFORMATION_MESSAGE);
    }
}