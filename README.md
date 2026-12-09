# Generador de números pseudoaleatorios en Java

Implementación propia de una clase `Random` en Java, sin utilizar librerías de generación de números aleatorios. Utiliza un generador congruencial lineal (LCG) con un estado interno de 48 bits, permite introducir una semilla personalizada y utiliza muestreo por rechazo para evitar el sesgo introducido por el módulo.

El proyecto incluye una segunda clase con pruebas de frecuencias individuales, parejas de números consecutivos y una implementación del cálculo del chi-cuadrado.

## Dificultad percibida

**15/20  ▰▰▰▰▰▰▰▰▰▰▰▰▰▰▰▱▱▱▱▱  profundidad 3/7 · conceptos 12/13**

Puntuación autopercibida de 1 a 20. La asigno yo según mi nivel en el momento de hacer el proyecto, así que no es una medida objetiva: el mismo proyecto me puntuaría distinto en otro momento. Se compone de dos partes:

│ **Profundidad (de 1 a 7):** la extensión del trabajo, es decir, cuánto hay que construir. Todo proyecto tiene algo de extensión, por lo que el mínimo es 1. El 7 es la mayor extensión de trabajo que puedo abarcar en el momento en que lo hago.  
│ **Conceptos (de 0 a 13):** la distancia entre lo que sé y lo que necesito para hacer el proyecto. Valoro el conjunto de conceptos necesarios según lo lejos que están de mi nivel actual. Un concepto que ya domino y sé aplicar al instante cuenta 0. Un concepto que no conozco nunca cuenta 0 y suele partir de 5, aunque sea obvio, porque tengo que alcanzarlo, y la puntuación sube cuanto más lejos está. El 13 representa conceptos que no puedo alcanzar con mi nivel, algo que impediría terminar el proyecto, así que un proyecto terminado nunca llega a esa puntuación.

## Cómo se utiliza

│ Se crea un objeto de la clase `Random`, con una semilla automática o introduciendo una semilla personalizada.  
│ La semilla personalizada debe ser un número entero entre 0 y 2⁴⁸ − 1.  
│ El método `random(intervalo)` devuelve un número entero entre 0 y el intervalo introducido menos uno.  
│ El intervalo debe estar comprendido entre 1 y 2³¹ − 1.  
│ Cada objeto tiene su propio estado interno, que evoluciona con cada generación de números.  
│ Dos objetos creados con la misma semilla personalizada producen la misma secuencia si reciben las mismas peticiones.  
│ Si se introduce una semilla o un intervalo fuera de los límites permitidos, el programa lanza una excepción `IllegalArgumentException`.  
│ Los atributos y métodos auxiliares son privados. El generador se utiliza mediante sus dos constructores y el método público `random`.

## Cómo ejecutarlo

Necesitas un JDK de Java 8 o superior.

El proyecto está dividido en dos archivos:

| Archivo | Función |
|---|---|
| `Random.java` | Clase que contiene el generador de números pseudoaleatorios |
| `tester.java` | Clase que contiene las pruebas del generador y el cálculo del chi-cuadrado |

Para compilar y ejecutar las pruebas desde la terminal:

```text
javac Random.java tester.java
java tester
```

También puedes abrir ambos archivos en Eclipse (u otro IDE) y ejecutar la clase `tester`.

La clase `Random` está pensada para utilizarse desde otros programas y no necesita un método `main` propio.

## Resultados de las pruebas

Todas las pruebas de este apartado se han realizado con la versión definitiva del generador, utilizando un multiplicador de 25214903917, un incremento de 11 y un módulo de 2⁴⁸.

Las pruebas de frecuencias utilizan objetos independientes inicializados con la semilla 0, de modo que sus resultados son reproducibles.

### Primera prueba: frecuencias individuales

Se simula un millón de tiradas de un dado de seis caras, contando cuántas veces aparece cada número.

Resultados reales del programa:

| Cara | Apariciones | Porcentaje |
|---|---:|---:|
| 0 | 167073 | 16,7073 % |
| 1 | 166872 | 16,6872 % |
| 2 | 166254 | 16,6254 % |
| 3 | 166575 | 16,6575 % |
| 4 | 166728 | 16,6728 % |
| 5 | 166498 | 16,6498 % |
| **Total** | **1000000** | **100 %** |

La frecuencia esperada de cada cara es aproximadamente 166666,67, correspondiente a un 16,6667 % de las tiradas.

La mayor desviación respecto a la frecuencia esperada es de aproximadamente 0,0413 puntos porcentuales.

### Segunda prueba: parejas no solapadas

Se generan dos millones de números, agrupándolos de dos en dos para obtener un millón de parejas. Se registra cuántas veces aparece cada una de las 36 combinaciones posibles.

Resultados reales del programa:

| Primero / Segundo | 0 | 1 | 2 | 3 | 4 | 5 |
|---|---:|---:|---:|---:|---:|---:|
| 0 | 27862 | 27812 | 27710 | 27857 | 28010 | 27680 |
| 1 | 27759 | 27675 | 27917 | 27718 | 27724 | 27934 |
| 2 | 27618 | 27713 | 27873 | 27808 | 27653 | 27685 |
| 3 | 27810 | 27379 | 27874 | 27976 | 27727 | 27842 |
| 4 | 27702 | 27694 | 27875 | 28049 | 27722 | 27686 |
| 5 | 27963 | 27978 | 27652 | 27749 | 27628 | 27686 |

Si los números son uniformes e independientes, la probabilidad de cada combinación es de 1/36, aproximadamente un 2,7778 %.

La frecuencia esperada de cada combinación es aproximadamente 27777,78.

│ Total de parejas: 1000000.  
│ Frecuencia mínima: 27379, correspondiente a la pareja (3,1).  
│ Frecuencia máxima: 28049, correspondiente a la pareja (4,3).

### Tercera prueba: parejas solapadas

A diferencia de la prueba anterior, se conserva el último número generado para formar una nueva pareja con el siguiente.

Se generan 1000001 números, obteniendo un total de un millón de parejas consecutivas.

Resultados reales del programa:

