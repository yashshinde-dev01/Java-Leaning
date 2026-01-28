public class LCM {
    // find the LCM mean min number that divisible by a and b
    // formula is a*b/gcd(a,b);
    public static void main(String[] args) {
        System.out.println(lcm(4,6));
    }
    static int lcm(int a,int b){
        return a*b/gcd(a,b);
    }
    static int gcd(int a,int b){
        if(a==0){
            return b;
        }
        return gcd(b%a,a);
    }

}
