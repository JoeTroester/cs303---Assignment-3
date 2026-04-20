import java.util.ArrayList;

public class RecursiveSearch {

    public static int lastIndexOf(ArrayList<Integer> list, int target, int index) {

        // Base case
        if (index == list.size()) {
            return -1;
        }

        // Recursive call
        int foundIndex = lastIndexOf(list, target, index + 1);

        // If found later, return that
        if (foundIndex != -1) {
            return foundIndex;
        }

        // Otherwise check current index
        if (list.get(index) == target) {
            return index;
        }

        return -1;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(4);
        list.add(6);
        list.add(4);
        list.add(8);

        System.out.println("Last occurrence of 4: " +
                lastIndexOf(list, 4, 0));
    }
}