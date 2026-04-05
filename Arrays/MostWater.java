import java.util.*;

public class MostWater {
    
    public static int maxArea(int[] height) {
      int left = 0, right = height.length - 1;
        int maxArea = 0;
        while (left < right) {

            int width = right - left;
            int minHeight = Math.min(height[left], height[right]);

            int area = width * minHeight;
            maxArea = Math.max(maxArea, area);

            while (left < right && height[left] <= minHeight) left++;
            while (left < right && height[right] <= minHeight) right--;

        }
        return maxArea;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter Array size:");
        int n = in.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter "+n+" heights of container:");
        for(int i=0;i<n;i++)
        {
            arr[i] = in.nextInt();
        }
        System.out.print("The Height array is:");
        for(int i=0;i<n;i++)
        {
            System.out.print((arr[i])+" ");
        }
        System.out.println();

        int ans = maxArea(arr);
        System.out.println("The area is:"+ans);

        in.close();
    }
}

