# Documento Técnico - Árbol Binario de Búsqueda

## 1. Introducción y Objetivo

### ¿Qué es un Árbol Binario de Búsqueda?

Un **Árbol Binario de Búsqueda (ABB)** es una estructura de datos jerárquica que mantiene una propiedad fundamental: para cada nodo, todos los elementos en el subárbol izquierdo son menores que el nodo, y todos los elementos en el subárbol derecho son mayores.

### Objetivo del Laboratorio

Este proyecto implementa un ABB genérico en Java con las siguientes metas:

- **Aprendizaje**: Comprender la implementación de estructuras de datos jerárquicas
- **Práctica**: Implementar operaciones fundamentales (insertar, eliminar, buscar)
- **Análisis**: Evaluar complejidades temporales y espaciales
- **Testing**: Desarrollar pruebas unitarias exhaustivas
- **Documentación**: Crear documentación técnica completa

### Propiedades del ABB

1. **Propiedad de Orden**: `left_child < parent < right_child`
2. **Sin Duplicados**: Cada elemento aparece una sola vez
3. **Recursividad**: Estructura naturalmente recursiva
4. **Eficiencia**: Búsquedas, inserciones y eliminaciones en tiempo logarítmico (caso promedio)

## 2. Diseño y Decisiones de Implementación

### 2.1 Arquitectura General

```
BinarySearchTree<T>
├── Node<T> (nodo interno)
│   ├── T key
│   ├── Node<T> left
│   └── Node<T> right
└── Node<T> root
```

### 2.2 Decisiones de Diseño

#### **No Duplicados**
- **Decisión**: Rechazar elementos duplicados en la inserción
- **Justificación**: Simplifica la implementación y evita ambigüedades
- **Implementación**: `if (cmp == 0) return node;` en `insertRec()`

#### **Sucesor Inorden para Borrado**
- **Decisión**: Usar el mínimo del subárbol derecho como reemplazo
- **Justificación**: Mantiene la propiedad de orden del ABB
- **Implementación**: Método `min()` que encuentra el nodo más a la izquierda

#### **Recorridos que Devuelven Listas**
- **Decisión**: Separar lógica de recorrido de impresión
- **Justificación**: Permite procesamiento programático de resultados
- **Implementación**: Métodos `preorder()`, `inorder()`, `postorder()` devuelven `List<T>`

#### **Impresión Separada**
- **Decisión**: Método `printInOrder()` independiente
- **Justificación**: Flexibilidad para diferentes formatos de salida
- **Implementación**: Utiliza `System.out.println(inorder())`

### 2.3 Patrones de Diseño Utilizados

- **Template Method**: Estructura recursiva común en recorridos
- **Strategy**: Diferentes estrategias de recorrido (pre/in/post)
- **Null Object**: Manejo de nodos nulos como casos base

## 3. API Pública de BinarySearchTree

| Método | Descripción | Complejidad |
|--------|-------------|-------------|
| `insert(T key)` | Inserta un elemento en el árbol (sin duplicados) | O(log n) promedio, O(n) peor caso |
| `delete(T key)` | Elimina un elemento del árbol | O(log n) promedio, O(n) peor caso |
| `contains(T key)` | Verifica si un elemento existe en el árbol | O(log n) promedio, O(n) peor caso |
| `isEmpty()` | Verifica si el árbol está vacío | O(1) |
| `preorder()` | Devuelve recorrido preorden como List<T> | O(n) |
| `inorder()` | Devuelve recorrido inorden como List<T> | O(n) |
| `postorder()` | Devuelve recorrido posorden como List<T> | O(n) |
| `printInOrder()` | Imprime el recorrido inorden en consola | O(n) |

### 3.1 Métodos Privados de Soporte

| Método | Descripción | Propósito |
|--------|-------------|-----------|
| `insertRec(Node<T>, T)` | Inserción recursiva | Implementar lógica de inserción |
| `deleteRec(Node<T>, T)` | Eliminación recursiva | Manejar los tres casos de borrado |
| `containsRec(Node<T>, T)` | Búsqueda recursiva | Implementar búsqueda eficiente |
| `min(Node<T>)` | Encuentra mínimo | Sucesor inorden para borrado |
| `*orderRec(Node<T>, List<T>)` | Recorridos recursivos | Implementar diferentes estrategias |

