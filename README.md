# Laboratorio de Árbol Binario de Búsqueda (ABB)

## Descripción

Este proyecto implementa un **Árbol Binario de Búsqueda (ABB)** genérico en Java con todas las operaciones fundamentales:

- **Inserción** de elementos (sin duplicados)
- **Borrado** con manejo de los tres casos (hoja, un hijo, dos hijos)
- **Búsqueda** de elementos
- **Recorridos** completos: preorden, inorden y posorden
- **Impresión** de elementos en consola
- **Verificación** de árbol vacío

## Arquitectura

### Clases Principales

- **`Node<T>`**: Nodo genérico para el árbol con referencias a hijos izquierdo y derecho
- **`BinarySearchTree<T>`**: Implementación principal del ABB con todas las operaciones
- **`Main`**: Clase de demostración que muestra todas las funcionalidades
- **`BinarySearchTreeTest`**: Suite de pruebas unitarias con JUnit 5

### Características

- **Genérico**: Soporta cualquier tipo que implemente `Comparable<T>`
- **Sin duplicados**: Política de no permitir elementos repetidos
- **Recorridos**: Devuelve `List<T>` para procesamiento programático
- **Borrado inteligente**: Usa sucesor inorden para nodos con dos hijos

## Compilación y Ejecución

### Prerrequisitos

- Java 17 o superior
- Maven 3.6 o superior

### Comandos Maven

#### Compilar el proyecto
```bash
mvn compile
```

#### Ejecutar todas las pruebas
```bash
mvn -DskipTests=false test
```

#### Compilar y ejecutar pruebas
```bash
mvn package
```

#### Empaquetar JAR (saltando pruebas)
```bash
mvn -DskipTests package
```

#### Ejecutar el programa
```bash
java -jar target/lab-abb-1.0.0.jar
```

### Salida Esperada

```
Preorden (lista): [50, 30, 20, 40, 70, 60, 80]
Inorden  (lista): [20, 30, 40, 50, 60, 70, 80]
Posorden (lista): [20, 40, 30, 60, 80, 70, 50]
Impresión (inorden): [20, 30, 40, 50, 60, 70, 80]
Inorden tras borrados: [40, 60, 70, 80]
```

## Complejidad Big-O

### Operaciones Principales

| Operación | Promedio | Peor Caso | Notas |
|-----------|----------|-----------|-------|
| **Búsqueda** | O(log n) | O(n) | Árbol balanceado vs degenerado |
| **Inserción** | O(log n) | O(n) | Depende de la altura del árbol |
| **Borrado** | O(log n) | O(n) | Incluye búsqueda + reestructuración |
| **Recorridos** | O(n) | O(n) | Visita todos los nodos |

### Análisis de Complejidad

- **Caso Promedio**: Árbol balanceado con altura log(n)
- **Peor Caso**: Árbol degenerado (lista enlazada) con altura n
- **Recorridos**: Siempre O(n) ya que deben visitar todos los nodos

## Compatibilidad con IDEs

### Eclipse

1. **Importar Proyecto Maven**:
   - File → Import → Maven → Existing Maven Projects
   - Seleccionar la carpeta raíz del proyecto
   - Eclipse detectará automáticamente la estructura Maven

2. **Configuración**:
   - Asegurar que el JDK 17 esté configurado
   - Maven se encargará de la gestión de dependencias

### IntelliJ IDEA

1. **Abrir Proyecto**:
   - File → Open → Seleccionar carpeta raíz
   - IntelliJ detectará automáticamente el proyecto Maven

### Visual Studio Code

1. **Extensiones Recomendadas**:
   - Extension Pack for Java
   - Maven for Java

## Estructura del Proyecto

```
lab-abb/
├── pom.xml                                    # Configuración Maven
├── README.md                                  # Este archivo
├── .gitignore                                 # Reglas de Git
└── src/
    ├── main/java/com/mlop/lababb/
    │   ├── Node.java                          # Nodo del árbol
    │   ├── BinarySearchTree.java              # Implementación ABB
    │   └── Main.java                          # Demostración
    └── test/java/com/mlop/lababb/
        ├── BinarySearchTreeTest.java          # Pruebas unitarias
        └── MainTest.java                      # Pruebas básicas
```

## Autor

**Mauricio López** - Laboratorio de Estructura de Datos UNIR

## Versión

1.0.0
