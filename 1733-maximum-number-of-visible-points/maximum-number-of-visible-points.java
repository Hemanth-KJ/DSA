import java.util.*;

class Solution {

    public int visiblePoints(List<List<Integer>> points, int angle, List<Integer> location) {
      List<Double> angles = new ArrayList<>();

      int x = location.get(0);
      int y = location.get(1);
      int same=0;
      for(List<Integer> point:points){
        int dx=point.get(0) - x;
        int dy=point.get(1) - y;

        if(dy==0 && dx == 0){
            same++;
            continue;
        }
        double degree = Math.toDegrees(
            Math.atan2(dy, dx)
            );
       angles.add(degree);
      }

      Collections.sort(angles);

      int n=angles.size();

      for(int i=0; i <n ; i++) {
         angles.add(angles.get(i)+360.0);
      }

      int left=0;
      int maxVisibility=0;
      
     
     for(int right=0; right < angles.size(); right++){
        while(angles.get(right) -angles.get(left) >
         angle + 1e-9){
            left++;
        }

        maxVisibility =Math.max(
          maxVisibility, 
          Math.min(n, right-left+1)
          );
     }

     return maxVisibility+same;
    }
}