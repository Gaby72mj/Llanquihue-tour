                         LlanquihueTourApp
LlanquihueTourApp es un proyecto hecho en Java para la agencia de turismo Llanquihue Tour, ubicada en la Región de Los Lagos.
El programa te deja leer información de los tours y las personas con archivos de texto, almacenar los datos en ArrayList y mostrar los registros disponibles por consola,
también permite filtrar tours según su tipo, buscar tours por nombre y buscar personas según su rol, Además, el sistema incluye
verificaciones básicas, manejo de errores mediante try-catch y detección de registros duplicados mediante el RUT de las personas.

Semana 8 Integrando interfaces, polimorfismo y estructuras dinámicas
El objetivo de esta semana es ampliar el sistema utilizando interfaces,herencia, 
polimorfismo y colecciones dinámicas.Se creo el interfaz Registrable, que declara el metodo mostrarResumen(), y se 
implementó en las clases GuiaTuristico,Vehiculo y ColaboradorExterno.Las clases GuiaTuristico y ColaboradorExterno
tambien heredan de la clase Persona, reutilizando sus atributos y métodos,Se creo la clase GestorEntidades
para almacenar los distintos objetos en una colección ArrayList<Registrable>, recorrer los registros mediante
un bucle for-each e identificar los tipos de objetos utilizando instanceof, ademas, se creo una interfaz gráfica
utilizando JOptionPane para registrar y visualizar las distintas entidades de la agencia.


La estructura del proyecto

LlanquihueTourApp/
|---Resources
|       |--- personas.txt
|       |--- tours.txt
|---src/
|     |---data/
|     |     |---GestorDatos.java
|     |     |---GestorServicios.java
|     |     |---GestorEntidades.java
|     |---model/
|     |     |---Persona.java
|     |     |---Tour.java
|     |     |---ServicioTuristico.java
|     |     |---RutaGastronomica.java
|     |     |---PaseoLacustre.java
|     |     |---ExcursionCultural.java
|     |     |---Registrable.java
|     |     |---GuiaTuristico.java
|     |     |---Vehiculo.java
|     |     |---ColaboradorExterno.java
|     |---ui/
|     |    |---Main.java
|     |    |---MenuEntidades.java
|
|_____ README.md


Clases e interfaces utilizadas:

- Registrable: interfaz que declara el método mostrarResumen().
- GuiaTuristico: hereda de Persona e implementa Registrable.
- Vehiculo: implementa Registrable y almacena la patente, el tipo y la capacidad.
- ColaboradorExterno: hereda de Persona e implementa Registrable.
- GestorEntidades: administra la colección de objetos y utiliza instanceof.
- MenuEntidades: permite registrar y visualizar las entidades mediante JOptionPane.

Después se abrira una interfaz grafica que permite:

- Registrar guias turísticos.
- Registrar vehículos.
- Registrar colaboradores externos.
- Mostrar todas las entidades registradas.
- Validar campos vacíos.
- Validar la capacidad de los vehículos.
- Salir del programa.
Los nuevos registros se almacenan temporalmente en memoria durante la ejecución del programa.

Instrucciones : Para compilar y ejecutar el proyecto se necesita Java JDK 21 e IntelliJ IDEA.
El programa mostrará los tours, personas y servicios turísticos por consola. Después se abrirá el menú gráfico para registrar y visualizar las entidades de la agencia.

1. Abrir el proyecto LlanquihueTourApp en IntelliJ IDEA.
2. Verificar que los archivos tours.txt y personas.txt estén dentro de la carpeta resources.
3. Configurar el JDK 21.
4. Compilar el proyecto utilizando la opción Build > Build Project.
5. Abrir la clase Main.java dentro del paquete ui.
6. Ejecutar el metodo main() utilizando la opción Run.

