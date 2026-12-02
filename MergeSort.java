public class MergeSort {
    public static void main(String[] args) {
        int[] arr = {2,3,1,8,5,4,9};
        int low =0;
        int high = arr.length-1;
      mergeSort(arr,low,high);

      for(int v : arr)
      {
          System.out.print(v + " ");
      }
    }
     static void mergeSort(int[] arr,int low, int high)
    {
        if(low>=high)
        {
            return;
        }
        int mid = low + (high-low)/2;
        mergeSort(arr,low,mid);
        mergeSort(arr,mid+1,high);
        merge(arr,low,mid,high);
    }
    public static void merge(int[] arr,int low,int mid,int high)
    {
        int[] temp = new int[high-low+1];
        int i=low;
        int j=mid+1;
        int k =0;

        while(i<=mid && j<=high)
        {
            if(arr[i]<=arr[j])
            {
                temp[k] = arr[i];
                i++;
            }
            else {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        //leftovers

        while(i<=mid)
        {

                temp[k] = arr[i];
                i++;
                k++;

        }
        while(j<=high)
        {

                temp[k]=arr[j];
                j++;
                k++;

        }
        //copy to main array

        for(int x=0;x< temp.length;x++)
        {
            arr[x+low] = temp[x];
        }
    }
}
