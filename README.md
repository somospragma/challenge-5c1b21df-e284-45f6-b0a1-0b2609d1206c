# Creación de un Microservicio de Gestión de Productos

Tu tarea es desarrollar un microservicio para una plataforma de e-commerce. Este microservicio se encargará de la gestión de productos, permitiendo su registro, actualización y consulta. El sistema debe manejar variables de entorno para configuración, registrar logs para monitoreo y conectarse a una base de datos para persistir los datos de los productos.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Desarrollo de Microservicios |
| **Nivel** | junior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 3-4 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: Un IDE o editor de código.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Verifica que el proyecto arranca sin errores.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Definición del Dominio y Requisitos

**Objetivo:** Entender las necesidades del sistema y definir los requisitos funcionales y no funcionales.

**Tiempo estimado:** 30 minutos

**Instrucciones:**

- Identifica las funcionalidades que debe tener el microservicio de gestión de productos.
- Define las reglas de negocio para el registro y actualización de productos (por ejemplo, validación de campos, restricciones de negocio).
- Considera las variables de entorno necesarias para la configuración del microservicio.

**Entregable:** Documento de requisitos funcionales y no funcionales para el microservicio.

<details>
<summary>Pistas de conocimiento</summary>

- Piensa en los atributos necesarios para un producto (nombre, precio, descripción, categoría, etc.).
- Reflexiona sobre las validaciones necesarias para evitar datos inconsistentes.

</details>

### Fase 2: Implementación del Enrutamiento y Manejo de Variables de Entorno

**Objetivo:** Implementar el enrutamiento del microservicio y configurar las variables de entorno.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Define las rutas necesarias para el registro, actualización y consulta de productos.
- Configura las variables de entorno para la conexión a la base de datos y otros parámetros de configuración.

**Entregable:** Microservicio con enrutamiento y variables de entorno configuradas.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda que las variables de entorno deben ser utilizadas para almacenar información sensible y configuración del sistema.
- Piensa en cómo organizar las rutas para que sean intuitivas y fáciles de mantener.

</details>

### Fase 3: Implementación de Logs y Conexión a Base de Datos

**Objetivo:** Implementar el registro de logs y la conexión a la base de datos utilizando JPA.

**Tiempo estimado:** 1 hora 30 minutos

**Instrucciones:**

- Configura el registro de logs para el microservicio.
- Establece la conexión a la base de datos utilizando JPA y define las entidades necesarias para representar los productos.

**Entregable:** Microservicio con logs configurados y conexión a base de datos utilizando JPA.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda que los logs son importantes para el monitoreo y la depuración del sistema.
- Piensa en cómo definir las entidades JPA para representar los productos de manera eficiente.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es un microservicio y por qué se utilizan en sistemas distribuidos?
- **paraQueSirve**: ¿Para qué sirve el enrutamiento en un microservicio?
- **comoSeUsa**: ¿Cómo se utiliza JPA para la persistencia de datos en un microservicio?
- **erroresComunes**: ¿Cuáles son los errores comunes al configurar variables de entorno en un microservicio?
- **queDecisionesImplica**: ¿Qué decisiones implica la elección de un framework para el desarrollo de microservicios?

## Criterios de Evaluacion

- Definición de requisitos funcionales y no funcionales para el microservicio.
- Implementación del enrutamiento y configuración de variables de entorno.
- Configuración de logs y conexión a base de datos utilizando JPA.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
