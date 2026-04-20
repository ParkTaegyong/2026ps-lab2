package J071.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class TodoCRUD implements iCRUD {
    Scanner s;
    private ArrayList<TodoItem> list;

    public TodoCRUD(Scanner s) {
        list = new ArrayList<TodoItem>();
        this.s = s;
    }


    @Override
    public Object createItem() {
        return null;
    }


    @Override
    public int addItem(Scanner s) {
        String title, desc, day;
        System.out.print("Add a Todo item\n" + "Enter the title: ");
        title = s.nextLine();
        if (isDuplicated(title)) {
            System.out.println("Title can't be duplicated.");
            return 1; // 비정상 출력이면 1 리턴
        }
        System.out.print("Enter the detail: ");
        desc = s.nextLine().trim();


        TodoItem t = new TodoItem(title, desc);

        this.list.add(t);
        System.out.println("item added.");
        return 0;
    }

    @Override
    public int updateItem(Scanner s) {
        String title;
        System.out.println("Edit a Todo Item");
        System.out.print("Enter the title of the item to edit: ");
        title = s.nextLine();
        if (!isDuplicated(title)) {
            System.out.println("Not found.");
            return 1; // 비정상 출력이면 1 리턴
        }
        TodoItem foundItem = null;
        // 리스트 안에 있는 요소들을 아이템으로 불러오면서 반복문을 돌린다
        // 리스트에서 제목을 찾으면 반복문을 중단하면서 foundItem 객체에 item 주소를 참조
        for (TodoItem item : list) {
            if (item.getTitle().equals(title)) {
                foundItem = item;
                break; // 찾았으면 즉시 중단
            }
        }

        // 해당 목록 출력
        System.out.println("[" + foundItem.getTitle() + "]" + foundItem.toString());

        // 해당 목록 수정
        System.out.println("Enter the detail: ");
        String detail = s.nextLine();
        foundItem.setDesc(detail);
        System.out.println("item updated.");
        return 0;
    }

    @Override
    public int deleteItem() {
        int index = 0;
        System.out.println("Delete a Todo Item");
        System.out.print("Enter the title of the item to remove : ");
        String title = s.nextLine();
        if (!isDuplicated(title)) {
            System.out.println("Not found.");
            return 1; // 비정상 출력이면 1 리턴
        }
        TodoItem foundItem = null;
        // 리스트 안에 있는 요소들을 아이템으로 불러오면서 반복문을 돌린다
        // 리스트에서 제목을 찾으면 반복문을 중단하면서 foundItem 객체에 item 주소를 참조
        for (int i=0; i< list.size(); i++) {
            if (list.get(i).getTitle().equals(title)) {
                 index = i;
                break; // 찾았으면 즉시 중단
            }
        }
        list.remove(index);


        return 0;
    }




    boolean isDuplicated(String title) {
        for (TodoItem item : this.list) {
            if (title.equals(item.getTitle()))
                return true; // 중복되면 true를 리턴
        }
        return false;   // 정상입력되면 false를 리턴
    }

    public void sortByName() {
        Collections.sort(list, new TodoitemNameComparator());
    }

    public void sortByDate() {
        Collections.sort(list, new TodoitemDateComparator());
    }

    public void reverseList() {
        Collections.reverse(list);
    }
    public void printAll() {
        System.out.println("Total " + list.size() + " items");
        for (TodoItem item : list) {
            System.out.println(item.toString());
        }
    }
}

class TodoitemNameComparator implements Comparator<TodoItem> {
    @Override
    public int compare(TodoItem o1, TodoItem o2) {
        return o1.getTitle().compareTo(o2.getTitle());
    }
}

// 등록 날짜를 기준으로 정렬하는 클래스
class TodoitemDateComparator implements Comparator<TodoItem> {
    @Override
    public int compare(TodoItem o1, TodoItem o2) {
        return o1.getDay().compareTo(o2.getDay());
    }
}


