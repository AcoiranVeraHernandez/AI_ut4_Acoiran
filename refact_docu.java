public class refact_docu {

    public class Main {
        public static void main(final String[] args) {

            int Aumentobase = 15, Aumentoconcalculo = 20, acumulador = 0, Estadoportiempo = 0, copiaAcumulador;

            do {
                Aumentoconcalculo = 10 + Aumentobase;

                acumulador = acumulador + Aumentoconcalculo;
                acumulador++;

                if (acumulador < 10) {
                    Estadoportiempo = 15;
                    acumulador = acumulador - 1;
                } else {
                    Estadoportiempo = 10;
                    acumulador = acumulador - 1;
                }


                copiaAcumulador = acumulador;
                Estadoportiempo = copiaAcumulador;

            } while (acumulador < 100);
        }
    }
}