/*
 * Problem: Trapping Rain Water
 * LeetCode Number: 42
 * Difficulty: Hard
 * Topic: Arrays, Two Pointers
 * Approach: Two Pointers
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public int trap(int[] height) {
        int a = 0; 
        int b = height.length - 1;
        int middle = height.length - 2;
        int level = 0;

        int ans = 0;

        while(a<b){

            if(Math.min(height[a], height[b]) > level){
                int prevlevel = level;
                level = Math.min(height[a], height[b]);
                ans += (level-prevlevel)*middle;
            }
            
            
            
            if(height[a]<height[b]){
                a++;
                if(a<b && height[a]>=level){
                    ans -= level;
                }
                else if(a<b && height[a]<level){
                    ans -= height[a];
                }
                middle--;
            }
            else if(height[a]>height[b]){
                b--;
                if(a<b && height[b]>=level){
                    ans -= level;
                }
                else if(a<b && height[b]<level){
                    ans -= height[b];
                }
                middle--;
            }
            else{
                a++;
                b--;
                if(a<=b && height[a]>=level){
                    ans -= level;
                }
                else if(a<=b && height[a]<level){
                    ans -= height[a];
                }
                if(a<b && height[b]>=level){
                    ans -= level;
                }
                else if(a<b && height[b]<level){
                    ans -= height[b];
                }
                
                middle -=2;

            }
        }
        return ans;

    }
}