| Anterior / Siguiente | 0 | 1 | 2 | 3 | 4 | 5 |
|---|---:|---:|---:|---:|---:|---:|
| 0 | 27836 | 27868 | 27717 | 27826 | 27973 | 27853 |
| 1 | 27889 | 27823 | 27766 | 27718 | 27937 | 27739 |
| 2 | 27759 | 27485 | 27927 | 27743 | 27493 | 27847 |
| 3 | 27786 | 27776 | 27775 | 27938 | 27771 | 27529 |
| 4 | 27935 | 27954 | 27508 | 27749 | 27989 | 27593 |
| 5 | 27867 | 27966 | 27562 | 27601 | 27565 | 27937 |

La frecuencia esperada de cada combinación es aproximadamente 27777,78.

│ Total de parejas: 1000000.  
│ Frecuencia mínima: 27485, correspondiente a la pareja (2,1).  
│ Frecuencia máxima: 27989, correspondiente a la pareja (4,4).

Esta prueba permite observar todas las transiciones entre números consecutivos dentro de la muestra, en lugar de analizar únicamente las parejas formadas de dos en dos.

Las dos pruebas de parejas tienen el mismo número de observaciones, aunque necesitan generar cantidades diferentes de números para obtenerlas.

### Cuarta prueba: frecuencias parametrizadas

El método `prueba4` permite realizar una prueba de frecuencias introduciendo el número de tiradas, el número de caras y el objeto generador que se quiere utilizar.

A diferencia de las tres pruebas anteriores, devuelve un array con las frecuencias obtenidas en lugar de mostrarlas por pantalla.

En la ejecución actual se realizan un millón de tiradas con seis caras y un generador inicializado con la semilla 0. El array devuelto no se muestra ni se analiza posteriormente desde `main`.

Este método está pensado para poder reutilizarse en un futuro evaluador estadístico automatizado.

### Quinta prueba: comprobación del método chi-cuadrado

Para comprobar el funcionamiento del método `chicuadrado`, se utilizan seis arrays de frecuencias cuyos resultados se conocen previamente.

| Frecuencias | Resultado esperado |
|---|---:|
| 100, 100, 100, 100 | 0 |
| 110, 90, 110, 90 | 4 |
| 150, 50, 150, 50 | 100 |
| 1020, 980, 1020, 980 | 1,6 |
| 120, 80, 110, 90, 105, 95 | 10,5 |
| 10, 10, 11 | 0,064516... |

Salida real del programa:

```text
0.0
4.0
100.0
1.6
10.5
0.06451612903225806
```

Los seis resultados coinciden con los esperados. El último permite comprobar que el método también funciona cuando la frecuencia esperada no es un número entero.

Estas pruebas comprueban el cálculo del estadístico, no la calidad de los números generados, ya que utilizan frecuencias introducidas manualmente.

### Análisis de los resultados

A partir de las frecuencias obtenidas en las tres primeras pruebas, se ha calculado adicionalmente el chi-cuadrado para cada distribución.

| Prueba | Observaciones | Categorías | Chi-cuadrado |
|---|---:|---:|---:|
| Frecuencias individuales | 1000000 | 6 | 2,509052 |
| Parejas no solapadas | 1000000 | 36 | 23,479208 |
| Parejas solapadas | 1000000 | 36 | 28,418048 |

Estos valores se han calculado posteriormente con ayuda de IA a partir de los resultados reales del programa. La clase `tester` todavía no realiza automáticamente este análisis sobre las tres pruebas.

Para las dos primeras pruebas se pueden utilizar como referencia los valores críticos de la distribución chi-cuadrado, bajo la hipótesis de que las observaciones son independientes y las categorías equiprobables.

| Prueba | Grados de libertad | Chi-cuadrado | Valor crítico (5 %) | Valor p |
|---|---:|---:|---:|---:|
| Frecuencias individuales | 5 | 2,509052 | 11,070 | 0,7751 |
| Parejas no solapadas | 35 | 23,479208 | 49,802 | 0,9311 |

En ambos casos, el chi-cuadrado obtenido es inferior al valor crítico y el valor p es superior a 0,05. Por tanto, estas pruebas no aportan evidencia suficiente para rechazar la hipótesis planteada.

En la prueba de parejas solapadas no se aplica directamente esta interpretación, ya que las parejas comparten observaciones y no pueden tratarse como muestras independientes.

Los resultados son favorables como primera aproximación al comportamiento estadístico del generador, pero no permiten garantizar su calidad general ni descartar la existencia de otros patrones o dependencias. De hecho, comprobaciones posteriores con intervalos que son potencia de 2 han detectado ciclos cortos que estas pruebas no ven (consultar el apartado de limitaciones).

### Comprobación tras la encapsulación

Después de declarar como privados los atributos y métodos auxiliares de la clase `Random`, se volvieron a ejecutar todas las pruebas.

Los resultados obtenidos fueron exactamente iguales a los anteriores, comprobando que la modificación de los niveles de acceso no había alterado las secuencias generadas en los casos evaluados.

Posteriormente se ajustó el número de iteraciones de la tercera prueba para obtener exactamente un millón de parejas y se corrigió su etiqueta de salida. Los resultados recogidos en este README corresponden a esta última versión.

## Cómo funciona

### Números aleatorios y pseudoaleatorios

Un algoritmo determinista no genera números verdaderamente aleatorios por el simple hecho de realizar operaciones matemáticas. Si parte del mismo estado y realiza las mismas operaciones, obtiene siempre los mismos resultados.

Un generador pseudoaleatorio utiliza un estado inicial, determinado por una semilla, y una serie de operaciones matemáticas que hacen evolucionar ese estado para producir una secuencia de números que intenta comportarse estadísticamente como una secuencia aleatoria.

### El estado interno

Cada objeto de la clase `Random` almacena un estado de 48 bits en una variable de tipo `long`.

El número devuelto por el generador no es el propio estado, sino una transformación de este adaptada al intervalo solicitado. Aunque el usuario solicite números entre 0 y 5, el estado sigue evolucionando dentro de un espacio de 2⁴⁸ valores posibles.

