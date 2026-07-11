public class Qns3 {
    public static int findLength(String str){
        if(str.equals("")){
            return 0;
        }
        return 1 + findLength(str.substring(1));        
    }
    public static void main(String[] args) {
        String str = "Sajjad";
        int length = findLength(str);
        System.out.println("Length of the string = " + length);
    }
}
