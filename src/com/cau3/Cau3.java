package com.cau3;

import java.util.Scanner;
import java.util.Stack;

public class Cau3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập vào một chuỗi dấu ngoặc: ");
        String input = sc.nextLine();

        if (input == "") {
            System.out.println("Chuỗi rỗng");
        }

        String[] inputs = input.split("");

        Stack<String> stack = new Stack<String>();

        for (int i = 0; i < inputs.length; i++) {
            stack.push(inputs[i]);
        }

        for (int i = 0; i < stack.size(); i++) {

        }

        // ({[]})
        // ([)]

    }
}
