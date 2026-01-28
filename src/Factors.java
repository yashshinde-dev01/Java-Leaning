import java.util.ArrayList;

//public class Factors {
//    public static void main(String[] args) {
//        int n=20;
//        for(int i=1;i<=n;i++){
//            if(n%i==0){
//                System.out.println(i);
//            }
//        }
//    }
//}
// method -2;
//public class Factors{
//    public static void main(String[] args) {
//        int n=20;
//        for(int i=1;i<=Math.sqrt(n);i++){
//            if(n%i==0){
//                if(n/i==i){
//                    System.out.print(i+ " ");
//                }else{
//                    System.out.print(i+" "+n/i+" ");
//                }
//            }
//        }
//    }
//}
// method-3;
public class Factors{
    public static void main(String[] args) {
        ArrayList<Integer>lst=new ArrayList<>();
        int n=20;
        for(int i=1;i<=Math.sqrt(n);i++){
            if(n%i==0){
                if(n/i==i){
                    System.out.print(i+" ");
                }else{
                    System.out.print(i+" ");
                    lst.add(n/i);
                }
            }
        }
        for(int i=lst.size()-1;i>=0;i--){
            System.out.print(lst.get(i)+" ");
        }
    }
}
