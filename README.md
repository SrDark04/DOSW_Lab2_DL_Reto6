# Reto 6 - Sistema de Soporte Técnico con Patrón Chain of Responsibility

## Descripción del Proyecto

Sistema de gestión de tickets de soporte técnico que implementa el **Patrón de Diseño Chain of Responsibility** (Cadena de Responsabilidad). El sistema permite escalar automáticamente los tickets entre diferentes niveles de técnicos según la complejidad y prioridad del problema.

Este proyecto forma parte del **Laboratorio 2 - DOSW 401**, específicamente el **Reto 6**, donde se aplican patrones de diseño comportamentales para resolver problemas del mundo real.

---

## Autores

- **Roger Mauricio Duran Guacaneme**
- **Camilo Alfonso Leon Acosta**

---

## Patrón de Diseño Implementado

### Chain of Responsibility (Cadena de Responsabilidad)

Este patrón permite que múltiples objetos manejen una solicitud sin que el emisor necesite conocer qué objeto la procesará. Cada handler puede procesar la solicitud o pasarla al siguiente handler en la cadena.

**Ventajas del patrón:**
- Bajo acoplamiento entre emisor y receptor
- Flexibilidad en la asignación de responsabilidades
- Facilita agregar o modificar handlers sin afectar el código cliente
- Implementa el principio de responsabilidad única

---

## Estructura del Proyecto

```
HablaConSoporteTecnico/
├── pom.xml
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── DuranLeon/
│   │               └── Reto6/
│   │                   ├── App.java
│   │                   ├── Tecnico.java
│   │                   ├── TecnicoBasico.java
│   │                   ├── TecnicoIntermedio.java
│   │                   ├── TecnicoAvanzado.java
│   │                   ├── Ticket.java
│   │                   ├── Nivel.java
│   │                   └── Prioridad.java
│   └── test/
│       └── java/
│           └── com/
│               └── DuranLeon/
│                   └── Reto6/
│                       └── AppTest.java
└── target/
    └── classes/
        └── com/
            └── DuranLeon/
                └── Reto6/
```

---

## Requisitos del Sistema

- **Java**: JDK 11 o superior
- **Maven**: 3.6 o superior
- **Sistema Operativo**: Windows, Linux o macOS

---

## Instalación y Configuración

1. **Navegar al directorio del proyecto**
   ```bash
   cd HablaConSoporteTecnico
   ```

2. **Verificar la instalación de Maven**
   ```bash
   mvn --version
   ```

3. **Limpiar y compilar el proyecto**
   ```bash
   mvn clean compile
   ```

---

## Ejecución del Proyecto

### Opción 1: Usando Maven (Recomendado)
```bash
mvn exec:java -Dexec.mainClass="com.DuranLeon.Reto6.App"
```

### Opción 2: Compilar y Ejecutar
```bash
mvn clean compile exec:java -Dexec.mainClass="com.DuranLeon.Reto6.App"
```

### Opción 3: Ejecutar con Java directamente
```bash
mvn compile
java -cp "target/classes" com.DuranLeon.Reto6.App
```

---

## Funcionamiento del Sistema

### Componentes Principales

#### 1. **Ticket** (Solicitud)
Representa un ticket de soporte con:
- **Descripción**: Descripción del problema
- **Nivel**: BASICO, INTERMEDIO o AVANZADO
- **Prioridad**: BAJA (1), MEDIA (2) o ALTA (3)
- **Estado**: Resuelto o pendiente

#### 2. **Tecnico** (Handler Abstracto)
Clase abstracta que define:
- El siguiente técnico en la cadena
- Método abstracto `procesarTicket()`

#### 3. **Técnicos Concretos** (Handlers Concretos)

##### TecnicoBasico
- **Puede resolver**: Tickets de nivel BASICO con prioridad BAJA o MEDIA
- **Escala**: Si no puede resolver, pasa al Técnico Intermedio

##### TecnicoIntermedio
- **Puede resolver**: Tickets de nivel INTERMEDIO con cualquier prioridad
- **Escala**: Si no puede resolver, pasa al Técnico Avanzado

##### TecnicoAvanzado
- **Puede resolver**: Tickets de nivel AVANZADO o con prioridad ALTA
- **Última instancia**: No escala, resuelve o marca como pendiente

### Flujo de Procesamiento

