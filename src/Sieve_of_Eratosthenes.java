public class Sieve_of_Eratosthenes {
    // this is the theorem to find the n prime numbers with optimal time complexity
    public static void main(String[] args) {
       int n=40;
       boolean[]primes=new boolean[n+1];
       sives(n,primes);

    }
    static void sives(int n,boolean[]primes){
        for(int i=2;i*i<=n;i++){
            if(primes[i]==false){
                for(int j=i*2;j<=n;j+=i){
                    primes[j]=true;
                }
            }
        }
        for(int i=2;i<=n;i++){
            if(primes[i]==false){
                System.out.print(i +" ");
            }
        }
    }
}
