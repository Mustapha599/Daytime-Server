public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        
        Connection c = new Connection("time-b.timefreq-bld.gov",13);
        String serverTime = c.receive();
        System.out.println("Serverzeit: " + serverTime);

        c.close();
    }
}