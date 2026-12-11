package Findmytrain;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FindMyTrain {
    public static void main(String[] args)
    {
        TrainSystem system=new TrainSystem();

        //adding new station
        Station station1=new Station("ST01","Warora");
        Station station2=new Station("ST02","Amravati");

        //adding new trains
        Train train1=new Train("TR01","Express train","Express");
        Train train2=new Train("TR02","Intercity","Passenger");

        Platform p1=new Platform(1);
        Platform p2=new Platform(2);

        p1.setTrain(train1);
        p2.setTrain(train2);

        List<Platform> platformList=new ArrayList<>();
        platformList.add(p1);
        platformList.add(p2);

        station1.setPlatformlist(platformList);


        Schedule s1=new Schedule(train1,station1,"9AM","9:10AM",p1);
        Schedule s2=new Schedule(train1,station1,"10AM","10:10AM",p1);

        system.addStations(station1);
        system.addStations(station2);
        system.addTrain(train1);
        system.addTrain(train2);
        system.addschedules(s1);
        system.addschedules(s2);

        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the source :");
        String source=sc.nextLine();
        System.out.println("Enter the Destination :");
        String des=sc.nextLine();

        List<Schedule> mytrains = system.findmytrains(source,des);
        System.out.println("your trains between "+ source+ "and "+ des);
        System.out.println(mytrains);

    }
}
