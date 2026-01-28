public class Prime {
    public static void main(String[] args) {
        int n=10;
        for(int i=1;i<n;i++){
            System.out.println(i+" "+isprime(i));
        }
    }
    static boolean isprime(int n){
        if(n<=1){
            return false;
        }
        int c=2;
        while(c*c<=n){
            if(n%c==0){
                return false;
            }
            c++;
        }
        return true;
    }
}

// brutful solution
//public class Prime{
//    public static void main(String[] args) {
//        int n=15;
//        for(int i=1;i<=n;i++){
//            int flag=1;
//            if(i<=1){
//                flag=0;
//            }
//            for(int j=2;j<=i/2;j++){
//                if(i%j==0){
//                    flag=0;
//                }
//            }
//            if(flag==1){
//                System.out.print(i+" ");
//            }
//        }
//    }
//}

