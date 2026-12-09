package javaPrograms;

import java.util.HashMap;

public class demo1 {
/*Given the integer array [4, 2, 7, 2, 9, 4, 1], write a Java method to identify and print duplicate values
without printing any duplicate more than once. Use an appropriate Java Collection.*/
    public static void main(String[] args) {

                int a []= {4, 2, 7, 2, 9, 4, 1};
                HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
                for (int x:a){
                    map.put(x,map.getOrDefault(x,0)+1);
                }
        System.out.println(map);
                for(int key: map.keySet()){
                    if(map.get(key)==2){
                        System.out.println(key);
                        break;
                    }
                }

    }
}
