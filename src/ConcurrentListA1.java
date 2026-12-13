package WEEK_12;

import java.util.concurrent.CopyOnWriteArrayList;

public class ConcurrentListA1 {
    public static void main(String[] args){

        CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();

        //Add 50 registration records
        for (int i=1; i<=50; i++){
            list.add("S"+i+ " :CS101");
        }

        //Display all registration records
        System.out.println(list);

        //Display the total number of registration requests
        System.out.println(list.size());

        //Check whether a specific course exists in the list
        System.out.println(list.contains("CS102"));

        //Retrieve and display the registration record at index position 10
        System.out.println(list.get(10));

    }
}
