//Best time to buy and sell stocks 
import java.util.Scanner;


public class BuySellStocks {
     public static int maxProfit(int[] prices,int n){
        int maxprofit = 0;
        int minprice=Integer.MAX_VALUE;
        for(int i=0;i<n;i++)
        {
            if(prices[i]<minprice)
            minprice = prices[i];
            else if(prices[i]-minprice>maxprofit)
            maxprofit = prices[i]-minprice;
        }
        return maxprofit;
    }
    

    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter Array size:");
        int n = in.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter "+n+" Prices of Stock:");
        for(int i=0;i<n;i++)
        {
            arr[i] = in.nextInt();
        }
        System.out.print("The Prices array is:");
        for(int i=0;i<n;i++)
        {
            System.out.print((arr[i])+" ");
        }
        System.out.println();
        int ans=maxProfit(arr, n);
        System.out.println("Maximum profit made is:"+ans);

        in.close();
    }
}