Esto permite conservar un periodo interno mucho mayor que el número de resultados que puede devolver el método.

El estado pertenece al objeto, no a la clase, de modo que generar números con un objeto no modifica el estado de otro.

Además, el atributo que almacena el estado es privado, impidiendo que otras clases lo modifiquen directamente mediante el acceso ordinario a los atributos.

### Generación de la semilla

La clase dispone de dos constructores:

│ **Semilla automática:** obtiene un valor temporal mediante `System.nanoTime()`, conserva sus 48 bits inferiores y realiza una operación XOR con una variable estática compartida entre los objetos. El resultado pasa por la función de transformación del estado y se utiliza como estado inicial del objeto y como nuevo valor de la variable compartida.  
│ **Semilla personalizada:** comprueba que la semilla introducida se encuentra dentro del rango permitido y la almacena directamente como estado inicial, sin depender del tiempo ni de la variable compartida.

`System.nanoTime()` proporciona una referencia temporal expresada en nanosegundos, normalmente con mayor resolución que `System.currentTimeMillis()`. No representa la fecha actual ni garantiza una resolución real de un nanosegundo.

El tiempo se utiliza únicamente durante la inicialización automática del objeto. Una vez creado, los números se generan a partir de la evolución de su estado interno.

La variable compartida permite diferenciar las inicializaciones de objetos que reciben la misma lectura temporal cuando sus valores compartidos son distintos, aunque no garantiza que nunca se produzcan semillas repetidas.

```text
 System.nanoTime()       Variable compartida
         │                       │
         ▼                       │
 Conservar 48 bits               │
         │                       │
         └───────────┬───────────┘
                     ▼
                    XOR
                     │
                     ▼
          Transformación del estado
                     │
          ┌──────────┴───────────┐
          ▼                      ▼
 Estado inicial del      Actualización de la
 nuevo objeto            variable compartida
```

### Conversión entre decimal y binario

Para realizar las operaciones binarias, el generador representa los números mediante arrays de 48 valores booleanos.

El método `binario` convierte un número no negativo de hasta 48 bits en un array en el que cada posición representa una potencia de 2. La posición 0 contiene el bit menos significativo.

Para obtener cada bit se calcula el resto de dividir el número entre la potencia de 2 correspondiente. Si el resto no es cero, se marca esa posición como verdadera y se resta el resto al número antes de continuar.

Por ejemplo, para convertir el número 13:

| Posición | Número restante | Divisor | Resto | Bit |
|---:|---:|---:|---:|---:|
| 0 | 13 | 2 | 1 | 1 |
| 1 | 12 | 4 | 0 | 0 |
| 2 | 12 | 8 | 4 | 1 |
| 3 | 8 | 16 | 8 | 1 |

El método `decimal` realiza el proceso inverso, sumando las potencias de 2 correspondientes a las posiciones cuyo valor es `true`.

```text
Número decimal: 13
Representación binaria: 1101

Posición:    0      1      2      3
Valor:      true   false  true   true
Potencia:    1      2      4      8

Resultado: 1 + 4 + 8 = 13
```

El método `power` calcula las potencias necesarias mediante multiplicaciones sucesivas.

### Operación XOR

XOR compara dos bits y devuelve 1 cuando son diferentes y 0 cuando son iguales.

| Primer bit | Segundo bit | Resultado |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 0 |

El método `xor` convierte los dos números en arrays binarios, compara sus posiciones y convierte el array resultante de nuevo a decimal.

```text
13:   1101
 6:   0110
XOR:  1011 = 11
```

XOR es una operación reversible: si se vuelve a aplicar XOR al resultado utilizando uno de los valores originales, se obtiene el otro.

```text
11:   1011
 6:   0110
XOR:  1101 = 13
```

Se utiliza durante la generación automática de la semilla para combinar el valor temporal con la variable compartida. No genera aleatoriedad por sí mismo ni aumenta necesariamente la entropía de los valores que combina.

### Generador congruencial lineal

El estado evoluciona mediante un generador congruencial lineal, cuya fórmula es:

```text
Nuevo estado = (Estado × Multiplicador + Incremento) mod Módulo
```

Los parámetros elegidos para la versión final son:

| Parámetro | Valor |
|---|---:|
| Valor inicial de la variable compartida | 0 |
| Multiplicador | 25214903917 |
| Incremento | 11 |
| Módulo | 281474976710656 (2⁴⁸) |

El multiplicador y el incremento coinciden con los utilizados por `java.util.Random`, aunque la implementación de este proyecto es distinta.

Ambos se almacenan como atributos privados, estáticos y finales, por lo que son compartidos por todos los objetos de la clase y no pueden reasignarse después de su inicialización.

### Periodo y teorema de Hull-Dobell

El periodo es el número de estados que recorre el generador antes de volver a repetir su ciclo.

Para que un generador congruencial lineal mixto tenga un periodo igual a su módulo, debe cumplir las condiciones del teorema de Hull-Dobell:

│ El incremento y el módulo deben ser coprimos.  
│ Todos los factores primos del módulo deben dividir al multiplicador menos uno.  
│ Si el módulo es divisible entre 4, el multiplicador menos uno también debe serlo.

Como el módulo utilizado es una potencia de 2, estas condiciones se reducen a que el incremento sea impar y que el multiplicador menos uno sea divisible entre 4.

En este caso:

```text
Incremento = 11 (impar)

Multiplicador = 25214903917
Multiplicador - 1 = 25214903916

25214903916 / 4 = 6303725979
```

Las constantes elegidas cumplen ambas condiciones, por lo que el estado interno tiene un periodo teórico de 2⁴⁸, equivalente a 281474976710656 estados.

Esto garantiza que el generador recorre todos los estados antes de repetirlos, independientemente de la semilla inicial, pero no garantiza por sí solo la independencia ni la calidad estadística de los números devueltos.

### Desbordamiento de enteros

La multiplicación del estado por el multiplicador puede superar el valor máximo que admite un `long`.

Java conserva los 64 bits inferiores del resultado cuando se produce un desbordamiento en una operación aritmética ordinaria con enteros.

