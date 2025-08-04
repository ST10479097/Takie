
package takiem;
import java.util.Scanner;
public class TakieM {

    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        
        int [][]seats={{0,0,0,0,0,0},
            {0,0,0,0,0,0},
            {0,0,0,0,0,0},
            {0,0,0,0,0,0},
            {0,0,0,0,0,0},
            {0,0,0,0,0,0}};
        
        int i,j;
        for (i=0;  i<seats.length;   i++){
            System.out.println("Row"+(0+i));
            for(j=0;  j<6;  j++)
            {System.out.println(""+seats[i][j]);}
            System.out.println("");}
        int row,seat;
        System.out.println("Welcome to our booking System");
        System.out.println("Enter the row (0-4)");
        row=input.nextInt();
        System.out.println("Enter the seat (0-5)");
        seat=input.nextInt();
        
        int amount=0;
                if (seats[row][seat]==0)  {
                    
                    switch (row){
                        case 1:
                        case 2:
                            amount=100;
                            break;
                        case 3:
                        case 4:
                            amount=80;
                            break;
                        default:
                            amount=60;
                    }
                            
                          seats[row][seat]=1;
                    }
                else{
                    System.out.println("The seat is already taken");
        }
                int v,t;
        for (v=0;  v<seats.length;   v++){
            System.out.println("Row"+(0+v));
            for(t=0;  t<6;  t++)
            {System.out.println(""+seats[v][t]);}
            System.out.println("");
    }
         System.out.println("The amount is"+amount);
    }
}
