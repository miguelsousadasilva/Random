public class tester{
    public static void main(String[]args){
        Random ra= new Random(0);
        prueba1();
        prueba2();
        prueba3();
        prueba4(1000000,6,ra);
        prueba5();
    }
    public static void prueba1(){
        Random ra= new Random(0);
        int [] dado = new int [6];
        for(int i =0; i<1000000;i++)
            dado[ra.random(6)]++;
        for(int i =0; i< 6;i++)
            System.out.println("primera prueba cara "+i+" "+dado[i]);

    }
    public static void prueba2(){
        Random ra= new Random(0);
        int [][] dadoCombinaciones = new int [6][6];
        for(int i =0; i<1000000;i++)
            dadoCombinaciones[ra.random(6)][ra.random(6)]++;
        for(int i =0; i< 6;i++)
            for(int j =0; j< 6;j++)
            System.out.println("segunda prueba combinacion"+ i +" "+ j + " "+dadoCombinaciones[i][j]);
        
    }
       public static void prueba3(){
        Random ra= new Random(0);
        int a=0;
        int b=ra.random(6);
        int [][] dadoCombinaciones = new int [6][6];
        for(int i =0; i<1000001;i++){
            a=b;
            b=ra.random(6);
            dadoCombinaciones[a][b]++;
        }
        for(int i =0; i< 6;i++)
            for(int j =0; j< 6;j++)
            System.out.println("segunda prueba combinacion"+ i +" "+ j + " "+dadoCombinaciones[i][j]);
        
    }
    public static int [] prueba4(int tiradas, int caras, Random ra){
        int [] dado = new int [caras];
        for(int i =0; i<tiradas;i++)
            dado[ra.random(caras)]++;
        return dado;
    }

    public static void prueba5(){
        int [] array1 ={100, 100, 100, 100};
        int [] array2 ={110, 90, 110, 90};
        int [] array3 ={150, 50, 150, 50};
        int [] array4 ={1020, 980, 1020, 980};
        int [] array5 ={120, 80, 110, 90, 105, 95};
        int [] array6 ={10, 10, 11};
        System.out.println(chicuadrado(array1));
        System.out.println(chicuadrado(array2));
        System.out.println(chicuadrado(array3));
        System.out.println(chicuadrado(array4));
        System.out.println(chicuadrado(array5));
        System.out.println(chicuadrado(array6));
    }
    public static double chicuadrado(int [] dado){
        double resultado;
        int caras=dado.length;
        int tiradas=0;
        for(int i = 0; i< caras;i++){
            tiradas+=dado[i];
        }
        double acum=0;
        double esperado = (double) tiradas / caras;
        for(int i=0;i<caras;i++){
            resultado=dado[i]-esperado;
            resultado*=resultado;
            acum+=resultado/esperado;
        }
        return acum;
    }
}

