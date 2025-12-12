import java.util.ArrayList;

public class Race {
   private final int hours = 24;

   public Auto findLeader(ArrayList<Auto> members) {
       int longestDestination = 0;
       Auto leader = null;
       for (int i = 0; i < members.size(); i++) {
           int destination = hours * members.get(i).getSpeed();
           if (destination > longestDestination) {
               longestDestination = destination;
               leader = members.get(i);
           }
       }
       return leader;
   }



}
//km = speed * h