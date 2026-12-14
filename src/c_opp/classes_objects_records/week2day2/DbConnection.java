package c_opp.classes_objects_records.week2day2;

import c_opp.classes_objects_records.week2day2.DbConnection;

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




