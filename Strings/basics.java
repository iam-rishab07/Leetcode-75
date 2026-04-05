import java.util.*;

class Solution{
   public List<List<String>> groupAnagrams(String[] strs) {
        Map <String,List<String>> map = new HashMap<>();
        for(String word:strs)
        {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String sortedWords = new String(chars);
            if(!map.containsKey(sortedWords))
            {
                map.put(sortedWords,new ArrayList<>());
            }
            map.get(sortedWords).add(word);
        }
        return new ArrayList<>(map.values());
    }
}

public class basics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of strings: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        String[] strs = new String[n];

        System.out.println("Enter strings:");
        for (int i = 0; i < n; i++) {
            strs[i] = sc.nextLine();
        }

        Solution solution = new Solution();
        List<List<String>> result = solution.groupAnagrams(strs);

        System.out.println("Grouped Anagrams:");
        for (List<String> group : result) {
            System.out.println(group);
        }

        sc.close();
    }
}
