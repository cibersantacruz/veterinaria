# Bitácora de uso de GitHub Copilot

## 1. Extracción de requerimientos

**Prompt:** “Eres un programador junior, que solo ha visto los temas de abstraccion, herencia y array y arraylist, en base a esos conocimientos quiero que me ayudes haciendo los requerimientos funcionales del programa, quiero que leas todo lo que tiene el archivo y basate en eso para hacer los requerimientos, ahorita solo haz eso, el codigo ya te explico mas despues como lo debemo shacer”

**Qué se corrigió o aclaró:** Se pidió trabajar primero solo en los requerimientos y leer el brief completo, sin adelantar la programación. Al revisar el resultado, se añadió la búsqueda de pacientes por número de ficha y se dejó indicado que la entrevista no proporciona el teléfono de Tambor.

## 2. Implementación del programa

**Prompt:** “ahora con los requerimientos ya listos, quiero que hagas el codigo en base a ello y tambien con lo que piede el docuemento, sin olvidar los conocimientos que te asignè al inicio”

**Qué se corrigió o aclaró:** Se verificó el cobro, la asignación consecutiva de fichas, la búsqueda por dueño y el bloqueo de turnos ocupados. También se ajustó el formato monetario para que siempre muestre punto decimal y dos centavos, y se probó la compilación con los comandos de entrega del documento.

## 3. Separación por paquetes e interfaz gráfica

**Prompt:** “Ahora quiero que pongas las clases en paquetes, modelo, negocio y interfaz. En interfaz quiero que me hagas una bonita interfaz, que este bien estructurada y que vaya de acurdo a los requerimientos funcionales. Quiero que se vea limpia a la vista y ordenada. Que sea faciul de utilizar”

**Qué se corrigió o aclaró:** Se organizaron las clases en los paquetes `modelo`, `negocio` e `interfaz` y se cambió la consola por una interfaz gráfica. Como cambió la forma de iniciar el programa, también se actualizaron las instrucciones de compilación y ejecución en `requirements.md`.

## 4. Mejora de visibilidad de los botones

**Prompt:** “Los botones de inicio como pacientes, agenda, atender y cobrar, resumen del dia: dentro de cada opcion del menù el color de las letras de los botones no se logra observar debido a que es blanco, quieor que le cambies a un color negro”

**Aclaración posterior:** “Pero cambie el color de la letra de todos los botones, porqu ene ninguno se lograba ver”

**Qué se corrigió:** La primera modificación cambió el texto del menú lateral. Después de la aclaración, se puso texto negro también en los botones de acción y búsqueda y en los botones de los turnos, incluidas sus etiquetas de disponibilidad y ocupación.

## 5. Diagrama de clases

**Prompt:** “Haz un diagrama de clases sencillo en el que se evidencie todas las clasesy paquetes con sus respectivas relaciones (imagen)”

**Aclaración posterior:** “en el diagrama quiero que pongas bien las felchas sin que se atravesen a los recuadros, quiero que no este amontonado y se logre visualizar bien”

**Qué se corrigió:** Se creó `diagrama_clases.svg` con las clases y paquetes del proyecto. Después, se reorganizaron las rutas y etiquetas de las relaciones para que las flechas no se crucen con los recuadros y el diagrama sea más legible.
