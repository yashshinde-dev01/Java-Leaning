public class GCD_HCF {
    // program to find the highest comman factor or find gretest common divisior
    public static void main(String[] args) {
        System.out.println(gcd(4,6));
    }
    static int gcd(int a,int b){
        if(a==0){
            return b;
        }
        return gcd(b%a,a);
    }
}
