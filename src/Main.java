public class Main {
    public static void main(String[] args) {

        
        Connection c = new Connection("time-b.timefreq.bldrdoc.gov",13);
        String serverTime = c.receive();
        String x = c.receive();
        System.out.println("Serverzeit: " + serverTime + x);

       // c.close();
    }
}