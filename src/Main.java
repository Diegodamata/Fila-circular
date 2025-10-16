//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static int[] vetor = new int[5];
    static int inicio = 0;
    static int fim = 0;
    static int qtd = 0;

    public static void main(String[] args) {

        //Fila circular

        //A fila circular é sempre estatica usando a estrutura de vetor

        enqueue(45);
        enqueue(7);
        enqueue(14);
        enqueue(5);
        enqueue(6);
        enqueue(19);

        for (int i : vetor){
            System.out.print(i + " ");
        }

        System.out.println();
        System.out.println();
        System.out.println("Revovendo o primeiro da fila = 45:");
        dequeue();

        for (int i : vetor){
            System.out.print(i + " ");
        }

        System.out.println();
        System.out.println();
        System.out.println("Revovendo o primeiro da fila = 7:");
        dequeue();

        for (int i : vetor){
            System.out.print(i + " ");
        }

        System.out.println();
        System.out.println();
        System.out.println("Adicionando o 45 na ultima posição:");
        enqueue(45);

        for (int i : vetor){
            System.out.print(i + " ");
        }

        System.out.println();
        System.out.println();
        System.out.println("Adicionando o 7 na ultima posição:");
        enqueue(7);

        for (int i : vetor){
            System.out.print(i + " ");
        }
    }

    //45,7,14,5,6
    //inicio = 0
    //fim = 0;
    //qtd = 0;
    // 0, 1, 2, 3, 4
    public static void enqueue(int valor){ //9
        if (fim == 5){
            fim = 0;
        }
        if (qtd < 5){
            vetor[fim] = valor;
            fim++;
            qtd++;
        }
        else{
            System.out.println("Fila cheia!");
        }
    }

    public static void dequeue(){
        if (inicio == 5){
            inicio = 0;
        }
        if (qtd > 0){
            vetor[inicio] = 0;
            inicio++;
            qtd--;
        }
        else {
            System.out.println("Fila vazia!");
        }
    }
}