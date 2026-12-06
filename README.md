# Crónicas de Ébano

Programa de consola en Java que modela el videojuego de rol **"Crónicas de Ébano"**: personajes (Guerrero, Mago, Arquero) con inventario, equipos de hasta tres integrantes, enemigos (Orco, Dragón) y mazmorras que registran el historial de combates.

Proyecto del Examen Ordinario de **Diseño y Programación Orientada a Objetos**, Universidad Veracruzana, campus Coatzacoalcos.

**Alumno:** _Angel Isahel Lopez Lopez_ · **Matrícula:** _S25018127_

---

## Requisitos

- Java 17 o superior (el proyecto está configurado con Java 26)
- Maven
- JUnit 5 (se descarga automáticamente con Maven)

## Cómo ejecutarlo

**Desde IntelliJ IDEA**
- Programa: abrir `src/main/java/app/Main.java` y ejecutar `main`.
- Pruebas: clic derecho en `src/test/java` → *Run 'All Tests'*.

**Desde la terminal**
```bash
mvn compile    # compilar
mvn test       # ejecutar las pruebas unitarias
```

## Estructura del proyecto

```
src/main/java/
├── app/
│   └── Main.java                 Escenario de demostración (R7)
└── modelo/
    ├── personajes/               Combatiente, Personaje, Guerrero, Mago, Arquero,
    │                             Enemigo, Orco, Dragon, Equipo
    ├── loot/                     Objeto, Arma, Pocion, Inventario
    └── combate/                  Mazmorra, RegistroCombate
src/test/java/modelo/             Pruebas unitarias con JUnit 5
diagrama.mmd                      Diagrama de clases UML (Mermaid)
```

---

## Análisis del dominio 

### Clasificación de términos

| Término | Clasificación | Justificación (si es ambiguo) |
|---|---|---|
| Jugador | No se modela (actor externo) | Es la persona real que controla al Personaje, no un tipo de personaje. Ningún requerimiento depende de él; la superclase es `Personaje`. |
| Nombre | Atributo | |
| Daño | Atributo y método | Ambiguo: es método en `recibirDaño(int)`; es atributo en `Arma` (`dañoBase`) y en `RegistroCombate` (daño causado). El ataque no se guarda: se calcula con `calcularDaño()`. |
| Equipo | Clase | |
| Poción | Clase (subclase de `Objeto`) | |
| Mazmorra | Clase | |
| Fuerza | Atributo (de `Guerrero`) | |
| Historial | Atributo (de `Mazmorra`) | Ambiguo: es una lista (`List<RegistroCombate>`); la clase es cada registro de combate (atacante, objetivo y daño). |
| Enemigo | Clase abstracta (subclases `Orco` y `Dragon`) | |
| Capacidad | Atributo (de `Inventario`) | |
---
## Diseño

### Jerarquía de combatientes

`Personaje` y `Enemigo` comparten nombre, vida actual, vida máxima, nivel, atacar y recibir daño. Por eso se creó la superclase abstracta **`Combatiente`**:

```
Combatiente (abstracta)
├── Personaje (abstracta)  → Guerrero, Mago, Arquero
└── Enemigo   (abstracta)  → Orco, Dragon
```

- **Criterio de herencia "es un":** un Guerrero *es un* Personaje y un Personaje *es un* Combatiente; un Orco *es un* Enemigo y un Enemigo *es un* Combatiente.
- **Elementos abstractos:** las clases `Combatiente`, `Personaje`, `Enemigo` y `Objeto`, y los métodos `calcularDaño()` (en `Combatiente`) y `usar(Personaje)` (en `Objeto`).
- Gracias al tipo base `Combatiente`, un personaje ataca a un enemigo y viceversa con el mismo método `atacar(Combatiente)`, **sin `instanceof` ni casting**.

### Fórmulas de ataque

| Tipo | Ataque | Recurso | Vida máxima |
|---|---|---|---|
| Guerrero | `fuerza + 2 × nivel` | — | 150 |
| Mago | `2 × poderMagico + nivel` | Gasta **15** de maná por hechizo (empieza con 50); sin maná suficiente, ataque = 0 | 120 |
| Arquero | `punteria + nivel` | Gasta 1 flecha por ataque (empieza con 10); sin flechas, ataque = 0 | 100 |
| Orco | `10 × nivel` | — | 80 |
| Dragón | `2 × 10 × nivel` (el doble que el Orco) | — | 170 |

A los personajes se les suma el **daño base del arma equipada**.

### Relaciones entre clases

| Relación | Tipo | Justificación |
|---|---|---|
| Personaje → Inventario | **Composición** (1 a 1) | El personaje crea su propio inventario en el constructor y no lo recibe de fuera. Cuando el personaje es eliminado, el inventario deja de existir (`inventario = null`). |
| Inventario → Objeto | **Agregación** (0..1 a 0..*) | Los objetos existen independientemente del inventario: cuando el inventario desaparece, sus objetos **caen al suelo** de la mazmorra y siguen existiendo. |
| Equipo → Personaje | **Agregación** (0..1 a 0..3) | Al disolver el equipo, los personajes siguen existiendo y pueden unirse a otro equipo. |
| Mazmorra → Objeto (suelo) | **Agregación** | El suelo guarda objetos que ya existían antes. |
| Mazmorra → RegistroCombate | **Composición** | Los registros del historial los crea la mazmorra y solo existen dentro de ella. |
| Mazmorra → Equipo, Enemigo | **Asociación** | La mazmorra recibe el equipo y los enemigos, pero no los crea. |
| Personaje → Arma | **Asociación** | El personaje tiene un arma equipada (o ninguna). |

