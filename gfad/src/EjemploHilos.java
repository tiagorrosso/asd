public class EjemploHilos {
    public class EjemploHilos {
        public static void main(String[] args) {
            // Forma 1: Runnable
            Thread t1 = new Thread(() -> {
                for(int i=0; i<5; i++) System.out.println("Hilo 1: " + i);
            });

            // Forma 2: Clase que extiende Thread
            MiHilo t2 = new MiHilo();

            t1.start();
            t2.start();
        }
    }

    class MiHilo extends Thread {
        @Override
        public void run() {
            System.out.println("Corriendo hilo extendido");
        }
    }

    // --- SINCRONIZACIÓN (Evitar condiciones de carrera) ---
    class CuentaBancaria {
        private int saldo = 1000;

        // 'synchronized' bloquea para que solo un hilo entre a la vez
        public synchronized void retirar(int cantidad) {
            if (saldo >= cantidad) {
                saldo -= cantidad;
                System.out.println("Retirado: " + cantidad);
            } else {
                System.out.println("Saldo insuficiente");
            }
        }
    }
}