Como el generador únicamente necesita los 48 bits inferiores, el desbordamiento no impide obtener el resultado matemático correcto del módulo 2⁴⁸.

Un ejemplo utilizando números más pequeños y suponiendo un tipo de dato de 8 bits:

```text
35 × 9 = 315

315 mod 256 = 59

315 mod 16 = 11
 59 mod 16 = 11
```

Aunque el resultado de la multiplicación desborde, los bits inferiores necesarios para obtener el módulo 16 se conservan.

Sin embargo, el operador `%` de Java puede devolver un resto negativo si el número sobre el que se aplica es negativo. Para corregirlo, el método `overflowlessLong` suma el módulo cuando el resto es negativo.

Después añade el incremento y vuelve a aplicar el módulo, manteniendo el estado dentro de los 48 bits permitidos.

### Selección de los bits superiores

Los bits inferiores de un generador congruencial lineal con módulo potencia de 2 tienen patrones más fácilmente detectables. Por ejemplo, con las constantes utilizadas, el bit menos significativo del estado alterna entre 0 y 1.

Para generar los números que devuelve el programa, se utilizan únicamente los 31 bits superiores del estado.

```text
            Estado interno de 48 bits

┌──────────────────────────┬───────────────────┐
│ 31 bits superiores       │ 17 bits inferiores│
└──────────────────────────┴───────────────────┘
             │
             ▼
    Generación del candidato

 Los 48 bits se conservan para la siguiente
 transformación del estado.
```

El método `bits` convierte el estado a binario, selecciona las posiciones correspondientes y devuelve su valor decimal.

Los 17 bits inferiores no se eliminan del estado interno, ya que también intervienen en sus siguientes transformaciones.

Esto reduce el problema, pero no lo elimina por completo. Al calcular el resto del candidato entre el intervalo, el resultado vuelve a depender de los bits más bajos de esos 31 bits, que son los bits 17 y siguientes del estado y también tienen ciclos mucho más cortos que el estado completo: el bit 17 se repite cada 2¹⁸ llamadas. Con intervalos que son potencia de 2, el resultado depende solo de esos bits, y con intervalos pares la paridad del resultado los refleja. Para las potencias de 2, `java.util.Random` evita este caso repartiendo el rango con la parte alta del candidato en lugar de con el resto.

### Sesgo del módulo y muestreo por rechazo

Aplicar directamente un módulo sobre un conjunto de números equiprobables puede hacer que algunos resultados tengan más probabilidades de aparecer que otros.

Por ejemplo, si disponemos de 16 números posibles y queremos generar un número entre 0 y 5:

```text
Candidatos: 0  1  2  3  4  5
            6  7  8  9 10 11
           12 13 14 15

Resultados al aplicar módulo 6:

            0  1  2  3  4  5
            0  1  2  3  4  5
            0  1  2  3
```

Los números del 0 al 3 aparecen tres veces, mientras que el 4 y el 5 solo aparecen dos.

Para evitar este sesgo, se descartan los candidatos que pertenecen al último grupo incompleto. En el ejemplo se descartarían los números del 12 al 15.

```text
Candidatos aceptados: 0 a 11
Candidatos rechazados: 12 a 15

Resultados aceptados al aplicar módulo 6:

0  1  2  3  4  5
0  1  2  3  4  5
```

El límite de aceptación se calcula restando al número total de candidatos el resto de dividirlo entre el intervalo solicitado.

El generador dispone de 2³¹ candidatos posibles. Si el candidato supera o iguala el límite de aceptación, el estado evoluciona y se genera otro candidato.

Por ejemplo, para un intervalo de seis números:

```text
Número de candidatos: 2147483648
Resto al dividir entre 6: 2

Límite de aceptación: 2147483646

Candidatos aceptados:
0 a 2147483645

Candidatos rechazados:
2147483646 y 2147483647
```

Los candidatos rechazados no se eliminan del ciclo del estado interno, simplemente no se devuelven al usuario.

Este procedimiento evita el desequilibrio introducido por el módulo al hacer que todos los resultados tengan el mismo número de candidatos aceptables. No elimina otros posibles defectos estadísticos del generador.

### Proceso completo de generación

```text
       ┌─────────────────────────┐
       │ Estado interno: 48 bits │◄──────────┐
       └────────────┬────────────┘           │
                    │                        │
                    ▼                        │
       ┌─────────────────────────┐           │
       │ Extraer los 31 bits     │           │
       │ superiores              │           │
       └────────────┬────────────┘           │
                    │                        │
                    ▼                        │
       ┌─────────────────────────┐           │
       │ Calcular resultado      │           │
       │ y comprobar candidato   │           │
       └────────────┬────────────┘           │
                    │                        │
                    ▼                        │
       ┌─────────────────────────┐           │
       │ Transformar el estado   │           │
       │ interno de 48 bits      │           │
       └────────────┬────────────┘           │
                    │                        │
                    ▼                        │
           ¿Candidato válido?                │
              │           │                  │
             SÍ           NO─────────────────┘
              │
              ▼
           Devolver
           resultado
```

En esta implementación se extrae el candidato del estado actual y después se transforma el estado, tanto si el candidato es aceptado como si es rechazado.

### Encapsulación del generador

La clase diferencia entre las funcionalidades que necesita utilizar un programa externo y aquellas que únicamente intervienen en el funcionamiento interno del generador.

```text
┌──────────────────────────────────────────┐
│              CLASE RANDOM                │
│                                          │
│  INTERFAZ PÚBLICA                        │
│                                          │
│  Random()                                │
│  Random(long semilla)                    │
│  random(int intervalo)                   │
│                  │                       │
│                  ▼                       │
│  ┌────────────────────────────────────┐  │
│  │ IMPLEMENTACIÓN PRIVADA             │  │
│  │                                    │  │
│  │ Atributos:                         │  │
│  │ estado, constante, multiplicador,  │  │
│  │ incremento                         │  │
│  │                                    │  │
│  │ Métodos auxiliares:                │  │
│  │ estado, overflowlessLong, bits,    │  │
│  │ power, xor, binario, decimal       │  │
│  └────────────────────────────────────┘  │
└──────────────────────────────────────────┘
```