### Polimorfismo

- **`calcularDaño()`**: cada subtipo tiene su propia fórmula.
- **`consumirRecurso()`** (patrón *Template Method*): `Combatiente.atacar` calcula el daño, lo aplica y llama a `consumirRecurso()`. Solo `Mago` (maná) y `Arquero` (flechas) lo sobrescriben.
- **`usar(Personaje)`**: cada objeto decide qué pasa al usarlo. El `Arma` se equipa y la `Pocion` cura y se consume. Así `Personaje.usarObjeto` no necesita saber de qué tipo es el objeto.
- **`atacar(objetivo, bonus)`**: `Personaje` lo sobrescribe para sumar el daño del arma.

### Sobrecarga 

`atacar` está sobrecargado en `Combatiente` (indicado en el Javadoc y con una nota en el diagrama):
- `atacar(Combatiente objetivo)`: ataque normal; delega en `atacar(objetivo, 0)`.
- `atacar(Combatiente objetivo, int bonus)`: suma un bonus al daño.

### Encapsulamiento

- Todas las listas se exponen como **solo lectura** (`Collections.unmodifiableList`): integrantes del equipo, objetos del inventario, historial, suelo y enemigos.
- `setEquipo` es de **paquete**: solo `Equipo` puede cambiar el equipo de un personaje, así la relación bidireccional nunca queda inconsistente.
- `RegistroCombate` es **inmutable**: clase `final`, atributos `final` y sin setters.

### Excepciones

| Situación | Excepción |
|---|---|
| Agregar un objeto que excede la capacidad del inventario (50 de peso) | `IllegalArgumentException` |
| Agregar un cuarto personaje a un equipo | `IllegalStateException` |
| Usar o agregar objetos cuando el personaje ya no tiene inventario | `IllegalStateException` |
| Usar un objeto que no está en el inventario | `IllegalStateException` |
| Curar a un combatiente muerto | `IllegalStateException` |
| Valores inválidos (nombre vacío, nivel ≤ 0, vida máxima ≤ 0, cantidades negativas, `null`) | `IllegalArgumentException` |

---

## Decisiones de diseño y ambigüedades

- **Costo del hechizo:** 15 de maná en lugar de 10, para que el Mago se quede sin maná en pocos ataques.
- **El arma no suma si el ataque base es 0:** si el Mago no tiene maná o el Arquero no tiene flechas, el ataque es 0 aunque tengan arma, tal como dice el enunciado.
- **El recurso solo se gasta si el ataque se realiza:** el maná y las flechas nunca quedan negativos.
- **Daño registrado:** el historial registra la vida que **realmente perdió** el objetivo. Por ejemplo, si un golpe de 39 alcanza a un enemigo con 15 de vida, se registran 15.
- **Orden de los combates:** en cada ronda ataca primero el equipo y después los enemigos. Cada uno ataca al **primer rival vivo**; si un rival muere, el siguiente ataque va al siguiente vivo.
- **Fin de la mazmorra:** termina cuando muere todo el equipo o todos los enemigos. `simular()` tiene un límite de **100 rondas** para evitar un ciclo infinito si nadie puede hacer daño.
- **Eliminación de un personaje:** se detecta en la Mazmorra justo después de cada ataque enemigo. El personaje suelta sus objetos (van al suelo), su inventario deja de existir y se le quita el arma equipada.
- **Uso de la poción en el Main:** el escenario usa su propio ciclo con `ejecutarRonda()` en lugar de `simular()`, para poder usar una poción **durante** el combate.

---

## Escenario de demostración (`Main`)

1. Crea un Guerrero, un Mago y un Arquero con sus armas y pociones, e intenta agregar un objeto que excede la capacidad del inventario (se captura la excepción).
2. Forma un equipo con los tres, intenta agregar un cuarto personaje (excepción) y crea una mazmorra con un Orco y un Dragón.
3. Simula la mazmorra por rondas usando una poción durante el combate. Un personaje es eliminado: se muestra que sus objetos cayeron al suelo y que su inventario ya no existe.
4. Disuelve el equipo, pasa a los sobrevivientes a un equipo nuevo e imprime el historial completo de combates.

## Pruebas unitarias

15 pruebas con JUnit 5 en `src/test/java`:

| Archivo | Qué prueba |
|---|---|
| `PersonajeTest` | Ataque de cada subtipo, Mago sin maná, Arquero sin flechas, el arma suma daño, `recibirDaño` no baja de 0, la poción no excede la vida máxima y se consume |
| `InventarioTest` | Rechaza objetos que exceden la capacidad; agregar y quitar actualiza el peso |
| `EquipoTest` | Rechaza el cuarto integrante, cambio de equipo, disolver conserva a los personajes |
| `MazmorraTest` | Registra atacante, objetivo y daño; al morir los objetos pasan al suelo; historial de solo lectura; al terminar se disuelve el equipo |

## Diagrama de clases

El diagrama UML está en [`diagrama.mmd`](diagrama.mmd), en formato Mermaid.
