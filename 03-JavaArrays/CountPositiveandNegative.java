public class CountPositiveandNegative{
    public static void main(String[] args){
        int[] arr = {10, -5, 10, -15, 6};
        int positive = 0, negative = 0;

        for(int i=0;i<arr.length;i++){
             if (arr[i] > 0) {
                positive++;
            } else if (arr[i] < 0) {
                negative++;
            }
        }
        System.out.println("Positive = " + positive);
        System.out.println("Negative = " + negative);
    }

}
