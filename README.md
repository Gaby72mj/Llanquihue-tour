                         LlanquihueTourApp
LlanquihueTourApp es un proyecto hecho en Java para la agencia de turismo Llanquihue Tour, ubicada en la Región de Los Lagos.
El programa te deja leer información de los tours y las personas con archivos de texto, almacenar los datos en ArrayList y mostrar los registros disponibles por consola,
también permite filtrar tours según su tipo, buscar tours por nombre y buscar personas según su rol, Además, el sistema incluye
verificaciones básicas, manejo de errores mediante try-catch y detección de registros duplicados mediante el RUT de las personas.

Semana 6 Herencia simple
El objetivo de esta semana es implementar una jerarquía de clases con herencia simple para representar los diferentes servicios turísticos de la agencia,reutilizando atributos comunes 
y sobrescribiendo el metodo toString().

Clases creadas:
ServicioTuristico: clase principal que contiene el nombre y la duración del servicio.
RutaGastronomica: hereda de ServicioTuristico y agrega el número de paradas.
PaseoLacustre: hereda de ServicioTuristico y agrega el tipo de embarcacion.
ExcursionCultural: hereda de ServicioTuristico y agrega el lugar historico.
GestorServicios: permite crear dos objetos de prueba de cada subclase.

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

Primero hay que abrir el proyecto LlanquihueTourApp en IntelliJ IDEA,después, verificar que los archivos tours.txt y personas.txt estén dentro de la carpeta resources,
despues abrir la clase Main.java, que se encuentra en el paquete ui, y ejecutar el método main() usando la opción Run.
Además, el sistema permite detectar RUT duplicados, validar campos vacíos y manejar errores al leer los archivos.

y el programa mostrará:

- Todos los tours disponibles.
- Los tours de tipo gastronómico.
- La búsqueda de un tour por su nombre.
- Todas las personas registradas.
- Las personas filtradas según su rol.
- Dos rutas gastronómicas con su número de paradas. 
- Dos paseos lacustres con su tipo de embarcacion. 
- Dos excursiones culturales con su lugar historico.