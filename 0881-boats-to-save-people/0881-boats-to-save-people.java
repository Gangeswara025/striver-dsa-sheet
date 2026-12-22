import java.util.Arrays;
class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int light = 0;
        int heavy = people.length-1;
        int count = 0;

        while(light < heavy) {
            if(people[light] + people[heavy] <= limit) {
                count++;
                light++;
                heavy--;
            }
            else {
                count++;
                heavy--;
            }
        }
        if(light == heavy) {
            count++;
        }
        return count;
    }
}