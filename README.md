                         LlanquihueTourApp
LlanquihueTourApp es un proyecto hecho en Java para la agencia de turismo Llanquihue Tour, ubicada en la Región de Los Lagos.
El programa te deja leer información de los tours y las personas con archivos de texto, almacenar los datos en ArrayList y mostrar los registros disponibles por consola,
también permite filtrar tours según su tipo, buscar tours por nombre y buscar personas según su rol, Además, el sistema incluye
verificaciones básicas, manejo de errores mediante try-catch y detección de registros duplicados mediante el RUT de las personas.

Semana 7 Polimorfismo y colecciones genericas
El objetivo de esta semana es aplicar polimorfismo utilizando la jerarquia de clases desarrollada en la semana pasada,
Se agrego el metodo mostrarInformacion() en la clase ServicioTuristico y se sobrescribio en las tres subclases utilizando @Override,
tambien se modifico la clase GestorServicios para almacenar los seis servicios turisticos en una coleccion List<ServicioTuristico> utilizando ArrayList.
Desde la clase Main se recorre la coleccion mediante un bucle for-each y se llama al metodo mostrarInformacion(), mostrando
la informacion correspondiente a cada tipo de servicio.

La estructura del proyecto

LlanquihueTourApp/
|---Resources
|       |--- personas.txt
|       |--- tours.txt
|---src/
|     |---data/
|     |     |---GestorDatos.java
|     |     |---GestorServicios.java
|     |---model/
|     |     |---Persona.java
|     |     |---Tour.java
|     |     |---ServicioTuristico.java
|     |     |---RutaGastronomica.java
|     |     |---PaseoLacustre.java
|     |     |---ExcursionCultural.java
|     |---ui/
|     |    |---Main.java
|
|_____ README.md



Instruciones
Para compilar y ejecutar el proyecto se necesita Java JDK 21 e IntelliJ IDEA.
Primero hay que abrir el proyecto LlanquihueTourApp en IntelliJ IDEA,
verificar que los archivos tours.txt y personas.txt esten dentro de la carpeta de recursos y configurar el JDK 21.
Despues compilar el proyecto utilizando la opcion Build > Build Project,
abrir la clase Main.java que se encuentra en el paquete ui y ejecutar el metodo main() usando la opcion Run.
ademas,el sistema permite detectar RUT duplicados,validar campos vacios y manejar errores al leer los archivos.

y el programa mostrará:

- Todos los tours disponibles.
- Los tours de tipo gastronómico.
- La búsqueda de un tour por su nombre.
- Todas las personas registradas.
- Las personas filtradas según su rol.
- Dos rutas gastronómicas con su número de paradas. 
- Dos paseos lacustres con su tipo de embarcacion. 
- Dos excursiones culturales con su lugar historico.