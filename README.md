# 🏦 Sistema Bancario en Java

Proyecto desarrollado en **Java** para practicar y demostrar los principales conceptos de la **Programación Orientada a Objetos (POO)** mediante la creación de un sistema bancario con diferentes tipos de cuentas.

El proyecto implementa una clase base `CuentaBancaria` y diferentes tipos de cuentas que heredan y modifican su comportamiento.

---

## 📌 Descripción

El sistema representa diferentes productos bancarios:

* 💰 Cuenta de Ahorros
* 🏦 Cuenta Corriente
* 📈 Cuenta de Inversión

Cada cuenta posee características y comportamientos propios, pero todas parten de una clase común: `CuentaBancaria`.

El proyecto está diseñado principalmente como un **ejercicio práctico de POO en Java**, utilizando herencia, encapsulamiento, polimorfismo, sobrescritura y sobrecarga de métodos.

---

## 🎯 Objetivos

* Aplicar los principios fundamentales de la Programación Orientada a Objetos.
* Comprender el funcionamiento de la **herencia**.
* Utilizar **encapsulamiento** mediante atributos privados y métodos `get`.
* Aplicar **polimorfismo** utilizando referencias de la clase padre.
* Implementar **sobrescritura (`@Override`)**.
* Practicar la **sobrecarga de métodos**.
* Trabajar con clases y constructores.
* Crear diferentes comportamientos para cada tipo de cuenta.

---

## 🧠 Conceptos de POO utilizados

### 🔹 Encapsulamiento

La clase `CuentaBancaria` mantiene sus datos principales como atributos privados:

```java
private String numreoCuenta;
private String titular;
private double saldo;
```

El acceso al saldo se realiza mediante métodos como:

```java
public double getSaldo() {
    return this.saldo;
}
```

Además, el método que modifica el saldo es `protected`:

```java
protected void setSaldo(double nuevoSaldo){
    this.saldo = nuevoSaldo;
}
```

Esto permite controlar cómo las clases hijas modifican el saldo.

---

### 🔹 Herencia

Las diferentes cuentas heredan de `CuentaBancaria`.

```java
public class CuentaAhorros extends CuentaBancaria
```

También:

```java
public class CuentaCorriente extends CuentaBancaria
```

y:

```java
public class CuentaInversion extends CuentaBancaria
```

De esta manera, las clases hijas reutilizan características de la clase padre.

---

### 🔹 Polimorfismo

En `Main` se utilizan referencias de tipo `CuentaBancaria` para almacenar diferentes tipos de cuentas:

```java
CuentaBancaria c1 = new CuentaAhorros(...);
CuentaBancaria c2 = new CuentaCorriente(...);
CuentaBancaria c3 = new CuentaInversion(...);
```

Después se almacenan en un arreglo:

```java
CuentaBancaria[] c = {c1, c2, c3};
```

Aunque todas las referencias son de tipo `CuentaBancaria`, Java ejecuta el comportamiento correspondiente a la clase real del objeto.

---

### 🔹 Sobrescritura

Las clases hijas modifican métodos de la clase padre utilizando `@Override`.

Por ejemplo:

```java
@Override
public String describir() {
    return super.describir() + "\n Tasa Mensual: " + tasaInteresMensual + "%";
}
```

Cada tipo de cuenta puede proporcionar su propia implementación.

---

### 🔹 Sobrecarga

El proyecto también utiliza métodos con el mismo nombre pero diferentes parámetros.

Por ejemplo, en `CuentaAhorros`:

```java
public void realizarRetiro(double monto)
```

y:

```java
public void realizarRetiro(double monto, boolean esUrgente)
```

También en `CuentaInversion`:

```java
public double calcularComision()
```

y:

```java
public double calcularComision(int mesesTranscurridos)
```

Esto permite que un mismo método tenga diferentes formas de ser utilizado.

---

## 🏗️ Estructura del proyecto

```text
taller-SistemaBancario/
│
├── src/
│   └── Banco/
│       ├── CuentaBancaria.java
│       ├── CuentaAhorros.java
│       ├── CuentaCorriente.java
│       ├── CuentaInversion.java
│       └── Main.java
│
├── .gitignore
├── README.md
└── .idea/
```

---

## 📚 Clases principales

### `CuentaBancaria`

Es la **clase padre** del sistema.

Contiene los datos y comportamientos comunes de todas las cuentas:

