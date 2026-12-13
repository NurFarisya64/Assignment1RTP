import java.util.concurrent.CopyOnWriteArraySet;
class ConcurrentSetA1 {
    public static void main(String[] args){

        CopyOnWriteArraySet<String>set = new CopyOnWriteArraySet<>();

        //Add course codes into the Set
        set.add("CS101");
        set.add("CS102");
        set.add("CS103");
        set.add("CS104");

        //Attempt to add duplicate course codes
        System.out.println(set.add("CS101"));

        //Display all unique course codes
        System.out.println(set);

        //Check whether a course code exists.
        System.out.println(set.contains("CS102"));

        //Remove one course code
        set.remove("CS104");

        //Display total unique course codes
        System.out.println(set.size());
    }
}
