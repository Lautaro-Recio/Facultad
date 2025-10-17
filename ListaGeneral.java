class Nodo {
    int info;
    Nodo ant, sig;

    public Nodo() {
        this.info = info;
        this.ant = null;
        this.sig = null;
    }
}

public class ListaGeneral {
    Nodo raiz;

    public ListaGeneral() {
        raiz = null;
    }

    public void insertar(int n, int y) {
        if (contarNodos() == 4) {
            insertarFinal(n);
            insertarFinal(y);
        } else {
            insertarInicio(y);
            insertarInicio(n);
        }
    }

    private void insertarInicio(int x) {
        Nodo nuevo = new Nodo();
        nuevo.info = x;
        nuevo.sig = nuevo.ant = null;
        if (raiz == null) {
            nuevo.sig = raiz;
            raiz = nuevo;
        } else {
            nuevo.sig = raiz;
            raiz.ant = nuevo;
            raiz = nuevo;
        }
    }

    private void insertarFinal(int x) {
        Nodo nuevo = new Nodo();
        nuevo.info = x;
        nuevo.sig = nuevo.ant = null;
        if (raiz == null) {
            raiz = nuevo;
        } else {
            Nodo reco = raiz;
            while (reco.sig != null) {
                reco = reco.sig;
            }
            reco.sig = nuevo;
            nuevo.ant = reco;
        }
    }

    public int contarNodos() {
        int cant = 0;
        Nodo reco = raiz;
        while (reco != null) {
            cant = cant + 1;
            reco = reco.sig;
        }
        return cant;
    }

    public int sumarPosImpares() {
        int i = 1;
        int suma = 0;
        Nodo reco = raiz;
        while (reco != null) {
            if (i % 2 != 0)
                suma += reco.info;
            i = i + 1;
            reco = reco.sig;
        }
        return suma;
    }

    public void borrarPrimeroYUltimo() {
        int total = contarNodos();

        if (total <= 1) {
            raiz = null;
            return;
        }
        if (total == 2) {
            raiz = null;
            return;
        }
        raiz = raiz.sig;
        raiz.ant = null;
        Nodo reco = raiz;
        while (reco.sig != null)
            reco = reco.sig;
        reco.ant.sig = null;
    }

    public void intercambiarPrimeroYUltimo() {

        Nodo primero = raiz;

        Nodo ultimo = raiz;
        while (ultimo.sig != null)
            ultimo = ultimo.sig;

        int reco = primero.info;
        primero.info = ultimo.info;
        ultimo.info = reco;
    }

    public void borrarCoincidentes() {
        if (raiz == null) {
            return;
        }
        int valor = raiz.info;
        Nodo reco = raiz.sig;

        while (reco != null) {
            if (reco.info == valor) {
                if (reco.ant != null)
                    reco.ant.sig = reco.sig;
                if (reco.sig != null)
                    reco.sig.ant = reco.ant;
            }
            reco = reco.sig;
        }
    }

    public void imprimir() {
        Nodo reco = raiz;
        while (reco != null) {
            System.out.print(reco.info);
            if (reco.sig != null) {
                System.out.print("-");
            }
            reco = reco.sig;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        ListaGeneral lg = new ListaGeneral();

        lg.insertar(10, 20);
        lg.insertar(5, 8);
        lg.insertar(200, 4);
        lg.insertar(1, 2);

        System.out.println("1-Muestro la lista completa ");
        lg.imprimir();

        System.out.println("2-Muestro suma de posiciones: " + lg.sumarPosImpares());

        lg.borrarPrimeroYUltimo();
        System.out.print("Despues de borrar primero y ultimo: ");
        lg.imprimir();

        lg.intercambiarPrimeroYUltimo();
        System.out.print("Despues de intercambiar primero y ultimo: ");
        lg.imprimir();

        lg.borrarCoincidentes();
        System.out.print("Despues de borrar coincidentes con el primero: ");
        lg.imprimir();
    }
}
