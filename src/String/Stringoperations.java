package String;

public class Stringoperations {
    public static void main(String[] args){
                String s1 = "Java Programming";
                String s2 = new String("Java");
                System.out.println("Original string"+s1);
                //length()
                System.out.println("Length is:"+s1.length());
                //charAt()
                System.out.println("Char at index 2"+s1.charAt(2));
                //toUppercase and toLowercase
                System.out.println("Uppercase:"+ s1.toUpperCase());
                System.out.println("Lowercase"+s1.toLowerCase());
                //equals and ==
                System.out.println("using:"+s1==s2);
                System.out.println("using equals()"+s1.equals(s2));;
                //compareTo()
                System.out.println("using compareto:"+s1.compareTo(s2));
                //substring()
                System.out.println("Substring(0-4"+s1.substring(0,4));
                //contain()
                System.out.println("contains"+s1.contains("program"));
                //indesOf()
                System.out.println("index of a"+s1.indexOf('a'));
                //replace()
                System.out.println("replaced java with python"+s1.replace("Java","Python"));
                //startswith()&endwith()
                System.out.println("starts with"+s1.startsWith("Java"));
                System.out.println("ends with:"+s1.endsWith("mming"));
                //triml()
                String s3 ="      Varsha    ";
                System.out.println("Before trim:"+s3);
                System.out.println("After trim:"+s3.trim());
                //concat()
                System.out.println("concat"+s1.concat("Language"));
                //isempty()
                String str =" ";
                System.out.println("Is empty"+str.isEmpty());
                //Split()
                String sentence="java is a very easy lang ";
                String [] arr=sentence.split(" ");
                for(String i:arr){
                    System.out.println(i);
                }
            }
        }


