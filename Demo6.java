public class Demo6 {
    public static void main(String[] args) {
        String str="ABCDEFGHIJ";

        System.out.println(str);
        System.out.println(str.toLowerCase());
        System.out.println(str.toUpperCase());
        System.out.println(str.length());
        System.out.println(str.substring(3));
        System.out.println(str.substring(3,6));
        System.out.println(str.startsWith("A"));

        String city="Del#Idr$Mum@Kol";
        String cityArr[]=city.split("\\W+");

        for(String s:cityArr)
        {
            System.out.println(s);
        }

    }
}
