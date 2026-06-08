public class String_notes {
    static void main(String[] args) {
        String str1 = "Hello, World!";
        System.out.println(str1);

        str1.charAt(3);
        
        System.out.println(str1);
        str1.toLowerCase();
        str1.toUpperCase();
        str1.length();
        str1.substring(0, 5);
        str1.contains("World");
        str1.equals("Hello, World!");
        str1.equalsIgnoreCase("hello, world!");
        str1.trim();
        str1.replace("World", "Java");
        str1.split(", ");
        str1.indexOf("o");
        str1.lastIndexOf("o");
        str1.startsWith("Hello");
        str1.endsWith("!");
        str1.isEmpty();
        str1.concat(" Welcome to Java.");
        str1.compareTo("Hello, World!");
        str1.compareToIgnoreCase("hello, world!");
        str1=str1 + " Welcome to Java.";
        System.out.println(str1);

        StringBuilder sb = new StringBuilder("Hello");

        sb.append(", World!");
        System.out.println(sb.toString());

        sb.setCharAt(1, '0');
        System.out.println(sb.toString());
        
        sb.insert(5, " Java");
        System.out.println(sb.toString());

        sb.delete(5, 10);
        System.out.println(sb.toString());

      sb.deleteCharAt(0);
        System.out.println(sb.toString());

        sb.reverse();
        System.out.println(sb.toString());

        StringBuilder sl= new StringBuilder(str1);

        sl.reverse();
        System.out.println(sl.toString());



    }
    
}
