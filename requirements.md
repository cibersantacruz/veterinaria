# Requerimientos funcionales

## Alcance del programa

La aplicación de escritorio ayudará a la Clínica Veterinaria San Roque a registrar pacientes, administrar los turnos de atención y cobrar consultas y vacunas durante el día. Atenderá únicamente perros, gatos y conejos.

## Requerimientos

- **RF01. Registrar pacientes:** El sistema permitirá registrar un paciente con nombre del animal, especie, edad en años, peso en kilos, nombre del dueño y teléfono.
- **RF02. Asignar número de ficha:** Al registrar cada paciente, el sistema le asignará automáticamente un número consecutivo, comenzando por el 1. La persona usuaria no ingresará este número.
- **RF03. Aceptar especies atendidas:** El sistema permitirá registrar perros, gatos y conejos. No registrará animales de otras especies.
- **RF04. Validar datos del paciente:** El sistema impedirá guardar un paciente con edad negativa o peso igual o menor que cero.
- **RF05. Consultar pacientes:** El sistema permitirá mostrar todos los pacientes registrados, buscar las mascotas asociadas al nombre de un dueño y buscar un paciente por su número de ficha.
- **RF06. Mostrar turnos disponibles:** El sistema permitirá consultar qué turnos están libres dentro del horario establecido: uno cada hora, desde las 9:00 a. m. hasta las 4:00 p. m.
- **RF07. Evitar turnos duplicados:** El sistema permitirá asignar como máximo un paciente a cada turno y no ofrecerá como disponible un turno que ya esté ocupado.
- **RF08. Registrar atención y cobro:** El sistema permitirá seleccionar un paciente y un turno disponible, registrar la atención y calcular el cobro en una sola operación.
- **RF09. Registrar vacunas:** Durante el cobro, el sistema permitirá registrar de cero a tres vacunas para la atención.
- **RF10. Calcular el valor de la consulta:** El sistema cobrará $25.00 por consulta de perro, $20.00 por consulta de gato y $18.00 por consulta de conejo.
- **RF11. Aplicar recargo a perros grandes:** Si un perro pesa más de 25 kilos, el sistema agregará $5.00 al valor de su consulta. No aplicará este recargo a gatos ni conejos, sin importar su peso.
- **RF12. Aplicar descuento por edad:** Si el paciente tiene 10 años o más, el sistema aplicará un descuento del 15 % únicamente al valor de la consulta.
- **RF13. Calcular y mostrar el cobro detallado:** El sistema cobrará $12.00 por cada vacuna y mostrará el valor de la consulta, el valor de las vacunas y el total, en dólares con centavos. El descuento no se aplicará al valor de las vacunas.
- **RF14. Mostrar resumen del día:** El sistema permitirá consultar el total recaudado, el número total de atenciones, el número de atenciones de perros, gatos y conejos, y la cantidad total de vacunas aplicadas.
- **RF15. Mantener la navegación activa:** El sistema presentará opciones claras para navegar entre sus secciones. Si no se encuentra un paciente por su número de ficha, mostrará un aviso y continuará funcionando. El programa finalizará cuando se cierre la ventana.
- **RF16. Cargar pacientes de prueba al iniciar:** El sistema iniciará con estos pacientes registrados:
  - Ficha 1: Firulais, perro, 12 años, 30 kg; dueño Andrés Mora; teléfono 0991234567.
  - Ficha 2: Misha, gata, 3 años, 4.5 kg; dueña Carla Vega; teléfono 0987654321.
  - Ficha 3: Tambor, conejo, 2 años, 1.8 kg; dueña Carla Vega. No se especificó su teléfono en la entrevista.
  - Ficha 4: Rocky, perro, 4 años, 12 kg; dueño Pedro Ruiz; teléfono 0975551234.

## Fuera del alcance

- Enviar recordatorios por WhatsApp.
- Ofrecer servicios de baño o peluquería.
- Emitir facturas electrónicas.
- Guardar pacientes, turnos o cobros después de cerrar el programa; la información solo necesita estar disponible mientras el programa está abierto.
- Registrar o atender especies distintas de perros, gatos y conejos.

## Organización y ejecución

Las clases se organizan en los paquetes `modelo`, `negocio` e `interfaz`. Desde la carpeta `src`, compilar y ejecutar con:

```text
javac interfaz\Main.java
java interfaz.Main
```
