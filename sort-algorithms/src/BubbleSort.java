public class BubbleSort {

    public BubbleSort(int[] vetor) {

        for (int i = 0; i < vetor.length - 1; i++) {

            for (int j = 0; j < vetor.length - 1; j++) {

                if (vetor[j] > vetor[j + 1]){

                    trocar(vetor, j, j + 1);

                }

            }

        }

        System.out.println(java.util.Arrays.toString(vetor));

    }

    public void trocar(int[] vetor, int index1, int index2){

        int auxiliar = vetor[index1];
        vetor[index1] = vetor[index2];
        vetor[index2] = auxiliar;

    }

}
