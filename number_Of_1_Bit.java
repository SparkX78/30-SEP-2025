public class number_Of_1_Bit {
    public static int bit_manipulate(int n){
        int count = 0;
        while(n != 0){
            count += (n & 1);
            n = n >>> 1;
        }
        return count;
    }
    public static void main(String[] args) {
        int n = 11;
        System.out.println(bit_manipulate(n));
    }
}
