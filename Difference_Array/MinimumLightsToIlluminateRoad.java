/*
 * Problem: Minimum Lights to Illuminate a Road
 * Problem ID: 3964
 * Difficulty: Medium (verify on platform)
 * Topic: Arrays
 * Approach: Difference Array + Sweep Line
 * Language: Java
 */

class Solution {
    public int minLights(int[] lights) {
        if(lights.length == 1){
            if(lights[0] == 0){
                return 1;
            }
            else{
                return 0;
            }
        }

        int[] arr = new int[lights.length];
        int ans = 0;

        for(int i = 0; i<lights.length; i++){
            if(lights[i] != 0){
                arr[Math.max(0, i-lights[i])]++;
                arr[Math.min(lights.length-1, i+lights[i])]--;
            }
        }
        int count = 0; 
        int ptr = 0;
        int plus = 0;
        while(ptr<arr.length){
            if(plus == 0 && arr[ptr] == 0){
                count++;
                ptr++;
            }
            else if (arr[ptr] == 0){
                ptr++;
            }
            else if(arr[ptr]>0){
                plus += arr[ptr];

                ans += (count+2)/3;
                count = 0;
                ptr++;
            }
            else if(arr[ptr]<0){
                plus += arr[ptr];
                ptr++;
            }
        }
        if(count!=0){
            ans += (count+2)/3;
            count = 0;
        }
        return ans;
    }
}