Todos los atributos y métodos auxiliares se declaran mediante `private`.

Los constructores controlan la inicialización del estado y el método `random` controla su evolución. De esta manera, otras clases no pueden modificar directamente el estado ni utilizar los métodos auxiliares introduciendo parámetros que no están contemplados por el funcionamiento del generador.

Esta separación también permite modificar posteriormente la implementación interna sin necesidad de cambiar la forma en la que otros programas utilizan la clase, siempre que se mantenga su interfaz pública y el comportamiento esperado.

### Pruebas de frecuencias

La clase `tester` contiene diferentes pruebas destinadas a estudiar el comportamiento del generador.

│ **Frecuencias individuales:** cuenta cuántas veces aparece cada número.  
│ **Parejas no solapadas:** agrupa los números generados de dos en dos y registra cada combinación en una matriz.  
│ **Parejas solapadas:** conserva el último número generado para formar una nueva pareja con el siguiente.  
│ **Frecuencias parametrizadas:** permite introducir el número de tiradas, el intervalo y el objeto generador, devolviendo un array con las frecuencias obtenidas.

La diferencia entre las dos pruebas de parejas se puede observar con la siguiente secuencia:

```text
Secuencia: 2 4 1 3 0 5

Parejas no solapadas:
(2,4) (1,3) (0,5)

Parejas solapadas:
(2,4) (4,1) (1,3) (3,0) (0,5)
```

Para obtener un millón de parejas no solapadas se necesitan dos millones de números. Para obtener un millón de parejas solapadas solo se necesitan 1000001 números, ya que cada pareja reutiliza el último número de la anterior.

Las frecuencias individuales permiten detectar desequilibrios en la distribución, mientras que las parejas permiten estudiar posibles dependencias entre números consecutivos.

Una distribución uniforme no implica necesariamente que los números sean independientes. Una secuencia que repita continuamente los números del 0 al 5 tendría unas frecuencias perfectamente equilibradas, pero sería completamente predecible.

### Chi-cuadrado

El chi-cuadrado permite medir la diferencia entre las frecuencias observadas y las esperadas.

Para cada categoría se calcula la diferencia entre ambas frecuencias, se eleva al cuadrado y se divide entre la frecuencia esperada. Finalmente, se suman los resultados de todas las categorías.

```text
Chi-cuadrado = Σ (Observado − Esperado)² / Esperado
```

Elevar las diferencias al cuadrado evita que las desviaciones positivas y negativas se cancelen. Dividir entre la frecuencia esperada permite ajustar la importancia de las desviaciones a la magnitud de las frecuencias.

Por ejemplo, en 600 tiradas de un dado de seis caras:

| Cara | Observado | Esperado | Diferencia² | Contribución |
|---|---:|---:|---:|---:|
| 0 | 120 | 100 | 400 | 4 |
| 1 | 80 | 100 | 400 | 4 |
| 2 | 110 | 100 | 100 | 1 |
| 3 | 90 | 100 | 100 | 1 |
| 4 | 105 | 100 | 25 | 0,25 |
| 5 | 95 | 100 | 25 | 0,25 |

El chi-cuadrado total es 10,5.

El método `chicuadrado` recibe únicamente un array de frecuencias, obtiene el número total de observaciones y categorías, calcula la frecuencia esperada suponiendo equiprobabilidad y devuelve el estadístico sin modificar el array original.

Un resultado de cero significa que todas las frecuencias coinciden exactamente con las esperadas, pero no implica necesariamente que el generador tenga una buena calidad estadística.

Para interpretar el estadístico es necesario tener en cuenta los grados de libertad. En una prueba de frecuencias con probabilidades previamente definidas, estos corresponden al número de categorías menos uno, ya que la última frecuencia queda determinada por las demás y por el total de observaciones.

Queda pendiente incorporar esta interpretación al evaluador mediante valores críticos y valores p.

## Estructura del código

### Random.java

#### Atributos

| Atributo | Modificadores | Qué hace |
|---|---|---|
| `constante` | `private static` | Almacena el valor compartido utilizado para inicializar semillas automáticas |
| `multiplicador` | `private static final` | Multiplicador del generador congruencial lineal |
| `incremento` | `private static final` | Incremento del generador congruencial lineal |
| `estado` | `private` | Almacena el estado interno de 48 bits de cada objeto |

#### Constructores y métodos

| Constructor o método | Acceso | Qué hace |
|---|---|---|
| `Random()` | Público | Inicializa el objeto con una semilla automática |
| `Random(long semilla)` | Público | Inicializa el objeto con una semilla personalizada |
| `random` | Público | Devuelve un número pseudoaleatorio dentro del intervalo solicitado |
| `estado` | Privado | Genera el estado inicial automático y actualiza la variable compartida |
| `overflowlessLong` | Privado | Transforma el estado y corrige los restos negativos |
| `bits` | Privado | Extrae una cantidad de bits superiores de un número |
| `power` | Privado | Calcula una potencia entera mediante multiplicaciones |
| `xor` | Privado | Realiza una operación XOR entre dos números |
| `binario` | Privado | Convierte un número decimal en un array binario |
| `decimal` | Privado | Convierte un array binario en un número decimal |

Todos los métodos auxiliares son estáticos, ya que no necesitan acceder directamente al estado de un objeto concreto. El método `random`, en cambio, es un método de instancia porque trabaja con el estado del objeto desde el que se realiza la llamada.

La interfaz pública de la clase está formada por los dos constructores y el método `random`.

### tester.java

| Método | Qué hace |
|---|---|
| `main` | Ejecuta las cinco pruebas |
| `prueba1` | Comprueba las frecuencias individuales de un millón de tiradas |
| `prueba2` | Comprueba las frecuencias de un millón de parejas no solapadas |
| `prueba3` | Comprueba las frecuencias de un millón de parejas solapadas |
| `prueba4` | Genera y devuelve frecuencias con parámetros personalizados |
| `prueba5` | Comprueba el funcionamiento del método chi-cuadrado con datos conocidos |
| `chicuadrado` | Calcula el estadístico chi-cuadrado de un array de frecuencias suponiendo equiprobabilidad |

