package Basics;

import java.util.HashMap;

public class HighestFreq {
    public int[] highestFrequency(int[] arr){
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        HashMap<Integer, Integer> map = new HashMap<>();
        int min_key = 0;
        int max_key = 0;
        for(int i = 0; i < arr.length; i++){
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        for(int key : map.keySet()){
            if(max < map.get(key)){
                max_key = key;
                max = map.get(key);
            }
        }
        for(int key : map.keySet()){
            if(min > map.get(key)){
                min_key = key;
                min = map.get(key);
            }
        }
        return new int[]{min_key, max_key};
    }
}
