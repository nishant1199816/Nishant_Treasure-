//--------> Bubble sort <----------
/*public class sorting {
    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 6, 2};
        // Step 1: Outer loop - Kitne passes karne hain (n-1 passes)  (Kyunki last element automatically sorted hota hai, isliye n-1 passes sufficient hote hain.)
        for (int i = 0; i < arr.length - 1; i++) {
            // Step 2: Inner loop - adjacent elements ko compare karne ke liye
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) { // Agar pehla element bada hai next se, to swap karenge
                    int temp = arr[j];    // Temporary variable me value store kara arr ki
                    arr[j] = arr[j + 1]; // Next element ko pehle wale se replace karo
                    arr[j + 1] = temp;  // Temporary value ko next element se replace karo
                }
            }
        }
        // Step 5: Sorted array ko print karna
        for(int i=0;i<arr.length; i++){
            System.out.print(arr[i] +" ");
        }
    }
}
*/

//--------->Selection sorting<--------
/*class sorting{
    public static void main(String[] args){
        int[] arr = {5, 3, 8, 6, 2};
       for (int i=0; i<arr.length-1;i++){
           int smallest=i; // Assume kiya ki i index ka element sabse chhota hai.
           for(int j=i+1; j<arr.length;j++){   // Yeh loop i ke baad wale elements ko scan karke sabse chhota element find karta hai.
               if(arr[smallest]>arr[j]){    //Agar koi chhota element milta hai to smallest ka index update hota hai.
                   smallest=j; //update smallest element with j
               }
           }//Jab hum smallest element ko find kar lete hain, to usse arr[i] ke saath swap karte hain
           int temp = arr[smallest];
           arr[smallest]=arr[i];
           arr[i]=temp;
       }
       for(int i=0;i<arr.length;i++){
           System.out.print(arr[i]+" ");
       }
    }
}*/

// ------------->Insertion sorting <------------

/*
class sorting{
    public static void main(String[] args){
        int[] arr = {5, 3, 8, 6, 2,8 ,56,8,4,54,4,88};
        for(int i=1; i<arr.length;i++){ //loop starts from second element
            int current = arr[i];     // temporarily store the current element
            int j=i-1;               // initialize j as the previous index
            while(j>=0 && arr[j]>current){  // if previous element is greater than current
                arr[j+1]= arr[j];       //shift the element to the right
                j--;                  // Move to the previous index
            }
            arr[j+1]= current;        // place the current element at its correct position
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}*/
// --------->Quick sort<----------- pivot(central point) & partition
/*class sorting {
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            // Partition the array and get the pivot index
            int pi = partition(arr, low, high);

            // Recursively sort elements before and after partition
            quickSort(arr, low, pi - 1);  // Left subarray
            quickSort(arr, pi + 1, high); // Right subarray
        }
    }

    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high]; // Choose the middle element as pivot // arr[high] //arr[(low +high)/2]
        int i = low-1;  // iskaa matlab abhi tak koi bhi pivot nahi hai
        

        for (int j = low; j < high; j++) {
            if (arr[j] <= arr[high]) {
                i++;   //move i to the right
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
int temp = arr[i+1];
        arr[i+1]=arr[high];
        arr[high]=temp;
        return i+1; // pivot index
    }

    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 6, 2, 8, 56, 8, 0,0,0,0,4, 54, 4, 88};
        quickSort(arr, 0, arr.length - 1);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}*/

//------------->Merge sorting<-----------

class sorting{
    public static void conquer(int[] arr, int si, int mid, int ei) {
        int[] merged = new int[ei - si + 1];  // Temporary array to store merged values
        int idx1 = si;  // Pointer for left half
        int idx2 = mid + 1;  // Pointer for right half
        int x = 0;  // Pointer for merged array

        // Merge elements from both halves
        while (idx1 <= mid && idx2 <= ei) {
            if (arr[idx1] <= arr[idx2]) {
                merged[x++] = arr[idx1++];
            } else {
                merged[x++] = arr[idx2++];
            }
        }

        // Add remaining elements from the left half
        while (idx1 <= mid) {
            merged[x++] = arr[idx1++];
        }

        // Add remaining elements from the right half
        while (idx2 <= ei) {
            merged[x++] = arr[idx2++];
        }

        // Copy merged elements back to the original array
        for (int i = 0, j = si; i < merged.length; i++, j++) {
            arr[j] = merged[i];
        }
    }

    public static void Divide(int[] arr, int si , int ei){
       if(si>=ei){
           return;
       }
        int mid= si +(ei-si)/2;
        Divide(arr, si, mid);
        Divide(arr, mid+1, ei);
        conquer(arr, si,mid,ei);
    }

    public static void main(String[] args){
        int[] arr= {2,546,456,4,64,5,4,454,65,65,12,1,2};

        Divide(arr, 0, arr.length-1);
        for(int i=0;i<arr.length;i++) System.out.print(arr[i] + " ");
    }
}




