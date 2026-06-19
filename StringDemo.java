public class StringDemo{
    public static void main(String[] args) {
        String name="java programming";
        System.out.println("original:"+name);
        System.out.println("length:"+name.length());
        System.out.println("Upper:"+name.toUpperCase());
        System.out.println("Trimmed:"+name.trim());
        System.out.println("Substring:"+name.contains("pro"));
        System.out.println("replace:"+name.replace("java","python"));
        
    }
}
