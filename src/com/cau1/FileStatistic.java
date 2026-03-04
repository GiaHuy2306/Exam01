package com.cau1;

import java.util.*;
import java.util.regex.*;

public class FileStatistic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập danh sách file: ");
        String input = sc.nextLine();

        String[] files = input.split(",");
        Map<String, Integer> map = new HashMap<>();

        Pattern pattern = Pattern.compile("^[a-zA-Z0-9]+\\.(pdf|png|docx)$", Pattern.CASE_INSENSITIVE);

        for (String file : files) {
            file = file.trim();
            Matcher matcher = pattern.matcher(file);

            if (matcher.matches()) {
                String extension = file.substring(file.lastIndexOf(".") + 1).toLowerCase();
                map.put(extension, map.getOrDefault(extension, 0) + 1);
            }
        }

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}