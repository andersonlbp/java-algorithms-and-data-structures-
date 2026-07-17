public class SelectionSort {

    public SelectionSort(int[] v){


        for (int i = 0; i < v.length; i++) {

            int currentMin = i;


            for (int j = i + 1; j < v.length; j++) {


                if (v[j] < v[currentMin]) {

                    currentMin = j;

                }


            }

            int oldMin = v[i];
            v[i] = v[currentMin];
            v[currentMin] = oldMin;

        }

        System.out.println(java.util.Arrays.toString(v));

    }



}



