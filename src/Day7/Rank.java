package Day7;

import java.util.*;

class Rank {
    public int[] arrayRankTransform(int[] arr) {
        TreeSet<Integer> set = new TreeSet<>();
        for (int num : arr) {
            set.add(num);
        }

        Map<Integer, Integer> rankMap = new HashMap<>();
        int rank = 1;
        for (int num : set) {
            rankMap.put(num, rank++);
        }

        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            result[i] = rankMap.get(arr[i]);
        }
        return result;
    }

    public static void main(String[] args) {
        Rank sol = new Rank();
        int[] arr = {6, 8, 9, 9, 4, 3, 2, 10};
        int[] res = sol.arrayRankTransform(arr);
        System.out.println(Arrays.toString(res));
    }
}

