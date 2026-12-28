import java.util.*;

class Sorting2
{
    public static void main(String A[])
    {
        int Arr[] = {10,13,7,21,15};

        for(int No : Arr)
        {
            System.out.print(No+"\t");
        }

        System.out.println();

        Arrays.sort(Arr);

        for(int No : Arr)
        {
            System.out.print(No+"\t");
        }

        System.out.println();


         
    }
}