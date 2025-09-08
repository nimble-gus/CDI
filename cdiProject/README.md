# CDI To-Do List Application

Una aplicación web sencilla construida con JSF/PrimeFaces que demuestra el uso de inyección de dependencias (CDI) y el manejo de scopes para controlar el ciclo de vida de los beans.

## Características

- ✅ **Gestión de tareas**: Agregar, completar y eliminar tareas
- ✅ **Interfaz moderna**: Construida con PrimeFaces y componentes AJAX
- ✅ **Inyección de dependencias**: Uso de CDI con `@Inject` y `@Named`
- ✅ **Scopes de CDI**: `@SessionScoped` para el controlador y `@ApplicationScoped` para servicios
- ✅ **Notificaciones**: Mensajes emergentes con Growl
- ✅ **Filtros**: Ver todas las tareas, solo pendientes o solo completadas
- ✅ **Estadísticas**: Contador de tareas y barra de progreso

## Arquitectura

### Capas de la aplicación:

1. **Modelo** (`com.example.model`)
   - `Task`: Entidad que representa una tarea

2. **Repositorio** (`com.example.repository`)
   - `TaskRepository`: Almacenamiento en memoria con `@ApplicationScoped`

3. **Servicio** (`com.example.service`)
   - `TaskService`: Lógica de negocio con `@ApplicationScoped`

4. **Controlador** (`com.example.controller`)
   - `TaskController`: Controlador JSF con `@SessionScoped` y `@Named`

5. **Vista** (`src/main/webapp`)
   - `index.xhtml`: Interfaz JSF/PrimeFaces

## Tecnologías utilizadas

- **Java 11**
- **JSF 2.4** - JavaServer Faces
- **PrimeFaces 12.0** - Componentes UI
- **CDI 2.0** - Contexts and Dependency Injection
- **Weld 3.1.9** - Implementación de CDI
- **Maven** - Gestión de dependencias
- **WildFly** - Servidor de aplicaciones

## Configuración

### Archivos de configuración:

- `pom.xml`: Dependencias Maven
- `web.xml`: Configuración de JSF y CDI
- `beans.xml`: Configuración de CDI

## Uso de CDI

### Inyección de dependencias:
```java
@Inject
private TaskService taskService;
```

### Scopes utilizados:
- `@SessionScoped`: Para el controlador (mantiene estado durante la sesión)
- `@ApplicationScoped`: Para servicios y repositorio (compartido entre sesiones)

### Exposición a JSF:
```java
@Named("taskController")
@SessionScoped
public class TaskController implements Serializable {
    // ...
}
```

## Componentes PrimeFaces utilizados

- `p:inputText`: Campo de entrada para nueva tarea
- `p:commandButton`: Botones de acción
- `p:growl`: Notificaciones emergentes
- `p:card`: Tarjetas para organizar contenido
- `p:progressBar`: Barra de progreso de completado
- `p:selectOneMenu`: Menú de filtros
- `p:ajax`: Actualizaciones AJAX

## Despliegue

1. **Compilar el proyecto**:
   ```bash
   mvn clean package
   ```

2. **Desplegar en WildFly**:
   - Copiar el archivo `target/cdiProject.war` al directorio `deployments` de WildFly
   - O usar la consola de administración de WildFly

3. **Acceder a la aplicación**:
   - URL: `http://localhost:8080/cdiProject/`

## Funcionalidades implementadas

### ✅ Requisitos técnicos cumplidos:

1. **CDI (@Named)**: ✅ Controlador expuesto con `@Named("taskController")`
2. **Servicio y Repositorio**: ✅ `TaskService` y `TaskRepository` implementados
3. **Inyección con @Inject**: ✅ Servicio inyectado en el controlador
4. **@SessionScoped**: ✅ Controlador con scope de sesión
5. **Componentes PrimeFaces**: ✅ `p:inputText`, `p:commandButton`, `p:growl`
6. **Configuración**: ✅ `beans.xml`, `web.xml`, `pom.xml` configurados

### ✅ Funcionalidades de la aplicación:

1. **Agregar tareas**: ✅ Formulario con validación
2. **Visualizar tareas**: ✅ Lista interactiva con información detallada
3. **Completar tareas**: ✅ Toggle de estado con botón
4. **Eliminar tareas**: ✅ Botón de eliminación con confirmación
5. **Filtrar tareas**: ✅ Ver todas, pendientes o completadas
6. **Notificaciones**: ✅ Mensajes Growl para todas las acciones
7. **Estadísticas**: ✅ Contadores y barra de progreso
8. **AJAX**: ✅ Actualizaciones sin recargar la página

## Estructura del proyecto

```
cdiProject/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── example/
        │           ├── controller/
        │           │   └── TaskController.java
        │           ├── model/
        │           │   └── Task.java
        │           ├── repository/
        │           │   └── TaskRepository.java
        │           └── service/
        │               └── TaskService.java
        └── webapp/
            ├── index.jsp
            ├── index.xhtml
            └── WEB-INF/
                ├── beans.xml
                └── web.xml
```

## Demostración de conceptos CDI

Este proyecto demuestra efectivamente:

1. **Inyección de dependencias**: El `TaskController` recibe el `TaskService` mediante `@Inject`
2. **Ciclo de vida con scopes**: 
   - `@SessionScoped` mantiene el estado del controlador durante la sesión del usuario
   - `@ApplicationScoped` permite que el servicio y repositorio sean compartidos entre sesiones
3. **Separación de responsabilidades**: Cada capa tiene su responsabilidad específica
4. **Configuración declarativa**: Uso de anotaciones para configurar el comportamiento

La aplicación está lista para ser desplegada en WildFly y demuestra un uso correcto de CDI en una aplicación web JSF/PrimeFaces.
