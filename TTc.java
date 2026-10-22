/*
 * Tic Tac Toe against the computer on the console. The user plays X and the
 * computer plays 0. The computer's move rules, in order:
 *   1. complete its own line if it has two in a row (win)
 *   2. block the user's line if the user has two in a row
 *   3. otherwise take the free square that lies on the most winning lines
 * Rows and columns are numbered 0 to 2.
 */

import java.util.ArrayList;
import java.util.Scanner;



class Board
{
    static char board[] =new char[9];
    static ArrayList<Integer> a1 = new ArrayList<Integer>();
    static ArrayList<Integer> a2 = new ArrayList<Integer>();
    static ArrayList<Integer> a3 = new ArrayList<Integer>();
    static ArrayList<Integer> a4 = new ArrayList<Integer>();
    static ArrayList<Integer> a5 = new ArrayList<Integer>();
    static ArrayList<Integer> a6 = new ArrayList<Integer>();
    static ArrayList<Integer> a7 = new ArrayList<Integer>();
    static ArrayList<Integer> a8 = new ArrayList<Integer>();
    static ArrayList<Integer> posX = new ArrayList<Integer>();
    static ArrayList<Integer> pos0 = new ArrayList<Integer>();
    static Scanner ob = new Scanner(System.in);
   
    Board()
    {
        for(int i =0;i<9; i++)
            board[i] = '-';
    }
   
    void winningPos()
    {
       
        //----vertically column wise
        a1.add(0);
        a1.add(3);
        a1.add(6);
       
        a2.add(1);
        a2.add(4);
        a2.add(7);
       
        a3.add(2);
        a3.add(5);
        a3.add(8);
       
        //-----horizontally row wise
        a4.add(0);
        a4.add(1);
        a4.add(2);
       
        a5.add(3);
        a5.add(4);
        a5.add(5);
       
        a6.add(6);
        a6.add(7);
        a6.add(8);
       
        //----left to right diagonal
       
        a7.add(0);
        a7.add(4);
        a7.add(8);
       
        //right to left diagonal
       
        a8.add(2);
        a8.add(4);
        a8.add(6);
       
    }
   
    boolean acceptUser()
    {
       
        //winningPos();
        int pos;
        while(true)
        {
            System.out.println("Enter the row: ");
            int i = ob.nextInt();
            System.out.println("Enter the column: ");
            int j = ob.nextInt();
            if(i<0 || i>2 || j<0 || j>2)
            {
                System.out.println("Row and column must be 0, 1 or 2. Try again.");
                continue;
            }
            pos = 3*i+j;
            if(board[pos]=='-')
                break;
            System.out.println("That square is taken. Try again.");
        }
        board[pos]='X';
        posX.add(pos);
        System.out.println();
       
        boolean Xwin = checkXwin();
        if(Xwin==true)
            return true;
        else
            return false;
       
    }
   
    boolean checkXwin()
    {
        boolean c1 = posX.containsAll(a1);
        boolean c2 = posX.containsAll(a2);
        boolean c3 = posX.containsAll(a3);
        boolean c4 = posX.containsAll(a4);
        boolean c5 = posX.containsAll(a5);
        boolean c6 = posX.containsAll(a6);
        boolean c7 = posX.containsAll(a7);
        boolean c8 = posX.containsAll(a8);
       
        //if any of the boolean is true, it means that X has won
        if(c1 == true || c2 == true || c3 == true ||c4 == true || c5 == true ||c6 == true || c7 == true ||c8 == true)
        {
            return true;
        }
        return false;
    }
   
