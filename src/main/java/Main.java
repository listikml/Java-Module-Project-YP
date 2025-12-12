import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Auto newAuto1 = new Auto();
        newAuto1.inputAutoData();

        Auto newAuto2 = new Auto();
        newAuto2.inputAutoData();

        Auto newAuto3 = new Auto();
        newAuto3.inputAutoData();

        ArrayList<Auto> members = new ArrayList<>();
        members.add(newAuto1);
        members.add(newAuto2);
        members.add(newAuto3);

        Race leaderRace = new Race();
        Auto leader = leaderRace.findLeader(members);

        System.out.println("Самая быстрая машина: " + leader.getModel());

    }
}