# Laboratorio Recursivo

**Estudiante:** Cuba

**Lenguaje:** Java

## Iniciar el servidor en localhost

Necesitas tener instalado JDK 17 o una versión más reciente.

1. Abre PowerShell en la carpeta del proyecto.
2. Ejecuta estos comandos:

```powershell
New-Item -ItemType Directory -Force target\classes | Out-Null
javac --release 17 --add-modules jdk.httpserver -d target\classes com\recursiva\LaboratorioRecursivo.java
Copy-Item -Recurse -Force src\main\resources\* target\classes\
java --add-modules jdk.httpserver -cp target\classes com.recursiva.LaboratorioRecursivo
```

3. Abre <http://localhost:8080> en el navegador.
4. Para detener el servidor, vuelve a PowerShell y presiona `Ctrl+C`.

## Si no inicia

- Comprueba la instalación con `java -version` y `javac -version`.
- Ejecuta los comandos desde la carpeta principal del proyecto.
- Si el puerto 8080 está ocupado, establece la variable `PORT` antes de iniciar el servidor.
