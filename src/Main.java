//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import service.NumberProcessor;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<String> inputs = new ArrayList<>();

        System.out.println("Nhập chuỗi (gõ 'exit' để kết thúc):");

        while (true) {
            String input = sc.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            inputs.add(input);
        }

        NumberProcessor processor = new NumberProcessor();
        processor.process(inputs);

        // Output
        System.out.println("\n===== KẾT QUẢ =====");
        System.out.println("Số chuỗi hợp lệ: " + processor.getValidNumbers().size());
        System.out.println("Số chuỗi không hợp lệ: " + processor.getInvalidCount());
        System.out.println("Danh sách số nguyên hợp lệ: " + processor.getValidNumbers());
    }
}