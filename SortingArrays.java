public class SortingArrays {
    static void BubbleSort(int[] num1) {
        for (int i = 0; i < num1.length - 1; i++) {
            boolean IsSwap = false;

            for (int j = 0; j < num1.length - 1 - i; j++) {
                if (num1[j] > num1[j + 1]) {
                    int tem = num1[j];
                    num1[j] = num1[j + 1];
                    num1[j + 1] = tem;
                    IsSwap = true;
                }
            }

            if (IsSwap == false) {
                return;
            }
        }
    }

    static void SelectionSort(int[] num1) {
        for (int i = 0; i < num1.length - 1; i++) {
            int si = i;   // smallest index
            for (int j = i + 1; j < num1.length; j++) {
                if (num1[j] < num1[si]) {
                    si = j;
                }
            }
            int tem = num1[si];
            num1[si] = num1[i];
            num1[i] = tem;

        }
    }

    static void InsertionSort(int[] num1) {
        for (int i = 1; i < num1.length; i++) {
            int cur = num1[i], pre = i - 1;
            while (pre >= 0 && num1[pre] > cur) {
                num1[pre + 1] = num1[pre];
                pre--;
            }
            num1[pre + 1] = cur;
        }
    }

    static void MergeSort(int arr[], int si, int ei) {
        if (si >= ei) {
            return;
        }
        int mid = si + (ei - si) / 2;
        MergeSort(arr, si, mid);
        MergeSort(arr, mid + 1, ei);
        int merged[] = new int[ei - si + 1];
        int idx1 = si;
        int idx2 = mid + 1;
        int x = 0;
        while (idx1 <= mid && idx2 <= ei) {
            if (arr[idx1] <= arr[idx2]) {
                merged[x++] = arr[idx1++];
            } else {
                merged[x++] = arr[idx2++];
            }
        }
        while (idx1 <= mid) {
            merged[x++] = arr[idx1++];
        }
        while (idx2 <= ei) {
            merged[x++] = arr[idx2++];
        }
        for (int i = 0, j = si; i < merged.length; i++, j++) {
            arr[j] = merged[i];
        }
    }

    static int partition(int arr[], int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                // swap
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        i++;
        int temp = arr[i];
        arr[i] = pivot;
        arr[high] = temp;
        return i; // pivot index
    }
    static void QuickSort(int arr[], int low, int high){
        if(low<high){
            int pidx=partition(arr, low, high);
            QuickSort(arr, low, pidx-1);
            QuickSort(arr, pidx+1, high);
        }
    }

    public static void main(String[] args) {
        int num1[] = { 2, 1, 4, 7, 5, 9, 10 };
        // BubbleSort(num1);
        // SelectionSort(num1);
        // InsertionSort(num1);
        // MergeSort(num1, 0, num1.length-1);
        // QuickSort(num1, 0, num1.length - 1);
        for (int i = 0; i < num1.length; i++) {
            System.out.println(num1[i]);
        }
    }
}