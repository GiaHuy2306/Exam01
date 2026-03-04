package com.cau2;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class ReverseSentence {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập vào 1 câu: ");
        String input = sc.nextLine();

        String[] words = input.split(" ");
        Queue<String> queue = new LinkedList<>();
        Stack<String> stack = new Stack<>();

        for (String word : words){
            queue.offer(word);
        }

        while (!queue.isEmpty()){
            stack.push(queue.poll());
        }

        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()){
            result.append(stack.pop()).append(" ");
        }

        System.out.println("Câu sau khi đảo: " + result);
    }
}
