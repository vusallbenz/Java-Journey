
public class ExerciseArrays {
    public static void main(String[] args) {
        int[] arr = {0, 1, 2, 3, 4, 5, 5, 5, 6, 7, 8, 9, 10};
        createHistogram(arr);
        
    }

    static void createHistogram(int[] arr){
        int[] cnt = new int[100];
        for(int i = 0; i < arr.length; i++){
            cnt[arr[i]]++;
        }

        for(int i = 0; i <= 10; i++){
            for(int j = 0; j < cnt[i]; j++){
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}


/*
 1 *
 2
 3 *
 4 * * *
 5 * * 
*/

//! Best exercise for Arrays