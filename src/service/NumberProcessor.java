package service;

import java.util.ArrayList;
import java.util.List;

public class NumberProcessor {

    private List<Integer> validNumbers = new ArrayList<>();
    private int invalidCount = 0;

    public void process(List<String> inputs) {
        for (String s : inputs) {
            try {
                int number = Integer.parseInt(s);
                validNumbers.add(number);
            } catch (NumberFormatException e) {
                invalidCount++;
            }
        }
    }

    public List<Integer> getValidNumbers() {
        return validNumbers;
    }

    public int getInvalidCount() {
        return invalidCount;
    }
}