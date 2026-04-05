import java.util.*;

public class mergeIntervals {
    public static int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b)-> a[0]-b[0]);
        int start = intervals[0][0];
        int end = intervals[0][1];
        List<int[]> list=new ArrayList<>();
        for(int i = 1;i<intervals.length;i++){
            int s=intervals[i][0];
            int e=intervals[i][1];
            if(s<=end){
                end=Math.max(e,end);
            }
            else{
                list.add(new int[]{start,end});
                start=s;
                end=e;
            }
        }
        list.add(new int[]{start,end});
        return list.toArray(new int[list.size()][]);
        
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the no. of Intervals:");
        int n = in.nextInt();
        int[][] arr = new int[n][2];
        System.out.println("Enter the intervals:");
        for(int i=0;i<n;i++)
        {
            System.out.print("Enter the "+(i+1)+"th Interval:");
            for(int j=0;j<2;j++)
            {
                arr[i][j] = in.nextInt();
            }
            
        } 
        System.out.print("The interval array:");
        for(int i=0;i<arr.length;i++)
        {
            System.out.print("["+arr[i][0]+","+arr[i][1]+"]");
        }
        
        int[][] ans = merge(arr);
        System.out.println("\nMerged intervals:");
        for (int i = 0; i < ans.length; i++) {
            System.out.print("[" + ans[i][0] + ", " + ans[i][1] + "] ");
        }

        in.close();
    }
}
