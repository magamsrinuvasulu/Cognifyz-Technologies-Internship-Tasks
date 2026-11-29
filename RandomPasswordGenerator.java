import java.util.*;
class RandomPasswordGenerator{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Random random=new Random();
        System.out.println("Enter Password Length:");
        int length=sc.nextInt();
        System.out.println("Include Numbers?(yes/no)");
        boolean numbers=sc.next().equalsIgnoreCase("yes");
        System.out.println("Include lowercase letter?(yes/no)");
        boolean lower=sc.next().equalsIgnoreCase("yes");
        System.out.println("Include uppercase letter?(yes/no)");
        boolean upper=sc.next().equalsIgnoreCase("yes");
        System.out.println("Include specialcase letter?(yes/no)");
        boolean special=sc.next().equalsIgnoreCase("yes");
        String chars="";
        if(numbers)
            chars+="0123456789";
        if(lower)
        chars+="abcdefghijklmnopqrstuvwxyz";
        if(upper)
        chars+="ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        if(special)
        chars+="!@#$%&";
        else{
            String password="";
            for(int i=0;i<length;i++){
                int index=random.nextInt(chars.length());
                password+=chars.charAt(index);
            }
            System.out.println("Generate Password:"+password);
        }
        sc.close();
    }
}