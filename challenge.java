import java.util.Scanner;
public class challenge {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<5;i++)
        {
            for(int j=0;j<5;j++)
            {
                if(i!=0 && i!=4)
                {
                if(j==1||j==2||j==3)
                {
                    System.out.print(" ");
                }
                else{
                    System.out.print("*");
                }
            }
            else
            {
                System.out.print("*");
            }
            

            }
            System.out.println();
        }
        sc.close();
    }
        




    
}
