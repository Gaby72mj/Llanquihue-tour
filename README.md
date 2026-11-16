                         LlanquihueTourApp

LlanquihueTourApp es un proyecto desarrollado en Java para la agencia de turismo Llanquihue Tour,en la región de Los Lagos.

El programa permite leer información de tours de un archivo de texto,
almacenar los datos en un ArrayList y mostrar los tours disponibles.
También permite filtrar los tours según su tipo.

La estructura del proyecto

LlanquihueTourApp/
|---Resources
|       |--- tours.txt
|---src/
|     |---data/
|     |     |---GestorDatos.java
|     |---model/
|     |     |---Tour.java
|     |---ui/
|     |    |---Main.java
|
|_____ README.md



Instruciones

Primero hay que abrir el proyecto LlanquihueTourApp en IntelliJ IDEA, despues hay que 
verificar que el archivo tours.txt esté dentro de la carpeta de resources, luego hay que 
abrir la clase Main.java que se encuentra en el paquete ui, y finalmente 
lo verificamos en Main.java ejecutar o run main.java y 
el programa mostrará todos los tours disponibles y después mostrara los tours de tipo Gastronomico.