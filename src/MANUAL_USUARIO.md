# MANUAL DE USUARIO - Gestor de Catàleg de Videojocs amb BaseX

## Início Rápido

### 1. Ejecutar la aplicación

**Opción A: Con Maven (RECOMENDADO)**
```bash
cd /home/alumnet/videojoc-catalog
mvn exec:java -Dexec.mainClass="videogames.ui.MainApp"
```

**Opción B: Con JAR compilado**
```bash
cd /home/alumnet/videojoc-catalog
java -jar target/videojoc-catalog-1.0.0-jar-with-dependencies.jar
```

### 2. Verás el menú principal

```
Gestor de Catàleg de Videojocs amb BaseX

Tria una opció:
1. Llistar tot el catàleg
2. Cercar un joc per ID
3. Alta d'un videojoc
4. Afegir una plataforma
5. Modificar el preu
6. Modificar l'estat
7. Baixa d'un videojoc
0. Sortir
Opció: 
```

## Operaciones Detalladas

### 1️⃣ Llistar tot el catàleg

**Paso 1:** Presiona `1` en el menú
**Paso 2:** Se mostrará la lista completa de videojocs

**Ejemplo de salida:**
```
Videojoc{id='v01', estat='disponible', titol='The Legend of Zelda: Breath of the Wild', 
desenvolupador='Nintendo', preu=59.99, plataformes=[Nintendo Switch, Wii U], anyLlançament=0}

Videojoc{id='v02', estat='oferta', titol='The Witcher 3: Wild Hunt', 
desenvolupador='CD Projekt Red', preu=19.99, plataformes=[PC, PlayStation 4, Xbox One], anyLlançament=0}
```

### 2️⃣ Cercar un joc per ID

**Paso 1:** Presiona `2`
**Paso 2:** Ingresa el ID (ej: `v01`)
**Paso 3:** Se mostrará la información del videojoc si existe

```
Tria una opció:
...
Opció: 2
ID del joc: v01

Videojoc{id='v01', estat='disponible', ...}
```

### 3️⃣ Alta d'un videojoc

**Paso 1:** Presiona `3`
**Paso 2:** Rellena los datos solicitados

```
Opció: 3
ID: v04
Estat: disponible
Títol: Elden Ring
Desenvolupador: FromSoftware
Preu: 60.00
Any de llançament: 2022
Introdueix les plataformes separades per comes:
PlayStation 5,Xbox Series X,PC
```

**Resultado:** Se agregará el nuevo videojoc al catálogo

### 4️⃣ Afegir una plataforma

**Paso 1:** Presiona `4`
**Paso 2:** Ingresa el ID del juego
**Paso 3:** Ingresa el nombre de la plataforma

```
Opció: 4
ID del joc: v02
Plataforma nova: Nintendo Switch
Plataforma afegida correctamente.
```

### 5️⃣ Modificar el preu

**Paso 1:** Presiona `5`
**Paso 2:** Ingresa el ID del juego
**Paso 3:** Ingresa el nuevo precio

```
Opció: 5
ID del joc: v01
Nou preu: 49.99
Preu actualitzat correctament.
```

### 6️⃣ Modificar l'estat

**Paso 1:** Presiona `6`
**Paso 2:** Ingresa el ID del juego
**Paso 3:** Ingresa el nuevo estado (ej: disponible, oferta, esgotat)

```
Opció: 6
ID del joc: v01
Nou estat: en_oferta
Estat actualitzat correctament.
```

### 7️⃣ Baixa d'un videojoc

**Paso 1:** Presiona `7`
**Paso 2:** Ingresa el ID del juego a eliminar

```
Opció: 7
ID del joc: v03
Videojoc eliminat correctament.
```

⚠️ **ATENCIÓN:** Esta operación no puede deshacerse. El videojoc se eliminará permanentemente.

### 0️⃣ Sortir

**Paso 1:** Presiona `0`
**Resultado:** La aplicación se cerrará correctamente

```
Opció: 0
Sortint...
```

## Datos Iniciales

El catálogo viene con 3 videojocs predefinidos:

| ID | Títol | Desenvolupador | Preu | Estat |
|---|---|---|---|---|
| v01 | The Legend of Zelda: Breath of the Wild | Nintendo | 59.99 | disponible |
| v02 | The Witcher 3: Wild Hunt | CD Projekt Red | 19.99 | oferta |
| v03 | Hollow Knight | Team Cherry | 14.99 | esgotat |

## Consejos y Trucos

### ✅ Cómo ingresar datos correctamente

**Plataformes:** Separadas por comas, sin espacios extras
```
❌ INCORRECTO: PlayStation 5 , Xbox , PC
✅ CORRECTO: PlayStation 5,Xbox Series X,PC
```

**Precios:** Usa punto decimal para decimales
```
❌ INCORRECTO: 59,99
✅ CORRECTO: 59.99
```

**Estados:** Puedes usar cualquier texto
```
✅ disponible
✅ oferta
✅ esgotat
✅ en_stock
✅ reservado
```

### 📋 Flujo de trabajo típico

1. Listar catálogo para ver los datos actuales
2. Buscar un juego específico si necesitas
3. Realizar la operación deseada (agregar, modificar, eliminar)
4. Listar nuevamente para verificar cambios
5. Salir

### 🔍 Búsqueda Avanzada

Si quieres buscar todos los juegos de una plataforma:
1. Usa "Llistar tot el catàleg" (opción 1)
2. Busca manualmente en la lista
3. Alterna entre búsqueda y listado según sea necesario

## Solución de Problemas

### Error: "No s'ha trobat cap joc amb aquest ID"
- **Causa:** El ID ingresado no existe
- **Solución:** Usa opción 1 para ver todos los IDs disponibles

### Error: "Plataforma afegida correctament" pero no aparece
- **Causa:** La base de datos puede tener un retraso en la visualización
- **Solución:** Lista el catálogo nuevamente con opción 1

### La aplicación se cierra inesperadamente
- **Causa:** Error interno en la base de datos
- **Solución:** Reinicia la aplicación y vuelve a intentar

### Los números no se aceptan
- **Causa:** Formato incorrecto (comas en lugar de puntos para decimales)
- **Solución:** Usa punto decimal: `60.00` en lugar de `60,00`

## Notas Técnicas

- La aplicación almacena datos en una base de datos XML nativa (BaseX)
- Los cambios se guardan inmediatamente
- La base de datos se reinicia cada vez que inicia la aplicación (carga datos iniciales de `cataleg.xml`)
- No hay límite en la cantidad de videojocs que puedes agregar

## Ejemplos Prácticos

### Ejemplo 1: Agregar un juego nuevo y modificar su precio

```
1. Presiona 3 (Alta d'un videojoc)
2. ID: v05
3. Estat: disponible
4. Títol: Zelda: Tears of the Kingdom
5. Desenvolupador: Nintendo
6. Preu: 70.00
7. Any: 2023
8. Plataformes: Nintendo Switch
9. Vuelve al menú
10. Presiona 5 (Modificar precio)
11. ID: v05
12. Nuevo precio: 65.00
13. El juego ahora cuesta 65.00
```

### Ejemplo 2: Buscar un juego y agregar una plataforma

```
1. Presiona 2 (Cercar)
2. ID: v02
3. Ves que está en PC, PS4, Xbox One
4. Presiona 4 (Afegir plataforma)
5. ID: v02
6. Nueva plataforma: Nintendo Switch
7. Ahora v02 está en 4 plataformas
```

## Contacto y Soporte

Para reportar bugs o sugerencias, contacta con el equipo de desarrollo.
