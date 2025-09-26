public class String_Methods {
    public static void main(String[] args){
        String name = new String(" Pranav");
        System.out.println(name);
        int value = name.length();
        System.out.println(value);

        System.out.println(name.toLowerCase());
        System.out.println(name.toUpperCase());

        //to trim the exstra spaces in the string
        System.out.println(name.trim());
        System.out.println(name.substring(3));
        System.out.println(name.substring(1, 4));
        System.out.println(name.replace('P', 'A'));

        System.out.println(name.charAt(1));
        System.out.println(name.indexOf('n'));

        //doesnt care if charecter is lower case or upper case just return true for equal string
        System.out.println(name.equalsIgnoreCase("pranav"));

        //Escape sequens charecters
        System.out.println("My name is \"pranav\" ");

    }
}
