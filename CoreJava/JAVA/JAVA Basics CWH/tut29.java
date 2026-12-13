public class tut29 {
    public static void main(String[] args) {
        //QUESTION NUMBER 1,2,3
        {//        float[] arr = {2.21f,2.29f,4.20f,5.45f,3.67f};
//        double sum = 0;
//        for (int i=0;i<arr.length;i++)
//        {
//            sum = sum+arr[i];
//        }
//        System.out.println("The sum is "+sum);


//         int[] arr = {1,4,5,78,9,6};
//         int a = 5;
//         int b = 10;
//         for(int i = 0;i<arr.length;i++){
//             if(arr[i]==a){
//                 System.out.println("The number is at index at " + i);
//                 break;
//             }
//
//         }


//        int[] arr = {100,40,58,78,96,65};
//        int count = 0;
//        for(int element : arr){
//            count = count + element;
//        } System.out.println(count/arr.length);}
        }

        //QUESTION NUMBER 4
        {
            int a = 2;
            int b = 3;
            int[][] arr = new int[a][b];
            arr[0][0] = 1;
            arr[0][1] = 2;
            arr[0][2] = 3;
            arr[1][0] = 4;
            arr[1][1] = 5;
            arr[1][2] = 6;

            int[][] arr2 = new int[a][b];
            for (int i = 0; i < a; i++) {
                for (int j = 0; j < b; j++) {
                    arr2[i][j] = arr[i][j];
                }
            }

//        arr2[0][0] = 1; arr2[0][1] = 2; arr2[0][2] = 3;
//        arr2[1][0] = 4; arr2[1][1] = 5; arr2[1][2] = 6;

            int[][] arr3 = new int[2][3];
//        arr3[0][0] = arr[0][0] + arr2[0][0] ;
//        arr3[0][1] = arr[0][1] + arr2[0][1] ;
//        arr3[0][2] = arr[0][2] + arr2[0][2] ;
//        arr3[1][0] = arr[1][0] + arr2[1][0] ;
//        arr3[1][1] = arr[1][1] + arr2[1][1] ;
//        arr3[1][2] = arr[1][2] + arr2[1][2] ;

            for (int i = 0; i < a; i++) {
                for (int j = 0; j < b; j++) {
                    arr3[i][j] = arr[i][j] + arr2[i][j];
                }
            }


//            for (int i = 0; i < a; i++) {
//                for (int j = 0; j < b; j++) {
//                    System.out.print(arr3[i][j] + " ");
//                }
//                System.out.println();
//            }
//        }


        }


        //QUESTION NUMBER 5
        {
            int[] arr6 = new int[6];
            int[] arr5 = {43, 48, 25, 46, 10, 20};

            int i = 0;
            int j = arr5.length - 1;

            while (i < j) {
                int temp = arr5[i];
                arr5[i] = arr5[j];
                arr5[j] = temp;
                i++;
                j--;
            }
            for (int element : arr5) {
                System.out.print(element+" ");
            }
        }


        //QUESTION NUMBER 6
        {
            int[] arr6 = {43, 48, 25, 46, 10, 20};
            int max = arr6[0];
            for (int element : arr6) {
                if (element > max) {
                    max = element;
                }

            }
            //System.out.println(max);}
        }


        //QUESTION NUMBER 7
        {
            int[] arr7 = {43, 48, 25, 46, 10, 20};
            int min = arr7[0];
            for (int element : arr7) {
                if (element < min) {
                    min = element;
                }
            }
//            System.out.println(min);
        }


        //QUESTION NUMBER 8
        {
            int[]arr8 = { 10, 20,30,40,50};
            boolean isSorted = true;
            for (int i = 0; i < arr8.length-1; i++) {
                if(arr8[i]<arr8[i+1]){
                    isSorted = true;
                }
                else {
                    isSorted = false;
                    break;
                }

            }
//            System.out.println("isSorted: "+isSorted);
        }

    }
}
