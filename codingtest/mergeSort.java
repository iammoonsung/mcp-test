public class mergeSort {
    
    public static void mergesort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }

        int[] temp = new int[arr.length];

        divide(arr, 0, arr.length - 1, temp);
    }

    public static void divide(int[] arr, int left, int right, int[] temp) {
        if (left < right) {
            int mid = (left + right) / 2;

            divide(arr, left, mid, temp);

            divide(arr, mid +1, right, temp);
            
            merge(arr, left, mid, right, temp);
            
        }
    }

    public static void merge(int[] arr, int left, int mid, int right, int[] temp) {
        int leftStart = left;
        int leftEnd = mid;
        int rightStart = mid + 1;
        int rightEnd = right;

        int leftPointer = leftStart;
        int rightPointer = rightStart;

        int tempIdx = left;

        for (int i = left; i <= right; i++) {
            if (leftPointer > leftEnd) {
                temp[tempIdx++] = arr[rightPointer++];
            }
            else if (rightPointer > rightEnd) {
                temp[tempIdx++] = arr[leftPointer++];
            }
            else if (arr[leftPointer] <= arr[rightPointer]) {
                temp[tempIdx++] = arr[leftPointer++];
            }
            else {
                temp[tempIdx++] = arr[rightPointer++];
            }
        }

        for (int i = left; i <= right; i++) {
            arr[i] = temp[i];
        }
    }


    // 테스트를 위한 메인 메소드
    public static void main(String[] args) {
        int[] arr = {38, 27, 43, 3, 9, 82, 10};
        
        System.out.println("정렬 전 배열:");
        printArray(arr);
        
        mergesort(arr);
        
        System.out.println("정렬 후 배열:");
        printArray(arr);
    }
    
    // 배열 출력 유틸리티 메소드
    private static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
