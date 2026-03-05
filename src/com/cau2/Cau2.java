package com.cau2;

import java.util.*;

public class Cau2 {
    static List<Character> list = new ArrayList<>();
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập vào một chuỗi: ");
        String input = sc.nextLine().toLowerCase();

        Map<Character, Integer> map = new LinkedHashMap<>();

        for (char c : input.toCharArray()) {
            if (c != ' ') {
                list.add(c);
//                map.put(c, map.getOrDefault(c, 0) + 1);
            }
        }

        list.sort(Comparator.comparingDouble(Character::charValue));

        for (char c : list) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " xuất hiện" + ": " + entry.getValue() + " lần");
        }

        int maxCount = 0;
        char maxChar = ' ';

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxChar = entry.getKey();
            }
        }
        System.out.println("Kí tự xuất hiện nhiều nhất: " + maxChar + " (" + maxCount + ")" + " lần");

        System.out.println("Chuỗi sau khi sắp xếp: ");
        System.out.println(list.toString());
    }
}
