//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int[] v1 = {9, 1, 5, 3, 7};
        int[] v2 = {5, 3};
        int[] v3 = {3, 5};
        int[] v4 = {5, 5};
        int[] v5 = {5};
        int[] v6 = {8, 4, 2, 6, 1, 9, 3, 7, 5};
        int[] v7 = {1, 2, 3, 4, 5, 6, 7, 8};
        int[] v8 = {8, 7, 6, 5, 4, 3, 2, 1};
        int[] v9 = {4, 4, 4, 4, 4};
        int[] v10 = {2, 6, 5, 3, 8, 7, 1, 0};
        int[] v11 = {};
        int[] v12 = {0, -3, 5, -1, 2, -8, 4};
        int[] v13 = {10, 10, 10, 5, 5, 20, 20, 1};
        int[] v14 = {1, 2};
        int[] v15 = {100, 50, 75, 25, 90, 10, 60, 40, 80, 30};
        int[] v16 = {3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5};
        int[] v17 = {2, 1};
        int[] v18 = {7, 7, 7, 1, 7, 7, 7};
        int[] v19 = {6, 5, 4, 3, 2, 1, 0};
        int[] v20 = {-5, -10, -1, -20, -3};
        int[] v21 = {-5, -10, -1, -20, -3, 6, 5, 4, 3, 2, 1, 0, 3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5, 100, 50, 75, 25, 90, 10, 60, 40, 80, 30};

        int[][] vetores = {v1,v2,v3,v4,v5,v6,v7,v8,v9,v10,v11,v12,v13,v14,v15,v16,v17,v18,v19,v20, v21};


        for (int i = 0; i < vetores.length; i++) {

            //SelectionSort selectionSort = new SelectionSort(vetores[i]);
            //QuickSort quickSort = new QuickSort(vetores[i]);
            BubbleSort bubbleSort = new BubbleSort(vetores[i]);


        }

    }
}