import java.io.File;
import java.util.Arrays;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.util.Scanner;

public class SuperMedian 
{
    public static void main(String[] args)
    {
        String inputFileName;
        String outputFileName;
        if (args.length == 2) {
            inputFileName = args[0];
            outputFileName = args[1];
        }
        else if (args.length == 1){
            inputFileName = args[0];
            outputFileName = "medianOutput.txt";
        }
        else {
            System.out.println("Usage: java SortAndMedian <input_file>");
            System.out.println("Alt Usage: java SortAndMedian <input_file> <output_file>");
            return;
        }


        try{
            File inFile = new File (inputFileName);
            Scanner inFileScan = new Scanner(inFile);
            String list = inFileScan.nextLine();
            String[] stringArray = list.split(" "); 
            int[] intArray = new int[stringArray.length];
            for(int i = 0; i < stringArray.length; i++)
            {
                intArray[i] = Integer.parseInt(stringArray[i]);
            }

            int median = Median(intArray);
            Arrays.sort(intArray);

            File outFile = new File (outputFileName);
            FileWriter outWriter = new FileWriter(outFile);
            outFile.createNewFile();
            for (int num : intArray)
            {
                outWriter.write(num +" ");
            }
            outWriter.append("\nMedian: " + median);
            outWriter.close();
            inFileScan.close();
        } catch (FileNotFoundException e){
            System.out.println("File not found: " + inputFileName);
        } catch (Exception e){
            System.out.println("unexpected error");
        }       
    }
    public static int Median(int[] list){
        int n = list.length;
        return Select(list, (n/2));
    }
    public static int Select(int[] list, int selection)
    {
        int n = list.length;
        if (n <= 5) {
            return AdhocSelect(list, selection);
        }
        int medSize = ((n % 5)==0) ? (n/5) : ((n/5)+1);

        int[] medians = new int[medSize];
        for (int i = 0; i < medSize; i++){
            int start = 5 * i;
            int end = ((5 * i + 4) < n) ? (5 * i + 4) : (n - 1);
            int mid = ((end - start) / 2); //((end - start + 1) / 2)
            medians[i] = AdhocSelect(Arrays.copyOfRange(list, start, end + 1), mid);
        }
  
        int pivot = Select(medians,(medSize/2));

        int[] pq = partition2(list,pivot);
        
        int p = pq[0];
        int q = pq[1];
        if (selection < p){
            return Select(Arrays.copyOfRange(list, 0, p), selection);}
        else if (selection > q){
            return Select(Arrays.copyOfRange(list, q + 1, n), selection - q - 1);}
        else{
            return pivot;}
    }
    

//(*n must be <= 5*)
    public static int AdhocSelect(int[] array, int selection){
        int[] sortedList = AdhocSort(array);
        return sortedList[selection];
    }

//(*n must be <= 5*)
    public static  int[] AdhocSort(int[] array)
    {
        int n = array.length;
        if (n == 1)
            return array;
        else if (n == 2)
            return AdhocSort2(array);
        else if (n == 3)
            return AdhocSort3(array);
        else if (n == 4)
            return AdhocSort4(array);
        else
            return AdhocSort5(array);
    }


    public static int[] AdhocSort2(int[] list)
    {
        if (list[0] > list[1])
            swap(list, 0, 1);
        return list;
    }

    public static int[] AdhocSort3(int[] list)
    {
        if (list[0] > list[1])
            swap(list,0,1);
        return insert(new int[]{list[0], list[1]}, list[2]);
    }

    public static int[] AdhocSort4(int[] list) {
        if (list[0] > list[1]) {
            swap(list, 0, 1);
        }
        if (list[2] > list[3]) {
            swap(list, 2, 3);
        }
        if (list[0] > list[2]) {
            int[] temp = {list[2], list[3], list[0], list[1]};
            list = temp;
        }
        return insert(new int[]{list[0], list[2], list[3]}, list[1]);
    }


//(*This algorithm performs at most 7 comparisons*)
    public static int[] AdhocSort5(int[] list) {
        if (list[0] > list[1]) {
            swap(list, 0, 1);
        }
        if (list[2] > list[3]) {
            swap(list, 2, 3);
        }
        if (list[0] > list[2]) {
            int[] temp = {list[2], list[3], list[0], list[1], list[4]};
            list = temp;
        }
        int[] temp = {list[0], list[2], list[3]};
        int[] xList = insert(temp, list[4]);
        int[] temp2 = insert(new int[]{xList[1], xList[2], xList[3]}, list[1]);
        return new int[]{xList[0] , temp2[0], temp2[1], temp2[2], temp2[3]};
    }


 //(*This is an ad-hoc insert. n is either 2 or 3.
   //Performs at most 2 comparisons*)
   public static int[] insert(int[] list, int x) 
   {
    int n = list.length;
    int[] result = new int[n + 1];

    if (x < list[0]) {
        result[0] = x;
        for (int i = 0; i < n; i++) {
            result[i + 1] = list[i];
        }
    } else if (x < list[1]) {
        result[0] = list[0];
        result[1] = x;
        for (int i = 1; i < n; i++) {
            result[i + 1] = list[i];
        }
    } else if (n == 2 || x < list[2]) {
        result[0] = list[0];
        result[1] = list[1];
        result[2] = x;
        if (n == 3) {
            result[3] = list[2];
        }
    } else {
        for (int i = 0; i < n; i++) {
            result[i] = list[i];
        }
        result[n] = x;
    }

    return result;
    }

    public static void swap(int[] list, int i, int j) {
        int temp = list[i];
        list[i] = list[j];
        list[j] = temp;
    }

    public static int[] partition2(int[] arr, int pivot) {
        int low = 0;
        int high = arr.length - 1;
        int i = low - 1;
        int j = high + 1;

        while (true) {
            do {
                i++;
            } while (arr[i] < pivot);

            do {
                j--;
            } while (arr[j] > pivot);

            if (i >= j) {
                return new int[]{i, j};
            }

            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }
}
