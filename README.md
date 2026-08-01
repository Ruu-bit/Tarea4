Este proyecto consiste en la creación de un sistema de login y registro de usuarios desarrollado en Java utilizando Swing para la creación de la interfaz gráfica y MySQL como base de datos para almacenar la información.

La aplicación permite que los usuarios puedan ingresar mediante un nombre de usuario y contraseña registrados previamente. Cuando los datos ingresados son correctos, la ventana de login se cierra y se muestra una pantalla principal donde se puede visualizar la información de los usuarios registrados.

El sistema cuenta con un proceso de registro donde se solicitan los datos personales del usuario como nombre, apellido, número de teléfono y correo electrónico. Después se permite crear un nombre de usuario y una contraseña junto con su confirmación, realizando validaciones para evitar campos vacíos y comprobar que ambas contraseñas coincidan antes de guardar los datos.

En la pantalla principal se desarrolló una administración de usuarios que permite agregar nuevos registros, actualizar información existente y eliminar usuarios. También cuenta con la opción de cerrar sesión, permitiendo regresar nuevamente a la ventana de login.

Para la conexión y manejo de la información se utilizó MySQL mediante JDBC. La base de datos almacena los datos de cada usuario y dentro del proyecto se incluye un archivo BaseDatos.sql con la estructura necesaria para crear la base de datos y la tabla utilizada por la aplicación.

Las tecnologías utilizadas para el desarrollo de este proyecto fueron Java, Swing, AWT, Eclipse IDE, MySQL, JDBC, Git y GitHub como herramienta para almacenar y controlar las versiones del proyecto.
