package Day4;
public class MajorityElement {
    public static void main(String[] args) {
        int []arr = {2,2,1,1,1,2,2};
        int count = 0;
        int candidate = 0;

        for (int num : arr) {
            if (count == 0) {
                candidate = num;
            }
            if (num == candidate) {
                count++;
            } else {
                count--;
            }
        }

        int freq = 0;
        for (int num : arr) {
            if (num == candidate) freq++;
        }

        if (freq > arr.length / 2) {
            System.out.println("Majority element: " + candidate);
        } else {
            System.out.println("No majority element exists");
        }
    }
}