La clase `Random` no realiza operaciones de entrada o salida por terminal. La clase `tester` se encarga de utilizar el generador, realizar las pruebas y mostrar sus resultados.

Las tres primeras pruebas muestran las frecuencias obtenidas, identificando cada prueba mediante su correspondiente etiqueta de salida. La quinta muestra los resultados del cálculo del chi-cuadrado.

Los métodos `prueba4` y `chicuadrado` devuelven sus resultados sin escribir por pantalla, lo que permite reutilizarlos para desarrollar un evaluador automático.

## Limitaciones y próximos pasos

### Generador

│ Con intervalos que son potencia de 2 (2, 4, 8, 16...), el resultado depende solo de los bits más bajos de los 31 seleccionados y la secuencia se repite mucho antes que el ciclo del estado: cada 262 144 llamadas con `random(2)`, cada 524 288 con `random(4)`, cada 1 048 576 con `random(8)` y cada 2 097 152 con `random(16)`. Con intervalos pares, la paridad del resultado también se repite cada 262 144 llamadas.  
│ El primer valor devuelto se calcula directamente a partir del estado inicial, sin mezclar antes la semilla ni avanzar el estado. Con cualquier semilla personalizada menor que 2¹⁷ (131 072), el primer valor es siempre 0, sea cual sea el intervalo.  
│ Las constantes definitivas se han elegido tomando como referencia las utilizadas por Java, no mediante una búsqueda experimental propia.  
│ Las conversiones binarias mediante arrays y el cálculo repetido de potencias son menos eficientes que utilizar los operadores binarios de Java.  
│ El método `random` vuelve a calcular el límite de aceptación cada vez que se genera un candidato, aunque este límite no cambia durante la petición.  
│ La generación automática de semillas no garantiza que dos objetos tengan siempre estados iniciales distintos.  
│ La clase no está preparada para el acceso simultáneo desde varios hilos.  
│ No es un generador criptográficamente seguro y no debe utilizarse para generar claves de cifrado, contraseñas, tokens de seguridad ni otros valores que deban ser impredecibles.

### Evaluador estadístico

│ Las pruebas de frecuencias individuales y de parejas se han realizado con las constantes definitivas, pero no son suficientes para garantizar la calidad estadística del generador.  
│ Los resultados de `prueba4` no se utilizan posteriormente desde `main`.  
│ Falta conectar las pruebas de frecuencias con el método `chicuadrado` para realizar el análisis automáticamente.  
│ Falta incorporar los grados de libertad, los valores críticos y el valor p para interpretar los resultados del chi-cuadrado desde el propio programa.  
│ Las parejas solapadas comparten observaciones, por lo que requieren un tratamiento estadístico distinto al de una prueba con observaciones independientes.  
│ Se podrían parametrizar las pruebas de parejas, del mismo modo que se ha hecho con las frecuencias individuales.  
│ Se podrían realizar pruebas de autocorrelación y estudiar dependencias entre números separados por distintas distancias dentro de la secuencia.  
│ Se podrían repetir las pruebas utilizando distintas semillas, intervalos y tamaños de muestra.  
│ Se podría automatizar la evaluación y búsqueda de multiplicadores e incrementos que cumplan las condiciones del teorema de Hull-Dobell.  
│ El multiplicador y el incremento son atributos privados, estáticos y finales. Para poder evaluar distintas configuraciones desde un mismo programa habría que adaptar la arquitectura del generador.  
│ Las pruebas actuales (un dado de seis caras y parejas de números) no detectan los ciclos cortos de los intervalos que son potencia de 2. Sí los detectan comparar `random(2)` con lo que se obtiene 262 144 llamadas después, o analizar grupos de varios valores con categorías potencia de 2, como grupos de 8 valores con 4 categorías.  
│ Falta comparar la calidad estadística y el rendimiento con `java.util.Random`. En una comprobación realizada con ayuda de IA sobre este código, con las mismas constantes que Java y la semilla ajustada, la secuencia para intervalos que no son potencia de 2 coincidió con la de `java.util.Random` desplazada un paso. Falta incorporar esa comprobación al proyecto.  
│ El método `chicuadrado` no valida arrays vacíos, frecuencias negativas, ausencia de observaciones ni posibles desbordamientos al sumar las frecuencias.  
│ Faltan pruebas automáticas de reproducibilidad, independencia del estado de los objetos, validación de parámetros y casos límite.

## Conceptos, recursos y aprendizajes incorporados

Este apartado recoge tanto recursos de Java que ya conocía pero no he puesto en práctica en proyectos anteriores como nuevos conocimientos adquiridos durante su desarrollo. En los siguientes proyectos incluiré únicamente aquellos conceptos que no haya aplicado anteriormente.

### Recursos de Java

│ **`System.nanoTime()`**: obtención de una referencia temporal de alta resolución para la inicialización automática de semillas.  
│ **`IllegalArgumentException`**: excepción utilizada para indicar que los argumentos recibidos por un método o constructor no son válidos.

### Fundamentos de Java y programación orientada a objetos

