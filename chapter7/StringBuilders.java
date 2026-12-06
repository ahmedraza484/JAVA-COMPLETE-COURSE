package chapter7;

public class StringBuilders {
    public static void main(String[] args) {
        StringBuilder stringBuilder = new StringBuilder("Tony");

        // stringBuilder.charAt(0);
        
        // stringBuilder.setCharAt(0, 'S');
        // System.out.println(stringBuilder);

        // INSERT
        stringBuilder.insert(2,'n');
        System.out.println(stringBuilder);

        // DELETE
        stringBuilder.delete(2, 3);
        System.out.println(stringBuilder);


        StringBuilder sb = new StringBuilder("H");
        sb.append('e');
        sb.append('l');
        sb.append('l');
        sb.append('o');
        System.out.println(sb);
        System.out.println(sb.length());

        

    }
}
