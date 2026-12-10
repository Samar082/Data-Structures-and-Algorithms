public class floor_ceil {
    public static int floor_ceiling(int arr[], int k){
        int low = 0;
        int high = arr.length - 1;
        int floor = -1;
        while (low<=high) {
            int mid = (low+high)/2;
            if(arr[mid] <= k){
              floor = arr[mid];
              low = mid + 1;
            }
            else high = mid - 1;
        }
        return floor;
    }
    public static void main(String[] args) {
        int[] arr = {1,3,5,7,9,11};
        int target = 6;
        int ans = floor_ceiling(arr,target);
        System.out.println(ans);
    }
}
