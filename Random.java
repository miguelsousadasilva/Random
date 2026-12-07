public class Random{
  private static long constante=0;
  private final static long multiplicador = 25214903917L;
  private final static long incremento=11;
  private long estado;
  
  public Random(){
    estado=estado();
  }
  
  public Random(long semilla){ 
    if(semilla<0||semilla>(power(2,48)-1))
    throw new IllegalArgumentException("Introduce una semilla con valor entre 0 y 2^48-1");
    estado=semilla;
  }
  
  private static long estado(){
    long semilla=System.nanoTime();
    semilla=semilla%power(2,48);
    if(semilla<0)
      semilla+=power(2,48);
    long inicializadorEstado=xor(semilla,constante);
    inicializadorEstado=overflowlessLong(inicializadorEstado,multiplicador,incremento);
    constante=inicializadorEstado;
    return inicializadorEstado;
  }
  
  public int random(int intervalo){
    int resultado=0;
    boolean candidatoValido;
    if(intervalo>0){
      do{
        candidatoValido=false;
        long bitsSuperiores=bits(estado,48,31);
        resultado = (int) (bitsSuperiores % intervalo);
        if(bitsSuperiores<(power(2,31)-power(2,31)%intervalo))
          candidatoValido=true;
        estado=overflowlessLong(estado,multiplicador,incremento);  
      }while(!candidatoValido);
    }else
      throw new IllegalArgumentException("Introduce un intervalo con valor entre 1 y 2^31-1"); 
    return resultado;
  }  
  
  private static long overflowlessLong(long primero, long segundo, long incremento){
    long resultado=(primero*segundo)%power(2,48);
    if(resultado<0)
      resultado=resultado+power(2,48);
    resultado=(resultado+incremento)%power(2,48);
    return resultado;
  }

  private static long bits(long numero, int bitsOriginales, int nuevosBits){
    boolean [] numeroBin=binario(numero);
    boolean [] resultado=binario(0);
    for(int i =(bitsOriginales-nuevosBits);i<bitsOriginales;i++)
      resultado[i-(bitsOriginales-nuevosBits)]=numeroBin[i];
    return decimal(resultado);
  }

  private static long power(int base, int exponente){
    long resultado=1;
    for(int i=1;i<=exponente;i++)
      resultado*=base;
    return resultado;
  }
  
  private static long xor(long primero, long segundo){
    boolean [] n1 = binario(primero);
    boolean [] n2 = binario(segundo);
    boolean [] resultado = binario(0);
    for(int i=0;i<48;i++)
      if(n1[i]!=n2[i])
        resultado[i]=true;
      else
        resultado[i]=false;
    return decimal(resultado);
  }
  
  private static  boolean [] binario(long numero){
    boolean [] resultado = new boolean [48];
    for(int i=0;i<48;i++){
      if(numero%power(2,i+1)!=0){
        resultado[i]=true;
        numero-=(numero%power(2,i+1));
      }else
        resultado[i]=false;
    }
    return resultado;
  }
  
  private static long decimal(boolean [] binario){
    long resultado = 0;
    for(int i=0;i<48;i++){
      if(binario[i])
        resultado+=power(2,i);
    }
    return resultado;
  }
}
