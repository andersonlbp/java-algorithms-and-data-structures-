public class LinearSearch {

    public LinearSearch(int[] vetor, int valor) {

        int posição = - 1;

        for (int i = 0; i < vetor.length - 1; i++) {



            if(valor == vetor[i]){

                posição = i;

            }


        }

        if (posição == -1){
            System.out.println("O " + valor + " é um número inválido, não está na lista");
        }else {

            System.out.println(valor + " encontrado na posição " + posição);
        }

    }
}
