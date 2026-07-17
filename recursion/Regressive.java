public class Regressive {

    public Regressive(int number) {

        regressive(number);

    }

    public void regressive(int i) {

        System.out.println(i);

        if (i <= 1) {

            System.out.println("Acabou");

        } else {

            regressive(i - 1);

        }

    }
}