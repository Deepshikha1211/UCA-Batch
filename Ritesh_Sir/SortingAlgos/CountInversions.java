package SortingAlgos;

import java.util.*;

class CountInversions {

 static int merge(int[]arr, int low, int mid, int high){
        ArrayList<Integer> array = new ArrayList<>();
        int i=low;
        int j=mid+1;
        int count=0;
        
        while(i<=mid && j<=high){
            if(arr[i]<=arr[j]){
                array.add(arr[i]);
                i++;
            }else{
                array.add(arr[j]);
                count+=mid-i+1;
                j++;
            }
        }
        
        while(i<=mid){
            array.add(arr[i]);
            i++;
            
        }
        
        
        while(j<=high){
            array.add(arr[j]);
            j++;
        }
        
        for(int k=low;k<=high;k++){
            arr[k]=array.get(k-low);
        }
        
        return count;
    }
    
    
    static int mergeSort(int[]arr, int low, int high){
        int count=0;
        if(low>=high){
            return count;
        }
        
        int mid = low + (high-low) / 2;
    
        count +=mergeSort(arr,low,mid);
        count+=mergeSort(arr,mid+1,high);
        count+=merge(arr,low,mid,high);
        
        return count;
    }
    static int inversionCount(int arr[]) {
        // Code Here
        int n = arr.length;
        return mergeSort(arr,0,n-1);
        
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 1, 3, 5};  // sample array
        int result = inversionCount(arr);
        System.out.println("Inversion Count = " + result);
    }

}
