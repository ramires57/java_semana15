# Laboratorio Recursivo

Aplicación web en Java 17 para practicar los 20 ejercicios de recursividad de la lista. Incluye interfaz adaptable a móvil, tema oscuro, ejemplos de código y ejecución de los ejercicios desde el navegador. No requiere dependencias externas ni Maven.

## Ejecutar localmente

Requiere JDK 17 o posterior.

```powershell
New-Item -ItemType Directory -Force target\classes | Out-Null
javac --release 17 --add-modules jdk.httpserver -d target\classes com\recursiva\LaboratorioRecursivo.java
Copy-Item -Recurse src\main\resources\* target\classes\
java --add-modules jdk.httpserver -cp target\classes com.recursiva.LaboratorioRecursivo
```

Abre <http://localhost:8080>. Para elegir otro puerto, configura la variable de entorno `PORT` antes de iniciar la aplicación.

## Publicar en Render

1. En Render, crea un **Blueprint** y conecta este repositorio; Render detectará `render.yaml` y construirá la aplicación con el `Dockerfile`.
2. Espera a que termine el despliegue y abre la URL que Render asigna al servicio.

El servidor escucha en `0.0.0.0` y utiliza el puerto de la variable `PORT` que Render proporciona.

## Estructura

- `com/recursiva/LaboratorioRecursivo.java`: servidor HTTP y algoritmos recursivos.
- `src/main/resources/public/`: página, estilos e interacción del navegador.
- `Ejercicio1.java` a `Ejercicio5.java`: ejemplos originales conservados.

Para cambiar títulos, categorías, campos o ejemplos de la interfaz, edita `src/main/resources/public/app.js`. Los algoritmos y límites de entrada están en `LaboratorioRecursivo.java`; vuelve a compilar con los comandos anteriores después de editarlos.
