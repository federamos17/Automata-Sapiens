# Autómata-Sapiens 🧠🤖

**Autómata-Sapiens** es un mini-lenguaje estructurado de programación con soporte nativo de orientación a objetos e interfaz gráfica personalizada, desarrollado para el Trabajo Práctico Integrador de la cátedra **Teoría de la Computación (2026)** en la **Universidad Nacional de Misiones (UNaM)**.

---

## 🚀 Características del Lenguaje
- **Sintaxis en Español:** Diseñado con palabras clave nativas (`Inicio`, `Si`, `Mientras`, `Mostrar`).
- **Paradigma Híbrido:** Control de flujo secuencial/estructurado con instanciación de estructuras de datos abstractas predefinidas (`Pila`, `Lista`, `Vector`, `Arbol`) a través de la instrucción `Nuevo`.
- **Manejo Estricto de Expresiones:** Jerarquía aritmética explícita de operadores y asignaciones matemáticas no incrementales.

---

## 🛠️ Arquitectura del Compilador
El sistema opera en un pipeline de ejecución en memoria de dos pasadas bajo demanda:
1. **Analizador Léxico (JFlex 1.9.1):** Traduce las macros de expresiones regulares en un Autómata Finito Determinista (AFD) para validar tokens y capturar coordenadas físicas.
2. **Analizador Sintáctico (Java CUP 11b):** Procesa la tira de tokens mediante un parser Bottom-Up de tipo LALR(1) basado en una Gramática Libre de Contexto (GLC) en formato BNF.
3. **Gestión de Errores:** Sobreescritura del método nativo `syntax_error` para el tracking y reporte en tiempo real de fila y columna exacta ante anomalías de código.

---

## 💻 Entorno Gráfico (Mini IDE)
El compilador cuenta con un entorno interactivo ejecutable desarrollado nativamente en **Java Swing** que provee:
- Editor de código fuente en texto plano.
- Panel de control de compilación instantánea de hilos.
- Consola integrada con volcado de tokens analizados e informes inteligentes en color de veredictos sintácticos.

---

## 👥 Integrantes
- Ramos, Federico
- Nuñez, Gabriel

---
