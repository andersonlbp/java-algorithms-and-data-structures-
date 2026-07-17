public class BinarySearch {

    public Integer Busca(int valor, int[] lista){


        int iteracao = 0;
        int maior = lista.length-1;
        int menor = 0;
        int n = (maior + menor)/2;


        while (valor != lista[n]){

            iteracao += 1;

            n = (maior + menor)/2;
            if (menor > maior){

                System.out.println("O " + valor + " é um número inválido, não está na lista");
                return null;
            }


            if(valor < lista[n]) {

                maior = n - 1;

            } else if (valor > lista[n]) {

                menor = n + 1;

            }

        }

        n += 1;

        System.out.println(valor + " encontrado na posição " + n + " em " + iteracao + " iterações");
        return lista[n];



    }


}
