import java.util.concurrent.ConcurrentHashMap;
class ConcurrentMap {
    public static void main(String[] args){
        ConcurrentHashMap<String, String> map = new ConcurrentHashMap<>();

        //Add at least 50 student-course records
        for(int i=1; i<=50; i++){
            String studentID = "S"+i;
            String courseCode = "CS101";

            map.put(studentID, courseCode);
        }

        //Retrieve the course registered by a specific student
        System.out.println(map.get("S1"));

        //Update the course of a student
        map.replace("S1", "CS102");

        //Check whether a student ID exists
        System.out.println(map.containsKey("S2"));

        //Remove a student registration
        map.remove("S3");

        //Display all registrations
        System.out.println(map);

        //-------------------TASK5: Parallel Stream------------------

        //Using the registration data created in Task 3:
        //1.Count the number of students registered for each course

        //Get all unique course codes
        java.util.Set<String> courses = new java.util.HashSet<>(map.values());

        //Store course registration counts
        java.util.Map<String, Long> totals =
                new java.util.HashMap<>();

        //Count students registered for each Course
        System.out.println("\nStudents Registered for Each Course:");

        for(String course: courses){
            long count = map.values().parallelStream()
                    .filter(c->c.equals(course))
                    .count();

            totals.put(course, count);

            // Display each course and its total students
            System.out.println(course + " = " + count + " students");
        }

        //Identify the most popular course
        System.out.println("Most popular course:");

        totals.entrySet().stream()
                .max(java.util.Map.Entry.comparingByValue())
                .ifPresent(e-> System.out.println(
                        e.getKey() + " : " +e.getValue()
                ));

        //Display thread names used during processing
        System.out.println("Thread names:");

        map.entrySet().parallelStream()
                .forEach(entry->
                        System.out.println(
                                Thread.currentThread().getName() + " processing "
                                + entry.getKey()
                        ));
    }
}
