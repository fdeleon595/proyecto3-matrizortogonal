# Manual Técnico

## Proyecto III - Matriz Ortogonal en Java

---

## Descripción Técnica

El proyecto implementa una estructura dinámica para almacenar vehículos utilizando nodos enlazados.

Aunque el proyecto se denomina matriz ortogonal, actualmente funciona como una lista doblemente enlazada horizontal.

---

## Tecnologías Utilizadas

- Java
- Programación Orientada a Objetos (POO)

---

## Estructura del Proyecto

```text
ProyectoIII/
│
├── Vehiculo.java
├── Nodo.java
├── MatrizOrtogonal.java
└── ProyectoIII.java
```

---

## Descripción de Clases

### Vehiculo.java

Clase encargada de almacenar la información del vehículo.

### Atributos

```java
private String placa;
private String color;
private String linea;
private int modelo;
private String propietario;
```

### Métodos

- Constructor
- Getters
- toString()

---

### Nodo.java

Representa cada nodo de la estructura dinámica.

### Atributos

```java
int fila;
int columna;
Vehiculo vehiculo;
```

### Referencias

```java
Nodo derecha;
Nodo izquierda;
Nodo arriba;
Nodo abajo;
```

---

### MatrizOrtogonal.java

Clase encargada de administrar la estructura.

### Métodos principales

#### insertar()

Inserta un nodo al final de la estructura.

#### mostrar()

Recorre todos los nodos y muestra la información.

#### buscar()

Busca vehículos mediante atributos.

#### eliminar()

Elimina nodos ajustando referencias.

---

### ProyectoIII.java

Clase principal que contiene:

- Método main()
- Menú principal
- Lectura de datos con Scanner

---

## Funcionamiento Interno

### Inserción

Los nodos se insertan horizontalmente.

```java
while(actual.derecha != null){
    actual = actual.derecha;
}
```

---

### Recorrido

```java
actual = actual.derecha;
```

---

### Eliminación

```java
actual.izquierda.derecha = actual.derecha;
```

```java
actual.derecha.izquierda = actual.izquierda;
```

---

## Tipo de Estructura

Actualmente el sistema utiliza:

- Lista doblemente enlazada horizontal

No implementa completamente:

- Navegación vertical
- Organización matricial real

---

## Limitaciones

### 1. No valida posiciones repetidas

Se pueden registrar múltiples vehículos en la misma posición.

### 2. No existe persistencia de datos

Los datos se pierden al cerrar el programa.

### 3. No existe ordenamiento automático

Los nodos se insertan secuencialmente.

---

## Mejoras Propuestas

- Implementar enlaces verticales
- Validar posiciones repetidas
- Guardar información en archivos
- Agregar interfaz gráfica
- Optimizar búsquedas

---

## Requisitos Técnicos

- Java JDK 8 o superior
- IDE compatible con Java

---

## Compilación

```bash
javac *.java
```

---

## Ejecución

```bash
java ProyectoIII
```

---

## Conceptos Aplicados

- Programación Orientada a Objetos
- Listas enlazadas
- Estructuras dinámicas
- Nodos
- Encapsulamiento
- Recorridos dinámicos

---

## Conclusión

El proyecto es una práctica académica enfocada en el manejo de estructuras dinámicas utilizando Java.
