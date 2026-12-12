package CoreJava;

public class LinearSearch {
    public static int linearsearch(int[] nums, int key){
        for (int i=0; i < nums.length; i++){
            if(nums[i] == key){
                return i;
            }
        }
        return key;
    }

    public static void main(String[] args) {
        int nums[] = {2, 4, 6, 8, 10, 12, 14, 16};
        int key = 10;

        int index = linearsearch(nums, key);
        if(index == -1){
            System.out.println("NOT found");
        }else {
            System.out.println("key is at index " + index);
        }
    }
}
