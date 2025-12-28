public class App {
    public static void main(String[] args) throws Exception {
        String[] colores ={
            "verde", "rojo", "azul", "gris", 
            "naranja", "rosa", "negro", "blanco", 
            "morado"
        };

        System.out.println("Introduzca 8 palabras:");
        
        String[] main = new String[8];

        for(int i = 0; i < main.length; i++){
            main[i] = System.console().readLine();
        }

        System.out.println();
        System.out.println("Array original:");

        int[] indice = new int[8];

        for(int i = 0; i < indice.length; i++){
            indice[i] = i;
            System.out.print(indice[i]+ " ");
        }

        System.out.println();
        for(int i = 0; i < indice.length; i++){
            System.out.print(main[i] + " ");
        }

        System.out.println();
        System.out.println("Array resultante:");

        int contador = 0;
        String[] fin = new String[8];

        for(int i = 0; i < fin.length; i++){
            if (esColor(main[i], colores)) {
                fin[contador] = main[i];
                contador++;
            }
        }

        for(int i = 0; i < fin.length; i++){
            if (!esColor(main[i], colores)) {
                fin[contador] = main[i];
                contador++;
            }
        }

        for(int i = 0; i < fin.length; i++){
            System.out.print(indice[i] + " ");
        }
        System.out.println();

        for(int i = 0; i < fin.length; i++){
            System.out.print(fin[i] + " ");
        }
    }
    
    public static boolean esColor(String palabraUsuario, String[] listaColores){
    for(int i = 0; i < listaColores.length; i++){
        if (listaColores[i].equals(palabraUsuario)) {
            return true;
        }
    }
    return false;
}
}