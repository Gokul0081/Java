import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class arraylist {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();


        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        sc.nextLine(); 


        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            list.add(sc.nextLine());
        }

        System.out.println("Initial List: " + list);


        System.out.print("Enter element to insert: ");
        String newElement = sc.nextLine();
        System.out.print("Enter index to insert at: ");
        int index = sc.nextInt();
        list.add(index, newElement);
        System.out.println("After insertion: " + list);


        System.out.print("Enter index to update: ");
        int updateIndex = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter new value: ");
        String newValue = sc.nextLine();
        list.set(updateIndex, newValue);
        System.out.println("After update: " + list);


        System.out.print("Enter element to remove: ");
        String removeElement = sc.nextLine();
        list.remove(removeElement);
        System.out.println("After removal: " + list);


        System.out.print("Enter element to search: ");
        String search = sc.nextLine();
        System.out.println("Found? " + list.contains(search));


        Collections.sort(list);
        System.out.println("Sorted List: " + list);


        System.out.println("Final List:");
        for (String item : list) {
            System.out.println(item);
        }

        sc.close();
    }
}
