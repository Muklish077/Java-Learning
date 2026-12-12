public class string {
    public static void main(String[]args){
        // String name = "Muklish";

        // System.out.println(name.length());
        // System.out.println(name.charAt(2));             
        // System.out.println(name.toUpperCase());
        // System.out.println(name.toLowerCase());

        // String sentence = "i love java";

        // System.out.println(sentence.contains("java"));
        // String language = "java programing";

        // System.out.println(language.startsWith("java"));
        // System.out.println(language.endsWith("programing"));
        // System.out.println(language.replace("java","python"));


        // String a = "java";
        // String b = "java";
        // System.out.println(a == b);

        StringBuilder sb = new StringBuilder("java");
        sb.append(" programing");
        sb.insert(0, "hello, ");
        sb.delete(0 , 7);
        System.out.println(sb);


    }
    
}
