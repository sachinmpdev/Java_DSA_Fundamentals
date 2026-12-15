public class CountEvenNumber{
    public static void main(String[] args) {
        int [] arr ={1, 20, 31, 40, 50};
        int count = 0;

        for(int i=0; i<arr.length;i++){
            if(arr[i]%2==0){
                count++;
            }
        }
        System.out.println("Even count" + count);
    }
    
}