* Número de cuenta
* Titular
* Saldo
* Descripción de la cuenta
* Cálculo de comisión
* Retiro de dinero

---

### `CuentaAhorros`

Representa una cuenta de ahorros.

Características:

* Tasa de interés mensual.
* Saldo mínimo.
* Comisión cuando el saldo está por debajo del mínimo.
* Retiro normal.
* Retiro urgente.
* Cálculo de intereses mensuales.

Ejemplo:

```java
CuentaAhorros cuenta = new CuentaAhorros(
    "10001",
    "Esteban Real",
    1000000.0,
    0.5,
    500000.0
);
```

---

### `CuentaCorriente`

Representa una cuenta corriente.

Características:

* Comisión por transacción.
* Límite de sobregiro.
* Retiro con aplicación de comisión.
* Validación del límite permitido.

Ejemplo:

```java
CuentaCorriente cuenta = new CuentaCorriente(
    "1002",
    "Kendarg Lopez",
    800000.0,
    5000.0,
    300000.0
);
```

---

### `CuentaInversion`

Representa una cuenta destinada a inversión.

Características:

* Tasa anual.
* Plazo en meses.
* Penalización por retiro anticipado.
* Cálculo de comisión dependiendo del tiempo transcurrido.

Ejemplo:

```java
CuentaInversion cuenta = new CuentaInversion(
    "1003",
    "Luciana Luna",
    2000000.0,
    8.0,
    12,
    500000.0
);
```

---

## ▶️ Ejecución

Para ejecutar el proyecto necesitas tener instalado **Java JDK**.

Desde la carpeta del proyecto puedes compilar las clases:

```bash
javac -d out src/Banco/*.java
```

Después ejecuta la clase principal:

```bash
java -cp out Banco.Main
```

---

## 💻 Funcionamiento

El programa crea tres cuentas:

```text
Cuenta de Ahorros
Cuenta Corriente
Cuenta de Inversión
```

Posteriormente las almacena en un arreglo de tipo:

```java
CuentaBancaria[]
```

y recorre cada una para mostrar su información.

Esto permite comprobar cómo funciona el **polimorfismo**, ya que cada objeto responde de acuerdo con su implementación específica.

---

## 🔄 Ejemplo de polimorfismo

El siguiente código es una de las partes más importantes del proyecto:

```java
for (CuentaBancaria cuenta : c){
    System.out.println(cuenta.describir());
}
```

Aunque `cuenta` es declarado como `CuentaBancaria`, cada objeto puede ser:

```text
CuentaAhorros
CuentaCorriente
CuentaInversion
```

Por lo tanto, Java determina durante la ejecución qué versión de `describir()` debe utilizar.

---

## 🛠️ Tecnologías utilizadas

| Tecnología        | Uso                      |
| ----------------- | ------------------------ |
| ☕ Java            | Lenguaje principal       |
| 🧩 POO            | Diseño del sistema       |
| 🖥️ IntelliJ IDEA | Entorno de desarrollo    |
| 🔧 Git            | Control de versiones     |
| 🐙 GitHub         | Repositorio del proyecto |

---

## 📖 Temas practicados

Este proyecto permite practicar:

* Clases
* Objetos
* Atributos
* Métodos
* Constructores
* Getters
* Modificadores de acceso
* `private`
* `protected`
* `public`
* Herencia
* Polimorfismo
* Encapsulamiento
* Sobrescritura
* `@Override`
* Sobrecarga
* `super`
* Arreglos de objetos
* `for-each`
* Clases padre e hijas

---

## 🚀 Posibles mejoras

Algunas mejoras que podrían implementarse posteriormente:

* Agregar depósitos de dinero.
* Validar que los retiros no sean negativos.
* Evitar saldos negativos no permitidos.
* Agregar transferencias entre cuentas.
* Crear clientes bancarios.
* Implementar un menú interactivo.
* Agregar excepciones personalizadas.
* Implementar persistencia de datos.
* Crear pruebas unitarias con **JUnit**.
* Agregar una interfaz gráfica utilizando **JavaFX**.

---

## 👨‍💻 Autor

**Kendarg Esteban Real Lopez**

Proyecto desarrollado con fines educativos para practicar **Programación Orientada a Objetos en Java**.

---

## 📄 Licencia

Este proyecto fue desarrollado con fines educativos y de aprendizaje.
