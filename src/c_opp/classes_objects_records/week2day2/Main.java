package c_opp.classes_objects_records.week2day2;

public class Main {
    public static void main(String[] args) {
        DbConnection c1 = new DbConnection("prod-trino", "trino.socar.az", 8080);
        DbConnection c2 = new DbConnection("test-postgres", "localhost", 5432);

        c1.printInfo();
        c2.printInfo();
    }
}

class DbConnection {

    String name;
    String host;
    int port;

    public DbConnection(String name, String host, int port) {
        this.name = name;
        this.host = host;
        this.port = port;
    }

    public void printInfo() {
        System.out.println(name + " -> " + host + ":" + port);
    }
}