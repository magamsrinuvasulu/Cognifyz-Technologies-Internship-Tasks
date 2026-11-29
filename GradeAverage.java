import java.util.*;
class GradeAverage{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Number of Students");
        int n=sc.nextInt();
        System.out.println("Enter the number of grades");
        double[] grades=new double[n];

        int sum=0;
        for(int i=0;i<n;i++){
            System.out.println("Enter grade " + (i + 1) + ":");
            grades[i]=sc.nextDouble();
            sum+=grades[i];
        }
        double avg=sum/n;
        System.out.println("Total Marks:"+sum);
        System.out.println("Average Grade:"+avg);
    }
}