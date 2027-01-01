package c_opp.classes_objects_records.week2day4;

public class Main{
    public static void main(String[] args) {

        StaticMembers u1 = new StaticMembers("Narmin");
        StaticMembers u2 = new StaticMembers("jony");
        StaticMembers u3 = new StaticMembers("sofia");


        System.out.println("total users count:" + StaticMembers.count);
        System.out.println("Total users from user 2: " + u2.count);

    }
}



class StaticMembers {

    String name;
    static int count=0;

    StaticMembers(String name){
        this.name = name;
        count++;
    }


}
