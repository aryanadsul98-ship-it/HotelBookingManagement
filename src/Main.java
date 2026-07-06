import java.util.*;
public class Main 
{
    static int room;
    static int floors;
    static boolean rooms[][];
    static void intialize()
    {
        Scanner s=new Scanner(System.in);
        System.out.println("enter no of floors");
        floors=s.nextInt();
        System.out.println("enter no of room");
        room=s.nextInt();
        rooms =new boolean[floors][room];

    }
    static void view()
    {
        for(int i=0;i<room;i++)
        {
            System.out.println("floors" + (i + 1));
            for(int j=0;j<room;j++)
            {
                System.out.println("room"+(j+1)+"["+(rooms[i][j]?"booked":"available")+"]");
            }
        }
    }
   static void book()
   {
       int i;
       int j;
       Scanner s1=new Scanner(System.in);
       System.out.println("enter floor");
       i=s1.nextInt();
       System.out.println("room");
       j=s1.nextInt();

       if (rooms[i-1][j-1]==false)
       {
           rooms[i-1][j-1] = true;
       }
       else
       {
           System.out.println("room is booked");
       }
   }
    public static void main(String[] args)
    {
        int a;
        intialize();
        do {
            System.out.println("1:view 2:booking 3:exit");
            Scanner c = new Scanner(System.in);
            a = c.nextInt();
            switch (a) {
                case 1:
                    view();
                    break;
                case 2:
                    book();
                    break;

            }
        }
        while (a!=3);
        {
        }
    }
}
//this is aryan. I am testing git commit