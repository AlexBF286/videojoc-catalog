# Configuración de VS Code para el Proyecto

## Ejecución desde VS Code

### Opción 1: Usar la tarea de Maven (RECOMENDADO)

1. Presiona `Ctrl+Shift+B` (o Cmd+Shift+B en Mac)
2. Selecciona **"Run MainApp (Maven)"**
3. La aplicación se ejecutará en la terminal integrada

### Opción 2: Desde la terminal

```bash
mvn exec:java -Dexec.mainClass="videogames.ui.MainApp" -q
```

### Opción 3: Construir y ejecutar

```bash
# Build
Ctrl+Shift+B → Selecciona "Build Project"

# O manualmente
mvn clean package

# Ejecutar JAR
java -jar target/videojoc-catalog-1.0.0-jar-with-dependencies.jar
```

## Debugging

Para debuguear la aplicación:

1. Ve a **Run > Start Debugging** (F5)
2. O presiona **Ctrl+Shift+D** para abrir el panel de debug
3. Asegúrate de que la configuración "MainApp" esté seleccionada

## Posibles Problemas

### Error: "Unresolved compilation problem: Context"

**Causa**: VS Code está intentando compilar sin las dependencias de BaseX.

**Solución**: 
- No ejecutes con `java directamente` desde VS Code
- Usa **Maven** con la tarea proporcionada (`Ctrl+Shift+B`)

### Error: "Cannot find Maven"

**Solución**: Instala Maven
```bash
sudo apt install maven  # Linux
brew install maven      # Mac
```

## Configuración Completada

✅ `launch.json` - Configuración de debugging  
✅ `tasks.json` - Tareas de Maven  
✅ `settings.json` - Configuración de Java  

Ahora puedes ejecutar la aplicación directamente desde VS Code.
