import java.util.*;

class Sorting5
{
    public static void main(String A[])
    {
        Integer Arr[] = {10,13,34,21,15,7,24};

        for(int No : Arr)
        {
            System.out.print(No+"\t");
        }

        System.out.println();

        int index = Arrays.binarySearch(Arr,21);

        if(index >= 0)
        {
            System.out.println("Element is present");
        }
        else
        {
            System.out.println("There is no such element");
        }

        for(int No : Arr)
        {
            System.out.print(No+"\t");
        }

        System.out.println();
    
    }
}