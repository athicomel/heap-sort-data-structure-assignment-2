// heap sort
// ascending order
// 1. heapify from bottom --> result in heap
// 2. repeatedly delete maximum (swap 1st and last node) --> array size-1 bcs last element tu considered sorted
// 3. heapify balik bcs now the root is the smallest number
// repeat 2 and 3 sampai sorted

public class HS{

    // method dlm assignment
    public static void sort(int[] a, int n){
        maxheap(a, n);
        for(int i=n; i>1; i--){
            swap(a, 1, i);
            heapify(a, i-1, 1);
        }
    }

    private static void maxheap(int[] a, int n){
        for(int i=n/2; i>=1; i--){
            heapify(a, n, i);
        }
    }

    private static void heapify(int[] a, int n, int i){
        int left = 2*i;
        int right = 2*i + 1;
        int max = -1;

        if((left<=n) && (a[left] > a[i])){
            max = left;
        } else { max = i; }

        if((right<=n) && (a[right] > a[max])){
            max = right;
        }

        if( max!=i){
            swap(a, i, max);
            heapify(a, n, max);
        }

    }

    private static void swap(int[] a, int x, int y){
        int temp = a[x];
        a[x] = a[y];
        a[y] = temp;
    }


}