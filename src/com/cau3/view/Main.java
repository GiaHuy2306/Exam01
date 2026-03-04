package com.cau3.view;

import com.cau3.model.Person;
import com.cau3.model.StudentBiz;
import com.cau3.model.StudentIT;

import java.util.*;

public class Main {
    static List<Person> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {

        while (true) {
            System.out.println("\n1. Thêm IT");
            System.out.println("2. Thêm Biz");
            System.out.println("3. Hiển thị");
            System.out.println("4. Xóa theo ID");
            System.out.println("5. Tìm theo tên");
            System.out.println("6. Sắp xếp tăng dần theo điểm");
            System.out.println("7. Thoát");

            System.out.print("Nhập chức năng (1-7): ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    Person it = new StudentIT();
                    it.inputData(sc);
                    list.add(it);
                    break;
                case 2:
                    Person biz = new StudentBiz();
                    biz.inputData(sc);
                    list.add(biz);
                    break;
                case 3:
                    if (list.size() == 0) {
                        System.out.println("Danh sách rỗng");
                    }
                    for (Person i : list) {
                        i.displayInfo();
                    }
                    break;
                case 4:
                    System.out.print("Nhập ID muốn xóa: ");
                    String id = sc.nextLine();
                    Iterator<Person> persons = list.iterator();
                    boolean found = false;

                    while (persons.hasNext()) {
                        Person p = persons.next();
                        if (p.getId().equalsIgnoreCase(id)) {
                            persons.remove();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Không tìm thấy ID");
                    }else {
                        System.out.println("Xóa thành công");
                    }
                    break;
                case 5:
                    System.out.print("Nhập tên muốn tìm: ");
                    String find = sc.nextLine().toLowerCase();
                    for(Person p : list){
                        if (p.getName().contains(find)){
                            p.displayInfo();
                        }else {
                            System.out.println("Không tìm thấy");
                            break;
                        }
                    }
                    break;
                case 6:
                    list.sort(new Comparator<Person>() {
                        @Override
                            public int compare(Person p1, Person p2) {
                            return Double.compare(p1.calculatePoint(),  p2.calculatePoint());
                    }
                });
                    break;
                case 7:
                    System.out.println("Bạn đã thoát chương trình");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ");
                    break;
            }
        }
    }
}