```
Ticket → TecnicoBasico → TecnicoIntermedio → TecnicoAvanzado
           ↓                   ↓                    ↓
        Resuelve           Resuelve             Resuelve
           o                   o                    o
        Escala             Escala              Pendiente
```

---

## Ejemplo de Salida

```
Ticket 1: Técnico Básico resolvió el problema.
Ticket 2: Técnico Básico no pudo resolver.
Ticket 2: Técnico Intermedio resolvió el problema.
Ticket 3: Técnico Básico no pudo resolver.
Ticket 3: Técnico Intermedio no pudo resolver.
Ticket 3: Técnico Avanzado resolvió el problema.
Ticket 4: Técnico Básico no pudo resolver.
Ticket 4: Técnico Intermedio no pudo resolver.
Ticket 4: Técnico Avanzado resolvió el problema.

--- Estadísticas ---
Tickets resueltos:
Básico: 2
Intermedio: 1
Avanzado: 1
Tickets pendientes: 0
Promedio de prioridad de tickets resueltos: 2.25
```

---

## Estadísticas Implementadas

El sistema genera estadísticas usando **Java Streams**:

1. **Tickets resueltos por nivel**: Conteo de tickets procesados por cada tipo de técnico
2. **Tickets pendientes**: Cantidad de tickets sin resolver
3. **Promedio de prioridad**: Promedio de prioridad de los tickets resueltos

---

## Casos de Prueba

El sistema incluye 4 tickets de ejemplo:

| # | Descripción | Nivel | Prioridad | Resuelto por |
|---|-------------|-------|-----------|--------------|
| 1 | Problema con login | BASICO | BAJA | Técnico Básico |
| 2 | Error crítico en instalación | INTERMEDIO | ALTA | Técnico Intermedio |
| 3 | Caída del servidor | AVANZADO | MEDIA | Técnico Avanzado |
| 4 | Problema de facturación | BASICO | ALTA | Técnico Avanzado |

---

## Diagrama de Clases

```
┌─────────────────┐
│    Ticket       │
├─────────────────┤
│ - descripcion   │
│ - nivel         │
│ - prioridad     │
│ - resuelto      │
└─────────────────┘
        ↑
        │ usa
        │
┌─────────────────┐
│  <<abstract>>   │
│    Tecnico      │
├─────────────────┤
│ # siguiente     │
├─────────────────┤
│ + setSiguiente()│
│ + procesarTicket()│
└─────────────────┘
        △
        │ hereda
    ┌───┴───┬──────────┐
    │       │          │
┌─────┐ ┌─────┐ ┌──────────┐
│Básico│ │Inter│ │ Avanzado │
└─────┘ └─────┘ └──────────┘
```

---

## Tecnologías Utilizadas

- **Lenguaje**: Java 11
- **Build Tool**: Apache Maven 3.x
- **Paradigma**: Programación Orientada a Objetos
- **Patrón**: Chain of Responsibility (Cadena de Responsabilidad)
- **APIs**: Java Streams, Collections

---

## Conceptos de POO Aplicados

1. **Abstracción**: Clase abstracta `Tecnico`
2. **Herencia**: Técnicos concretos heredan de `Tecnico`
3. **Polimorfismo**: Método `procesarTicket()` sobrescrito
4. **Encapsulamiento**: Atributos privados con getters/setters
5. **Enums**: `Nivel` y `Prioridad` para tipos seguros

---

## Aprendizajes del Proyecto

- Implementación práctica del patrón Chain of Responsibility
- Diseño de sistemas escalables y mantenibles
- Uso de Java Streams para procesamiento de datos
- Aplicación de principios SOLID
- Gestión de dependencias con Maven

---

## Referencias

- **Patrón Chain of Responsibility**: Gang of Four - Design Patterns
- **Laboratorio 2 DOSW 401**: Documento de especificación del proyecto
- **Java Design Patterns**: https://refactoring.guru/design-patterns/chain-of-responsibility

---

## Licencia

Este proyecto es parte de un trabajo académico para el curso DOSW 401.

---

## Contacto

Para consultas sobre el proyecto, contactar a los autores:
- Roger Mauricio Duran Guacaneme
- Camilo Alfonso Leon Acosta

---

**Universidad**: Escuela Colombiana de Ingeniería Julio Garavito  
**Curso**: DOSW 401  
**Laboratorio**: 2 - Reto 6  
**Fecha**: Febrero 2026
