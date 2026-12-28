import java.util.*;

class Sorting4
{
    public static void main(String A[])
    {
        Integer Arr[] = {10,13,34,21,15,7,24};

        for(int No : Arr)
        {
            System.out.print(No+"\t");
        }

        System.out.println();

        Arrays.sort(Arr, Collections.reverseOrder());    

        for(int No : Arr)
        {
            System.out.print(No+"\t");
        }

        System.out.println();


         
    }
}