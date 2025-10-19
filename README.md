# TPI — Programación II · Paciente ↔ Historia Clínica (1:1)

> **Tecnicatura de Programación a Distancia** · **Cátedra:** Programación II · **Docente:** Prof. Sofía Raia  
> **Tipo:** Trabajo Práctico Integrador (consola, Java 17, JDBC/MySQL, DAO + Service)

## 👥 Equipo

- **Matías Ariel Deluca** — Líder técnico / Arquitecto  
- **Luciano Demian Contreras** — DBA & DevOps  
- **Gastón Giorgio** — Backend (DAO/Service) & Testing  
- **Aldo Manfredi** — UI de consola / QA & Documentación  

> La organización detallada (roles, RACI, flujo de ramas) está en el Informe.

---

## 🧩 Descripción

Aplicación de **consola** que gestiona una relación **1→1** entre **Paciente** y **Historia Clínica**, aplicando:

- Java 17  
- JDBC + MySQL 8 (Connector/J)  
- Patrón **DAO + Service** (con **transacciones**)  
- Menú de consola (`AppMenu`) para ABMC y consultas

**Relación 1→1:** un `Paciente` posee una única `HistoriaClinica` (en BD se refuerza con `UNIQUE (paciente_id)` en la tabla `historia_clinica`).

---

## 🏗️ Estructura de paquetes (src/)

config/ # DatabaseConnection, lectura de db.properties
entities/ # Paciente, HistoriaClinica, GrupoSanguineo (enum)
dao/ # Interfaces: PacienteDao, HistoriaClinicaDao, GenericDao
dao/impl/ # Implementaciones JDBC de los DAO
service/ # Lógica de negocio y transacciones (PacienteService)
main/ # AppMenu (UI de consola) y Main

**UML:** ver `/docs/uml_paciente_hc_v5.svg` (y PNG si corresponde).

---

## 🧰 Requisitos

- **JDK 17** (o superior con compatibilidad 17)  
- **NetBeans 15+** (proyecto Ant)  
- **MySQL 8.x**  
- **MySQL Connector/J** — `mysql-connector-j-<version>.jar`

> En NetBeans: *Project → Properties → Libraries → Add JAR/Folder…* y **agregar el JAR del driver**.  
> Para ejecutar el JAR desde `dist/`, asegurarse de incluir el driver en `dist/lib` (NetBeans lo copia si el jar está referenciado en Libraries).

---

## 🗄️ Base de datos

Carpeta `sql/`:

- `01_create.sql` → crea **schema** `tpi_prog2` y tablas (`paciente`, `historia_clinica`, constraints 1→1).  
- `02_data.sql` → datos de ejemplo (opcional).

**Pasos:**

1) Ejecutar `01_create.sql` (Workbench/CLI).  
2) (Opcional) Ejecutar `02_data.sql`.  
3) Editar `src/config/db.properties`:

```properties
db.url=jdbc:mysql://localhost:3306/tpi_prog2?useSSL=false&serverTimezone=UTC
db.user=tu_usuario
db.password=tu_password
▶️ Ejecución (NetBeans)
Agregar MySQL Connector/J al proyecto (Libraries).

Clean and Build.

Run proyecto (clase principal main.Main).

Usar menú de consola para alta/listado/búsqueda/edición/baja.

Si aparece “No suitable driver”, verificar que el JAR del driver esté referenciado y volver a Clean and Build (NetBeans lo copiará a dist/lib/).

🧪 Casos de prueba sugeridos
Crear dos pacientes y asignar su Historia Clínica.

Buscar por DNI y verificar toString()/brief().

Actualizar grupo sanguíneo y antecedentes.

Baja lógica y verificación de flags.

Intentar duplicar DNI o nro_historia (debe fallar con mensaje controlado).

Validaciones de fecha/enums (GrupoSanguineo).

🧭 Uso del menú (atajos)
1. Alta de paciente + historia (operación atómica en Service).

2. Listar pacientes.

3. Buscar por DNI.

4. Editar Historia Clínica (antecedentes, medicación, observaciones, grupo sanguíneo).

5. Baja lógica de paciente.

0. Salir.

🔧 Troubleshooting
Unknown database 'tpi_prog2' → ejecutar 01_create.sql.

Table 'tpi_prog2.paciente' doesn’t exist → crear tablas (script 01) o revisar schema activo.

No suitable driver found → agregar Connector/J al proyecto (Libraries) y Clean & Build.

Errores de BOM (\ufeff) → guardar .java en UTF-8 sin BOM (NetBeans: Encoding = UTF-8).

JDK 17 warnings (-source/-target) → Project Properties → Build → Compiling → Source/Binary Format = JDK 17 (o --release 17).

🧱 Decisiones de diseño
DAO + Service: separación de persistencia/reglas (con transacciones).

Tell, Don’t Ask: la UI delega en PacienteService.

LocalDate ↔ java.sql.Date en DAO; Optional en búsquedas.

Baja lógica para no perder datos definitivamente.

🤝 Contribución (equipo)
Ramas: feature/dao-*, feature/service-*, feature/ui-*, chore/sql-*.

PRs con checklist: compila, tests OK, manejo de errores claro, revisión cruzada.

Commits: feat|fix|chore|docs(scope): resumen.

Issues: documentar casos y criterios de aceptación.

📄 Licencia
Uso académico — solo con fines educativos para Programación II.