    void display()
    {System.out.println();
        for(int i=0; i<9; i++)
        {
            if(i%3==0)
            {
                System.out.println();
            }
            System.out.print(board[i]+"\t");
           
        }
       
        System.out.println();
    }
   
   
    boolean playComp()
    {int cnt=0;
    int min=99;
    int ind=99;
        for(int i=0; i<9;i++)
        {
            boolean bool;
            cnt=0;
           
            //----to make sure that comp wins first
            //ie. if already 2 0s are made, make the 3rd 0
            //if 3 0s are made, this method returns true
            int m1[] = length(a1, pos0);
            bool = makeCompWin(m1);
            if(bool == true)
                return true;
           
           
            int m2[] = length(a2, pos0);
            bool = makeCompWin(m2);
            if(bool == true)
                return true;
           
            int m3[] = length(a3, pos0);
            bool = makeCompWin(m3);
            if(bool == true)
                return true;
           
            int m4[] = length(a4, pos0);
            bool = makeCompWin(m4);
            if(bool == true)
                return true;
           
            int m5[] = length(a5, pos0);
            bool = makeCompWin(m5);
            if(bool == true)
                return true;
           
           
            int m6[] = length(a6, pos0);
            bool = makeCompWin(m6);
            if(bool == true)
                return true;
           
            int m7[] = length(a7, pos0);
            bool = makeCompWin(m7);
            if(bool == true)
                return true;
           
            int m8[] = length(a8, pos0);
            bool = makeCompWin(m8);
            if(bool == true)
                return true;
           
           
           
            //-----------To make sure that the user doesn't win
            //if there are 2 Xs, make the 3rd as 0
            int l1[] = length(a1, posX);
            bool = userNotWin(l1);
            if(bool == false)
                return false;
                   
           
           
            int l2[] = length(a2, posX);
            bool = userNotWin(l2);
            if(bool == false)
                return false;
           
            int l3[] = length(a3, posX);
            bool = userNotWin(l3);
            if(bool == false)
                return false;
           
            int l4[] = length(a4, posX);
            bool = userNotWin(l4);
            if(bool == false)
                return false;
           
            int l5[] = length(a5, posX);
            bool = userNotWin(l5);
            if(bool == false)
                return false;
           
            int l6[] = length(a6, posX);
            bool = userNotWin(l6);
            if(bool == false)
                return false;
           
            int l7[] = length(a7, posX);
            bool = userNotWin(l7);
            if(bool == false)
                return false;
           
            int l8[] = length(a8, posX);
            bool = userNotWin(l8);
            if(bool == false)
                return false;
           
            //-----------------
               
            if(board[i] == '-')
            {
                board[i] = '0';
                //-----------
                if(!a1.contains(i))
                    cnt++;
                if(!a2.contains(i))
                    cnt++;
                if(!a3.contains(i))
                    cnt++;
                if(!a4.contains(i))
                    cnt++;
                if(!a5.contains(i))
                    cnt++;
                if(!a6.contains(i))
                    cnt++;
                if(!a7.contains(i))
                    cnt++;
                if(!a8.contains(i))
                    cnt++;
               
                //----------
               
                if(cnt<min)
                {
                    min = cnt;
                    ind = i;
                }
               
                //--------
               
                board[i] = '-';
                   
            }
        }
       
        board[ind] = '0';
       
        pos0.add(ind);
        boolean Owin = check0win();
        System.out.println();
        if(Owin == true)
            return true;
        else
            return false;
       
    }
   
    boolean userNotWin(int[] l)
    {
        if(l[0]==2 && board[l[1]] == '-')
        {
            board[l[1]] = '0';
            pos0.add(l[1]);
            return false;
        }
        return true;
    }
   
    boolean makeCompWin(int m[])
    {
        if(m[0]==2 && board[m[1]] == '-')
        {
           
                board[m[1]] = '0';
                pos0.add(m[1]);
                return true;
           
        }
        return false;
       
    }
   
    boolean check0win()
    {
        boolean c1 = pos0.containsAll(a1);
        boolean c2 = pos0.containsAll(a2);
        boolean c3 = pos0.containsAll(a3);
        boolean c4 = pos0.containsAll(a4);
        boolean c5 = pos0.containsAll(a5);
        boolean c6 = pos0.containsAll(a6);
        boolean c7 = pos0.containsAll(a7);
        boolean c8 = pos0.containsAll(a8);
       
       
       
        //if any of the booleans is true, the computer (0) has won
        if(c1 == true || c2 == true || c3 == true ||c4 == true || c5 == true ||c6 == true || c7 == true ||c8 == true)
        {
            return true;
        }
        return false;
   
       
    }
    int[] length(ArrayList<Integer> a , ArrayList<Integer> pos)
    {
        int[] arr = new int[2];
        int cnt=0;
        int ind=99;
        for(int i: a)
        {
            if(pos.contains(i))
                cnt++;
            else
                ind = i;
        }
        arr[0] = cnt;
        arr[1] = ind;
        return arr;
    }
   
    boolean checkDraw()
    {
        int flag=0;
        for(char i : board )
        {
            if(i == '-')
            {
                flag=1;
                return false;
            }
        }
       
        return true;
    }
}


public class TTc {

	public static void main(String[] args) {
		 Board b = new Board();
	        b.winningPos();
	       
	       
	        boolean X=false;
	        boolean O= false;
	        boolean draw = false;
	       
	        while(X!=true || O!=true || draw!=true)
	        {
	            System.out.println("\nUser:\n");
	            X = b.acceptUser();
	            if(X==true)
	            {
	                b.display();
	                System.out.println("User Won");
	                break;
	            }
	           
	            b.display();
	           
	            draw = b.checkDraw();
	            if(draw==true)
	            {
	                System.out.println("It's a draw");
	                break;
	            }
	               
	            System.out.println("\nComputer:\n");
	            O = b.playComp();
	            if(O == true)
	            {
	                b.display();
	                System.out.println("Computer Won");
	                break;
	            }
	           
	            b.display();
	           
	           
	        }
		
	}

}