│ **Definición de clases propias con estado interno**: creación de una clase cuyos objetos almacenan y modifican sus propios atributos durante su existencia.  
│ **Constructores**: inicialización de los atributos de un objeto en el momento de su creación.  
│ **Sobrecarga de constructores**: diferentes formas de inicializar un objeto dependiendo de los argumentos recibidos.  
│ **Atributos de instancia**: almacenamiento de un estado independiente para cada objeto.  
│ **Atributos estáticos**: almacenamiento de información compartida entre todos los objetos de una clase.  
│ **`final` y `static final`**: declaración de atributos primitivos que no pueden reasignarse y constantes compartidas.  
│ **Métodos de instancia y acceso a atributos**: diferenciación entre métodos que trabajan sobre un objeto concreto y métodos estáticos que no disponen de una instancia implícita.  
│ **Modificadores de acceso**: comprensión de las diferencias entre el acceso público, privado y de paquete, y aplicación de `private` para restringir la visibilidad de los elementos internos de una clase.  
│ **Encapsulación**: protección del estado interno y de los métodos auxiliares del generador, exponiendo únicamente las funcionalidades necesarias para su utilización desde otras clases.  
│ **Interfaz pública de una clase**: definición de los constructores y métodos accesibles desde otros programas, independientemente de los detalles de su implementación interna.  
│ **Tipo `long`**: almacenamiento y manipulación de enteros de 64 bits.  
│ **Tipo `double`**: utilización de números en coma flotante de doble precisión para realizar cálculos estadísticos.  
│ **Literales de tipo `long` (`L`)**: representación explícita de constantes enteras que superan el rango de un `int`.  
│ **Conversión explícita de tipos (casting)**: conversión entre `long`, `int` y `double`, teniendo en cuenta sus límites y la precisión de las operaciones.  
│ **Desbordamiento de enteros (overflow)**: comportamiento de las operaciones aritméticas cuando su resultado supera el rango representable del tipo de dato.  
│ **`throw`**: lanzamiento explícito de excepciones desde métodos y constructores.  
│ **División entera y división en coma flotante**: influencia del tipo de los operandos sobre la precisión del resultado.

### Matemáticas y fundamentos de computación

│ **Sistema binario**: representación de números mediante bits y potencias de 2.  
│ **Operación XOR**: comparación de bits y combinación reversible de valores.  
│ **Complemento a dos**: representación de enteros con signo y su relación con el desbordamiento.  
│ **Aritmética modular**: comportamiento cíclico de las operaciones matemáticas y reducción de valores a un intervalo determinado.  
│ **Máximo común divisor y números coprimos**: relación entre las constantes de una transformación modular y los estados que puede recorrer.  
│ **Generadores congruenciales lineales (LCG)**: evolución determinista de un estado mediante multiplicaciones, incrementos y operaciones modulares.  
│ **Teorema de Hull-Dobell**: condiciones matemáticas necesarias y suficientes para conseguir un periodo completo en un generador congruencial lineal mixto.  
│ **Aleatoriedad y pseudoaleatoriedad**: diferenciación entre fuentes aleatorias y secuencias generadas mediante algoritmos deterministas.  
│ **Semilla y entropía**: comprensión de la incertidumbre del estado inicial y su diferencia respecto a la calidad estadística de los números generados.  
│ **Periodo de un generador**: número de estados recorridos antes de repetir el ciclo.  
│ **Significancia de los bits**: diferenciación entre bits superiores e inferiores y estudio de sus patrones dentro de un generador congruencial lineal.  
│ **Sesgo del módulo**: desequilibrio producido cuando el número de candidatos equiprobables no es divisible entre el número de resultados posibles.  
│ **Uniformidad e independencia estadística**: diferenciación entre una distribución equilibrada y la ausencia de dependencias entre observaciones.  
│ **Chi-cuadrado de Pearson**: medida de la desviación entre las frecuencias observadas y las esperadas.  
│ **Grados de libertad**: introducción a su relación con el número de categorías y la interpretación del estadístico chi-cuadrado.

### Algoritmos y técnicas de programación

│ **Separación entre estado interno y resultado**: conservación de un espacio de estados independiente del intervalo de números solicitado.  
│ **Conversión decimal-binario mediante restos y potencias**: descomposición de un número en sus componentes binarios.  
│ **Conversión binario-decimal mediante pesos posicionales**: reconstrucción de un número a partir de las potencias de 2 correspondientes a sus bits activos.  
│ **Implementación manual de operaciones binarias**: representación y comparación de bits mediante arrays booleanos y operaciones aritméticas.  
│ **Normalización de restos negativos**: transformación del resto de una división en su representante modular no negativo.  
│ **Aprovechamiento del desbordamiento en operaciones modulares**: conservación de los bits inferiores necesarios para calcular un módulo que es potencia de 2.  
│ **Extracción de bits**: selección de una parte de la representación binaria de un número sin modificar el estado original.  
│ **Muestreo por rechazo**: descarte de candidatos para evitar el sesgo introducido por la reducción modular.  
│ **Generación determinista reproducible**: utilización de semillas personalizadas para obtener las mismas secuencias bajo las mismas condiciones.  
│ **Análisis de frecuencias**: estudio de la distribución de los resultados producidos por un generador.  
│ **Análisis de parejas no solapadas**: estudio de combinaciones de números agrupados de dos en dos.  
│ **Análisis de parejas solapadas**: reutilización del último número generado para estudiar las relaciones entre observaciones consecutivas.  
│ **Pruebas con resultados conocidos**: comprobación de una función matemática mediante entradas cuyo resultado se conoce previamente.

### Decisiones de implementación

#### Planteamiento inicial del generador

Al principio pensaba utilizar el tiempo actual y modificar su valor invirtiendo sus cifras, intercambiando partes del número o combinándolo con el estado anterior. Incluso llegué a plantearme introducir retrasos entre las generaciones para que fuera más difícil predecir el resultado.

Una vez comprendí cómo funciona un generador de números pseudoaleatorios, me di cuenta de que no tenía sentido manipular tanto el tiempo. Lo importante era cómo cambiaba el estado y cómo podía adaptar su valor al intervalo que quería obtener. Por ello acabé utilizando el tiempo únicamente para generar la semilla inicial.

#### Implementación manual de las operaciones binarias

La primera solución que se me ocurrió para trabajar con binarios fue utilizar arrays de booleanos. Desconocía que Java tuviera operadores para realizar estas operaciones directamente, por lo que desarrollé mis propios métodos para convertir números, realizar XOR y extraer bits.

Con las potencias me pasó algo parecido, pensaba que necesitaba importar `Math` para calcularlas y decidí crear mi propio método. Ahora sé que no era necesario y que probablemente sería más eficiente utilizar los operadores binarios de Java para las operaciones que necesita el generador.

#### Estado interno y atributos estáticos

En las primeras versiones inicializaba el estado cada vez que llamaba a `random` y posteriormente pasé a almacenarlo en un atributo estático. El problema de esta última solución era que todos los objetos compartirían el mismo estado.

