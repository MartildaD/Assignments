public class Main {
    public static void main(String[] args) {
        int[] numbers = {1,2,5,6,7};
        for(int index = 0; index < numbers.length-1; index++){
            if(numbers[index + 1] - numbers[index] > 1){
                System.out.println(numbers[index] + 1);
                break;
            }
        }
    }
}