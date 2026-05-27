*Tarea integradora-Sistema de gestion personal para clinica privada

*Descripción: 
-Este sistema fue desarrollado para gestionar el registro y control de personal de una clinica privada(un ejercicio de simulacion de clinica). 
-El sistema permite: 

1.-Registrar médicos
2.-Registrar administrativos
3.-Mostrar empleados
4.-Buscar por cédula
5.-Reemplazar información
6.-Eliminar registros
7.-Calcular pagos
8.-Mostrar estadísticas

*Conceptos aplicados:
-Se aplico herencia mediante la superclase o clase padre "Empleado", de la cual heredan las clasaes hijas "Medico" y "Adminsitrativo". 
-Esto permitio que se puedan reutilizar atributos comunes como: cedula, nombre, edad, telefono y correo. 

*Encapsulamiento:
-Los atributos fueron declarados como privados, todos ellos, para porteger la informacion y controlar su acceso.
-Por ejemplo se utilizo "getCedula()".

*Polimorfismo:
-El polimorfismo se evidencia mediante "ArrayList<Empleado>", que permitio almacenar objetos de tipo medico y administrativo en una sola lista. 
-Ademas se ejcutarpon metodos sobreescritos como: 

1.- mostrarInfo()
2.- calcularPago()

*Excepciones:
-Se implemento manejo de excepciones usando el bloque "try-catch" para manejar los posibles errores que se presentarian en el menu y las conversiones.

*Conversiones: 
-Se aplicaron conversiones de datos con: Integer.parseInt() y Double.parsedouble().
-Dichas conversiones permitieron transformar texto ingresado por teclado en valores numericos. 

*Validaciones: 
-Se implementaron validaciones para 3 escenarios: 

1.- Detectar opciones invalidas en el menu. 
2.- Validar busquedas inexistentes.
3.- Controlar registros, reemplazos y eliminaciones. 

*Nombre del autor: Esteban Rodriguez
