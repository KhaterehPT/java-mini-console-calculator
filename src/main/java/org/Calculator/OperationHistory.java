package org.Calculator;

import java.util.ArrayList;

class OperationHistory {
    private ArrayList<String> history;

    public OperationHistory() {
        history = new ArrayList<>();
    }

    public void add(String operation) {
        history.add(operation);
    }

    public void show() {
        if (history.isEmpty()) {
            System.out.println("History is empty.");
        } else {
            System.out.println("Operation History:");
            for (String op : history) {
                System.out.println(op);
            }
        }
    }

    public void clear() {
        history.clear();
        System.out.println("History cleared.");
    }
}
