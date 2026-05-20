# Manual de Usuario

## Proyecto III - Matriz Ortogonal en Java

---

## Descripción General

El sistema permite administrar vehículos utilizando una estructura dinámica enlazada en Java.

El programa funciona mediante consola y permite:

- Insertar vehículos
- Buscar vehículos
- Eliminar vehículos
- Mostrar vehículos registrados

---

## Requisitos del Sistema

- Java JDK 8 o superior
- IDE compatible con Java:
  - NetBeans
  - IntelliJ IDEA
  - Eclipse

---

## Compilación del Proyecto

```bash
javac *.java
```

---

## Ejecución del Programa

```bash
java ProyectoIII
```

---

## Menú Principal

Al ejecutar el programa se muestra el siguiente menú:

```text
1. Insertar vehiculo
2. Buscar vehiculo
3. Eliminar vehiculo
4. Mostrar matriz
5. Salir
```

---

## Funciones del Sistema

### 1. Insertar Vehículo

Permite registrar un nuevo vehículo.

### Datos solicitados

- Fila
- Columna
- Placa
- Color
- Línea
- Modelo
- Propietario

### Ejemplo

```text
Fila: 1
Columna: 1
Placa: P123ABC
Color: Azul
Linea: Toyota
Modelo: 2022
Propietario: Juan Perez
```

---

### 2. Buscar Vehículo

Permite buscar vehículos mediante:

- Placa
- Color
- Línea
- Modelo
- Propietario

### Resultado

```text
Encontrado en [1][1]
```

---

### 3. Eliminar Vehículo

Permite eliminar un vehículo ingresando la placa.

### Ejemplo

```text
Ingrese la placa:
P123ABC
```

### Resultado

```text
Vehiculo eliminado correctamente
```

---

### 4. Mostrar Vehículos

Muestra todos los vehículos registrados.

### Ejemplo

```text
Posicion [1][1] -> Placa: P123ABC | Color: Azul
```

---

## Posibles Errores

### Vehículo no encontrado

```text
Vehiculo no encontrado
```

---

## Salir del Sistema

Para finalizar el programa:

```text
5. Salir
```

---

## Conclusión

El sistema permite gestionar vehículos utilizando estructuras dinámicas enlazadas en Java.
