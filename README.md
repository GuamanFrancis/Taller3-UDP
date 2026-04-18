:
# Calculadora GUI-UDP

Taller calculadora cliente-servidor usando sockets UDP en Java.

## Descripción

El programa funciona con dos partes:

- `Servidor`: recibe una operación y dos números, realiza el cálculo y devuelve el resultado.
- `Cliente`: muestra una interfaz gráfica donde el usuario ingresa los números, selecciona la operación y envía la solicitud al servidor.

La comunicación se realiza mediante `DatagramSocket` usando el puerto `5000`.

## Operaciones disponibles

- Suma
- Resta
- Multiplicación
- División

## Validación incluida

Si el usuario intenta dividir para `0`, el servidor responde con un mensaje indicando que no se puede realizar esa operación.

## Archivos principales

- `src/Servidor.java`
- `src/Cliente.java`
- `src/calculadora.fxml`

## Cómo ejecutar



### 1. Ejecutar el servidor
Primero se debe correr la clase:

Servidor

### 2. Ejecutar el cliente
Segundo se debe correr la clase:

Cliente

