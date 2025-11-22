public class Main {
    public static void main(String[] args) {
        Video V1 = new SD("V1");
        Video v2= new HD("hd1");
        System.out.println(V1.info());
        System.out.println(v2.info());
    }

}