## 4. Casos de Prueba

### 4.1 `insertAndTraversalsWork()`

**Objetivo**: Validar inserción y correctitud de recorridos

**Datos de Prueba**: `{5, 3, 7, 2, 4, 6, 8}`

**Validaciones**:
- ✅ **Preorden**: `[5,3,2,4,7,6,8]` - Verifica estructura del árbol
- ✅ **Inorden**: `[2,3,4,5,6,7,8]` - Verifica ordenamiento correcto
- ✅ **Posorden**: `[2,4,3,6,8,7,5]` - Verifica procesamiento de hojas primero

### 4.2 `deleteCasesWork()`

**Objetivo**: Validar los tres casos de eliminación

**Datos de Prueba**: `{50, 30, 70, 20, 40, 60, 80}`

**Casos Validados**:

1. **Caso Hoja (20)**:
   - ✅ Elemento eliminado correctamente
   - ✅ Árbol mantiene propiedad BST
   - ✅ Estado: `[30,40,50,60,70,80]`

2. **Caso Un Hijo (30)**:
   - ✅ Nodo reemplazado por su hijo (40)
   - ✅ Enlaces actualizados correctamente
   - ✅ Estado: `[40,50,60,70,80]`

3. **Caso Dos Hijos (70)**:
   - ✅ Nodo reemplazado por sucesor inorden (80)
   - ✅ Subárbol derecho reestructurado
   - ✅ Estado: `[40,50,60,80]`

### 4.3 `emptyAndContains()`

**Objetivo**: Validar estado inicial y búsqueda

**Validaciones**:
- ✅ Árbol vacío inicialmente (`isEmpty() == true`)
- ✅ Estado cambia tras inserción (`isEmpty() == false`)
- ✅ Búsqueda exitosa de elemento existente
- ✅ Búsqueda fallida de elemento inexistente

## 5. Ejemplos de Uso

### 5.1 Creación y Inserción

```java
BinarySearchTree<Integer> bst = new BinarySearchTree<>();
int[] datos = {50, 30, 70, 20, 40, 60, 80};

for (int x : datos) bst.insert(x);
```

### 5.2 Recorridos

```java
System.out.println("Preorden (lista): " + bst.preorder());
System.out.println("Inorden  (lista): " + bst.inorder());
System.out.println("Posorden (lista): " + bst.postorder());
```

**Salida**:
```
Preorden (lista): [50, 30, 20, 40, 70, 60, 80]
Inorden  (lista): [20, 30, 40, 50, 60, 70, 80]
Posorden (lista): [20, 40, 30, 60, 80, 70, 50]
```

### 5.3 Impresión

```java
System.out.print("Impresión (inorden): ");
bst.printInOrder();
```

**Salida**:
```
Impresión (inorden): [20, 30, 40, 50, 60, 70, 80]
```

### 5.4 Eliminación

```java
bst.delete(20); // hoja
bst.delete(30); // un hijo
bst.delete(50); // dos hijos

System.out.println("Inorden tras borrados: " + bst.inorder());
```

**Salida**:
```
Inorden tras borrados: [40, 60, 70, 80]
```

## 6. Complejidad y Análisis

### 6.1 Análisis de Complejidad Temporal

| Operación | Mejor Caso | Caso Promedio | Peor Caso | Espacio |
|-----------|------------|---------------|-----------|---------|
| **Búsqueda** | O(1) | O(log n) | O(n) | O(1) |
| **Inserción** | O(1) | O(log n) | O(n) | O(1) |
| **Eliminación** | O(1) | O(log n) | O(n) | O(1) |
| **Recorridos** | O(n) | O(n) | O(n) | O(h) |

*Donde `h` es la altura del árbol*

### 6.2 Casos Degenerados

#### **Árbol Desbalanceado (Lista Enlazada)**

**Causa**: Inserción de elementos en orden secuencial
```java
// Ejemplo problemático
for (int i = 1; i <= 1000; i++) {
    bst.insert(i);
}
```

