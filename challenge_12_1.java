import java.util.*;

public class challenge_12_1 {

    public static void main(String[] args) {
        int[] arr = {49, 1, 3, 200, 2, 4, 70, 5, 2, 1};
        
        System.out.println("Descending: " + Arrays.toString(sortDescending(arr)));
        System.out.println("No duplicates: " + Arrays.toString(removeDuplicates(arr)));
        
        int[] arr2 = {1, 2, 10, 20, 49};
        System.out.println("Common: " + Arrays.toString(findCommon(arr, arr2)));
        
        int[] arr3 = {1, 60, -10, 70, -80, 85};
        System.out.println("Sum closest to zero: " + Arrays.toString(closestToZero(arr3)));
        
        int[] arr4 = {49, 1, 3, 200, 2, 4, 70, 5};
        System.out.println("Longest consecutive: " + Arrays.toString(longestConsecutive(arr4)));
    }

    public static int[] sortDescending(int[] array) {
        int[] result = Arrays.copyOf(array, array.length);
        Arrays.sort(result);
        for (int i = 0; i < result.length / 2; i++) {
            int temp = result[i];
            result[i] = result[result.length - 1 - i];
            result[result.length - 1 - i] = temp;
        }
        return result;
    }

    public static int[] removeDuplicates(int[] array) {
        Set<Integer> set = new LinkedHashSet<>();
        for (int n : array) {
            set.add(n);
        }
        int[] result = new int[set.size()];
        int index = 0;
        for (int n : set) {
            result[index++] = n;
        }
        return result;
    }

    public static int[] findCommon(int[] array1, int[] array2) {
        Set<Integer> set1 = new HashSet<>();
        for (int n : array1) {
            set1.add(n);
        }
        Set<Integer> commonSet = new LinkedHashSet<>();
        for (int n : array2) {
            if (set1.contains(n)) {
                commonSet.add(n);
            }
        }
        int[] result = new int[commonSet.size()];
        int index = 0;
        for (int n : commonSet) {
            result[index++] = n;
        }
        return result;
    }

    public static int[] closestToZero(int[] array) {
        if (array.length < 2) return array;
        int minSum = Integer.MAX_VALUE;
        int first = array[0], second = array[1];
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = i + 1; j < array.length; j++) {
                int sum = array[i] + array[j];
                if (Math.abs(sum) < Math.abs(minSum)) {
                    minSum = sum;
                    first = array[i];
                    second = array[j];
                }
            }
        }
        return new int[]{first, second};
    }

    public static int[] longestConsecutive(int[] array) {
        if (array.length == 0) return new int[0];
        Set<Integer> set = new HashSet<>();
        for (int n : array) set.add(n);
        int maxLength = 0, startNum = 0;
        for (int n : array) {
            if (!set.contains(n - 1)) {
                int curNum = n, curLen = 1;
                while (set.contains(curNum + 1)) {
                    curNum++;
                    curLen++;
                }
                if (curLen > maxLength) {
                    maxLength = curLen;
                    startNum = n;
                }
            }
        }
        int[] res = new int[maxLength];
        for (int i = 0; i < maxLength; i++) res[i] = startNum + i;
        return res;
    }
}