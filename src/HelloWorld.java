

public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("ASCII table");
        System.out.println("=============");
        for (int asciiValue = 33; asciiValue < 256; asciiValue++) {
            //System.out.printf("%d:%c\n", asciiValue, (char)asciiValue);
            System.out.println(asciiValue + ":" + (char)asciiValue);
        }
    }
}