Tuve que comprender mejor el funcionamiento de `static` para diferenciar los valores que quería compartir entre todos los objetos de aquellos que debían ser propios de cada uno. Finalmente mantuve como estático el valor que utilizo junto al tiempo para generar las semillas automáticas, pero no el estado de cada generador.

#### Constructores y semillas personalizadas

Quería que mi clase permitiera tanto generar una semilla automáticamente como introducir una propia. No conocía los constructores y al principio no entendía cómo podía hacer que la clase inicializara sus atributos de distinta forma dependiendo de los valores que recibiera.

La sobrecarga de constructores me permitió diferenciar ambos casos. Si introduzco una semilla, no utilizo el tiempo ni el valor compartido, ya que quiero poder reproducir la misma secuencia en distintas ejecuciones.

#### Elección del multiplicador y el incremento

Empecé utilizando un multiplicador de 5 y un incremento de 1. Aunque cumplían las condiciones del teorema de Hull-Dobell, con semillas pequeñas el estado tardaba varias generaciones en modificar sus bits superiores, por lo que cambié el multiplicador a 40001.

Mi intención era desarrollar un evaluador que me permitiera probar distintas combinaciones y encontrar mis propias constantes. Considero que puede ser una continuación interesante, pero no es algo que necesite para cumplir el objetivo original del proyecto. Finalmente he utilizado el multiplicador y el incremento de `java.util.Random` y he repetido las pruebas con estos valores.

#### Separación de las pruebas estadísticas

En la primera versión de `chicuadrado` generaba los números dentro del propio método y utilizaba un número fijo de tiradas y caras. Decidí separar ambas tareas para poder calcular el chi-cuadrado de cualquier array de frecuencias, independientemente de cómo lo haya obtenido.

Esto también me permitió comprobar el método utilizando arrays cuyos resultados conocía de antemano. En las pruebas de parejas decidí utilizar un millón de observaciones tanto para las solapadas como para las no solapadas.

#### Encapsulación del generador

Al terminar el generador me planteé qué métodos necesitaba realmente utilizar desde otras clases. Desconocía que quitar `public` permitiera seguir accediendo a ellos desde el mismo paquete y que tuviera que utilizar `private` para restringir su acceso.

Decidí hacer privados todos los atributos y métodos auxiliares, dejando públicos únicamente los constructores y `random`. Volví a ejecutar las pruebas después de este cambio y obtuve los mismos resultados.

### Dificultades y reflexión personal

La mayor dificultad de este proyecto fue comprender el funcionamiento general de un generador de números pseudoaleatorios.

Conceptos como XOR, la aritmética modular, los números coprimos o el desbordamiento de enteros eran conceptos que ya conocía o que no me costó demasiado comprender. Sin embargo, me costó más entender cómo se relacionaban entre sí para formar un generador.

El punto más importante fue comprender que la generación de números se basa en un estado que evoluciona mediante una transformación matemática independiente del intervalo solicitado y que el número aleatorio es el resultado de adaptar ese estado al rango que se quiere obtener. También tuve que comprender qué papel desempeña el tiempo como semilla y por qué no es necesario utilizarlo en cada generación.

Otra de las dificultades fue afrontar conceptos de programación orientada a objetos que todavía no conocía, especialmente los constructores y la forma en la que una clase puede inicializar sus objetos de distintas maneras dependiendo de los valores que recibe.

Gracias a este proyecto he comprendido mejor el significado de `static` en los métodos y atributos, el uso de `final`, los constructores y la creación de objetos a partir de una clase propia. También he aprendido a utilizar los modificadores de acceso para encapsular el funcionamiento interno de una clase.

A su vez, poner en práctica estos conceptos me ha permitido darme cuenta de cuánto me queda todavía por comprender de la programación orientada a objetos.

Respecto al evaluador estadístico, considero que es una posible continuación interesante del proyecto, especialmente para estudiar qué constantes producen secuencias de mayor calidad. Sin embargo, no lo considero imprescindible respecto al objetivo original, que era crear mi propia clase `Random` y comprender su funcionamiento.

Por ello he decidido dar por terminado el proyecto en este punto y dejar el desarrollo completo del evaluador como una ampliación futura.

### Metodología de aprendizaje y uso de IA

Utilizo IA generativa como herramienta de aprendizaje y orientación durante el desarrollo de este proyecto.

Su función consiste en proporcionarme los requisitos del programa y explicarme los conceptos teóricos necesarios para que posteriormente pueda aplicarlos por mi cuenta.

Tiene expresamente prohibido proporcionarme código, soluciones de implementación o correcciones directas.

Cuando me encuentro atascado en una fase avanzada del proyecto, le proporciono mi código para que me ayude a comprender los conceptos relacionados con los errores que estoy cometiendo. En el caso de errores más sencillos, como el uso de una variable incorrecta, únicamente debe señalar el fallo sin explicarme cómo corregirlo.

En este proyecto, una parte importante del proceso de aprendizaje ha consistido en comprender los fundamentos matemáticos y computacionales del generador antes de trasladarlos a Java.

El objetivo de esta metodología es desarrollar mi autonomía, razonamiento lógico y capacidad de resolución de problemas, utilizando IA como herramienta educativa y no como sustituto de la programación.

**Sobre la redacción de este README.** Las explicaciones técnicas del código se basan en el propio código del proyecto, y para redactarlas se ha utilizado IA, que elaboró el borrador inicial a partir de mi código y de las conversaciones mantenidas durante su desarrollo. Las aportaciones personales, como las decisiones de implementación, las dificultades y las reflexiones, son mías y nacen de mi experiencia durante el desarrollo. Los cálculos estadísticos adicionales incluidos en el análisis de los resultados se han realizado con ayuda de IA a partir de las frecuencias obtenidas por mi programa.

**Modelos utilizado:** Claude (Sonnet 5.5) y ChatGPT (GPT-6.2 y GPT-6).

## Autor

Código original del autor.

Miguel Sousa Da Silva, estudiante de 1º de DAM a fecha de publicación. 07/12/2026. GitHub: [miguelsousadasilva](https://github.com/miguelsousadasilva)
