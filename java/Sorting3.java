import java.util.*;

class Sorting3
{
    public static void main(String A[])
    {
        int Arr[] = {10,13,34,21,15,7,24};

        for(int No : Arr)
        {
            System.out.print(No+"\t");
        }

        System.out.println();

        Arrays.sort(Arr,2,6);       // Sorts from index 2 to 5

        for(int No : Arr)
        {
            System.out.print(No+"\t");
        }

        System.out.println();


         
    }
}