package week11;

import java.util.ArrayList;
import java.util.Arrays;

public class Loops {
    Integer[] nums = {3, -8, 5, -1, 4, -6, 8, 20, -10};

    public static void main(String[] args) {
        Loops loopsobj = new Loops();
        loopsobj.sumPositives(loopsobj.nums);
        loopsobj.countEvenNums(loopsobj.nums);
        loopsobj.sortArray(loopsobj.nums);
        loopsobj.multiplyBy(loopsobj.nums, 4);
        loopsobj.sumOfDigits(2541);
        System.out.println(Arrays.toString(loopsobj.nums));
    }
    public void sumPositives(Integer[] numbers){
        
        int sum = 0;
        int i = 0;
        while(i < numbers.length) {
            if (numbers[i] > 0){
                sum += numbers[i];
            }
            i++;
        }
        System.out.println(sum);
    }
    public void countEvenNums(Integer[] numbers){
        
        int evenNums = 0;
        for(int num : numbers){
            if (num % 2 == 0){
                evenNums++;
            }
        }
        System.out.println(evenNums);
    }
    public void multiplyBy(Integer[] numbers, int times){
        
        ArrayList<Integer> multiList = new ArrayList<>();
        for(int num : numbers) {
            multiList.add(num*times);

        }
        System.out.println(multiList);
    }
    public void sortArray(Integer[] numbers) {

        Integer[] sortedNums = numbers;
        Arrays.sort(sortedNums);
        System.out.println(Arrays.toString(sortedNums));
    }
    public void sumOfDigits(int number) {

        int digit = number;
        int sum = 0;
        while (digit != 0){
            sum += digit % 10;
            digit = digit / 10;
        }
        System.out.println(sum);

    }
}