**Consecuencias**:
- Altura del árbol = n (número de elementos)
- Búsquedas, inserciones y eliminaciones: O(n)
- Pérdida de eficiencia logarítmica
- Uso excesivo de memoria

#### **Árbol Balanceado Ideal**

**Características**:
- Altura = ⌊log₂(n)⌋ + 1
- Operaciones en O(log n)
- Uso óptimo de memoria

### 6.3 Análisis de Memoria

- **Espacio por nodo**: O(1) - solo referencias
- **Espacio total**: O(n) - n nodos
- **Stack de recursión**: O(h) - altura del árbol
- **Listas de recorrido**: O(n) - copia temporal

## 7. Posibles Mejoras

### 7.1 Balanceo Automático

#### **Árbol AVL**
- **Ventaja**: Altura balanceada garantizada
- **Implementación**: Rotaciones simples y dobles
- **Complejidad**: O(log n) garantizado

#### **Árbol Rojo-Negro**
- **Ventaja**: Balanceo menos estricto, mejor rendimiento
- **Implementación**: Colores y rotaciones
- **Uso**: Base de TreeMap en Java

### 7.2 Iteradores

```java
public class BSTIterator<T> implements Iterator<T> {
    private Stack<Node<T>> stack;
    
    public BSTIterator(Node<T> root) {
        // Inicialización para recorrido inorden
    }
    
    @Override
    public boolean hasNext() {
        return !stack.isEmpty();
    }
    
    @Override
    public T next() {
        // Implementación de recorrido inorden iterativo
    }
}
```

### 7.3 Genéricos Avanzados

#### **Comparador Personalizado**
```java
public class BinarySearchTree<T> {
    private final Comparator<? super T> comparator;
    
    public BinarySearchTree(Comparator<? super T> comparator) {
        this.comparator = comparator;
    }
}
```

#### **Límites de Tipo Mejorados**
```java
public class BinarySearchTree<T extends Comparable<? super T>> {
    // Soporte para herencia en tipos
}
```

### 7.4 Serialización

#### **Serialización Java**
```java
public class BinarySearchTree<T> implements Serializable {
    private static final long serialVersionUID = 1L;
    
    // Implementación automática de serialización
}
```

#### **Serialización JSON**
```java
public String toJson() {
    // Convertir árbol a formato JSON
}

public static <T> BinarySearchTree<T> fromJson(String json) {
    // Reconstruir árbol desde JSON
}
```

### 7.5 Operaciones Adicionales

#### **Estadísticas del Árbol**
```java
public int height() { /* Altura del árbol */ }
public int size() { /* Número de elementos */ }
public T min() { /* Elemento mínimo */ }
public T max() { /* Elemento máximo */ }
public T floor(T key) { /* Mayor elemento ≤ key */ }
public T ceiling(T key) { /* Menor elemento ≥ key */ }
```

#### **Rangos y Subconjuntos**
```java
public List<T> range(T low, T high) {
    // Elementos en rango [low, high]
}

public BinarySearchTree<T> subTree(T rootKey) {
    // Subárbol con raíz en rootKey
}
```

## 8. Conclusiones

### 8.1 Logros del Proyecto

- ✅ **Implementación completa** de ABB genérico
- ✅ **Operaciones fundamentales** correctamente implementadas
- ✅ **Manejo de casos edge** (hoja, un hijo, dos hijos)
- ✅ **Suite de pruebas exhaustiva** con JUnit 5
- ✅ **Documentación técnica completa**
- ✅ **Análisis de complejidad** detallado

### 8.2 Aprendizajes Clave

1. **Recursividad**: Estructura natural para árboles
2. **Genéricos**: Flexibilidad y type safety
3. **Testing**: Validación exhaustiva de casos
4. **Complejidad**: Análisis de casos promedio vs peor caso
5. **Diseño**: Separación de responsabilidades

### 8.3 Aplicaciones Prácticas

- **Bases de datos**: Índices B-tree
- **Compiladores**: Árboles de sintaxis abstracta
- **Sistemas de archivos**: Estructuras jerárquicas
- **Algoritmos**: Divide y vencerás
- **Machine Learning**: Árboles de decisión

---

**Autor**: Mauricio López  
**Fecha**: Septiembre 2025  
**Versión**: 1.0.0
