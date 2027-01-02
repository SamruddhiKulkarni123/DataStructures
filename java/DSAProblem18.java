// reverse the singly LL
// 100 -> 200 -> 300 -> 400 -> null
// 400 -> 300 -> 200 -> 100 -> null

// do dry run

// reversal algorithm

class node
{
    public int data;
    public node next;

    public node(int no)
    {
        this.data = no;
        this.next = null;
    }
}

class SinglyLL
{
    public node first;
    public int iCount;

    public SinglyLL()
    {
        this.first = null;
        this.iCount = 0;
    }

    public void InsertFirst(int iNo)
    {
        node newn = new node(iNo);

        newn.next = first;
        first = newn;

        iCount++;
    }

    public int Count()
    {
        return iCount;
    }

    public void Display()
    {
        node temp = null;

        temp = first;

        while(temp != null)
        {
            System.out.print("| "+temp.data+" | "+" -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public void InsertLast(int iNo)
    {
        node newn = new node(iNo);

        if(first == null)
        {
            first = newn;
        }
        else
        {
            node temp = first;

            while(temp.next != null)
            {
                temp = temp.next;
            }
            temp.next = newn;

        }

        iCount++;
    }

    public void ReverseLinkedList()
    {
        // 100 -> 200 -> 300 -> 400 -> null
        // 400 -> 300 -> 200 -> 100 -> null

        node previous = null;
        node current = null;
        node Next = null;

        if(first == null)
        {
            return;
        }

        current = first;

        while(current != null)
        {
            Next = current.next;
            current.next = previous;
            previous = current;
            current = Next;
        }

        first = previous;

    }

    
 
}

class DSAProblem18
{
    public static void main(String A[])
    {
        int iRet = 0;

        SinglyLL sobj = new SinglyLL();

        sobj.InsertFirst(51);
        sobj.InsertFirst(21);
        sobj.InsertFirst(11);
        sobj.InsertLast(101);
        sobj.InsertLast(111);
        

        sobj.Display();

        sobj.ReverseLinkedList();

        sobj.Display();


    }
}