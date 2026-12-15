public class SumofDigitt {
    public static void main(String[] args) {
        int a=15426;
        int sum =0;
        while(a!=0){
            sum+=a%10;
            a/=10;
        }
        System.out.println(sum);
    }
}
