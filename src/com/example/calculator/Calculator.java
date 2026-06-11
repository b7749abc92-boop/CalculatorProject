package com.example.calculator;

import java.util.ArrayList;

public class Calculator {

    private ArrayList<Integer> qhrhks = new ArrayList<>();

    private int flcoa(int intBox1, char ASMD, int intBox2) {


            int result = 0;
            // 제어문을 활용하여 위 요구사항을 만족할 수 있게 구현합니다.*/
            if (ASMD == '+') {
                result = intBox1 + intBox2;
            } else if (ASMD == '-') {
                result = intBox1 - intBox2;
            } else if (ASMD == '*') {
                result = intBox1 * intBox2;
            } else if (ASMD == '/') {
                result = intBox1 / intBox2;
            }

        qhrhks.add(result);

            return result;

    }

    public int getflcoa(int intBox1, char ASMD, int intBox2) {
        return flcoa(intBox1, ASMD, intBox2);
    }
    public  ArrayList<Integer> getqhrhks() {
        return qhrhks;
    }
    public void setqhrhks(ArrayList<Integer> qhrhks) {
        this.qhrhks = qhrhks;
    }

    public void remove() {
        if (!qhrhks.isEmpty()) {
            qhrhks.remove(0);
        }

    }
}
