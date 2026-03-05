package com.cau1;

import java.util.*;

public class Cau1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng phần tử: ");
        int n = Integer.parseInt(sc.nextLine());
        if (n == 0 || n < 0) {
            System.out.println("Số lượng phần tử không hợp lệ");
            return;
        }
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Nhập giá trị thứ " + (i + 1) + ": ");
            list.add(Integer.parseInt(sc.nextLine()));
        }

        int max = list.get(0);

        for (int i = 0; i < n; i++) {
            if (list.get(i) > max) {
                max = list.get(i);
            }
        }
        System.out.println("Số lớn nhất là: " + max);

        System.out.println("Danh sách theo thứ tự tăng dần là: ");
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (list.get(i) > list.get(j)) {
                    int temp = list.get(i);
                    list.set(i, list.get(j));
                    list.set(j, temp);
                }
            }
        }
        System.out.println(list);

        double sum = 0;
        double avg = 0;
        for (Integer i : list) {
            sum += i;
            avg = sum / n;
        }
        System.out.println("Giá trị trung bình: " + avg);

        int even = 0;
        int odd = 0;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) % 2 == 0) {
                even++;
            }else {
                odd++;
            }
        }

        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);
    }
}