package com.example.calculator;

import java.util.ArrayList;
import java.util.Scanner;

public class Mian {
    public  static void main(String[] args) {
        Calculator calculator = new Calculator();
        Scanner sc = new Scanner(System.in);

        String p;
        do {
            System.out.print("첫 번째 숫자를 입력하세요: ");
            // Scanner를 사용하여 양의 정수를 입력받고 적합한 타입의 변수에 저장합니다.
            int intBox1 = sc.nextInt();

            System.out.print("사칙연산 기호를 입력하세요: ");
            // 사칙연산 기호를 적합한 타입으로 선언한 변수에 저장합니다.
            char ASMD = sc.next().charAt(0);

            System.out.print("두 번째 숫자를 입력하세요: ");
            // Scanner를 사용하여 양의 정수를 입력받고 적합한 타입의 변수에 저장
            int intBox2 = sc.nextInt();


            if (ASMD != '+' &&  ASMD != '-' && ASMD != '*' &&  ASMD != '/') {
                System.out.println("잘못된 연산입니다");
            } else if(ASMD == '/' && intBox2 == 0) {
                System.out.println("0으로는 나눌 수 없습니다.");
            } else {
                int tuna = calculator.getflcoa(intBox1, ASMD, intBox2);
                System.out.println("결과: " + tuna);

                // if문 사용을 선택했는데 좁아지는 시야로 "0이 나오면 멈춰"에 집중하다가
                // 0이 안나오면 계산한다라는 것을 깨달음

            }
            ArrayList<Integer> qhrhks = calculator.getqhrhks();
            System.out.println("계산 기록: " + qhrhks);

            calculator.setqhrhks(qhrhks);
            qhrhks.add(100);
            qhrhks.add(300);

            calculator.remove();

            /* 반복문 사용 해서 연산을 반복 */

            System.out.println("더 계산하시겠습니까? (exit 입력 시 종료)");
            p = sc.next();

            /* exit을 입력 받으면 반복 종료 */

        } while (!("exit".equals(p)));
        System.out.println("계산이 종료되었습니다");
    }
}
