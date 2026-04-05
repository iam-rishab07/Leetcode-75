import java.util.Scanner;

public class FirstOcc {

    public static int subStr(String haystack, String needle)
    {
        return haystack.indexOf(needle);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter 1st string :");
        String s = sc.nextLine();
        System.out.println("enter substring to search :");
        String t = sc.nextLine();   
        int ans = subStr(s,t);
        if(ans == -1)
        {
            System.out.println("The String "+t+" is not present in "+s);
        }else{
            System.out.println("The String "+t+" is present in "+s+" at index "+ans);
        }
        sc.close();
    }
}
