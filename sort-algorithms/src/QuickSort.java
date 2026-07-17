public class QuickSort {

    public QuickSort(int[] vetor) {

        ordenar(vetor, 0, vetor.length - 1);
        System.out.println(java.util.Arrays.toString(vetor));

    }

    public void ordenar(int[] vetor, int inicio, int fim){

        int itemE = inicio;
        int itemD = fim;

        if (fim - inicio >= 2){

            int indexPivo = (fim - inicio)/2 + inicio;
            trocar(vetor, indexPivo, fim);
            indexPivo = fim;

            while (itemE < itemD){

                while (vetor[itemE] < vetor[indexPivo]){

                    itemE++;

                }

                while (vetor[itemD] > vetor[indexPivo]){

                    itemD--;

                }

                if (itemE <= itemD){

                    trocar(vetor, itemE, itemD);
                    itemE++;
                    itemD--;

                }



            }



            ordenar(vetor, inicio, itemD);
            ordenar(vetor, itemE, fim);

        } else if (fim - inicio == 1) {

            if (vetor[fim] < vetor[inicio]){

                trocar(vetor, inicio, fim);

            }

        }


    }

    public void trocar(int[] vetor, int index1, int index2){

        int auxiliar = vetor[index1];
        vetor[index1] = vetor[index2];
        vetor[index2] = auxiliar;

    }

}
