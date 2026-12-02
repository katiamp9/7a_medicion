# Guía de Jenkins para el Programa 7

Esta guía asume que Jenkins ya está instalado en tu computadora (normalmente en http://localhost:8080).

## 0. Antes de empezar
Jenkins ejecuta los comandos de tu máquina, así que necesita:
1. **JDK 17 o superior**. Verifica con `java -version`.
2. **Maven**. Verifica con `mvn -version`. Si no lo tienes, descárgalo de https://maven.apache.org y agrega su carpeta `bin` al PATH.
3. **Git** (solo para la Opción A). Verifica con `git --version`.
4. Internet la primera vez: Maven descarga JUnit y sus plugins.

> Si instalaste Java o Maven con Jenkins ya abierto, **reinicia el servicio de Jenkins** para que tome el nuevo PATH.

## 1. Primer acceso a Jenkins
1. Abre http://localhost:8080.
2. Si te pide la contraseña inicial, está en el archivo que Jenkins te indica en pantalla
   (en Windows normalmente `C:\ProgramData\Jenkins\.jenkins\secrets\initialAdminPassword`;
   en Linux `/var/lib/jenkins/secrets/initialAdminPassword`).
3. Elige **Install suggested plugins** (incluye Pipeline, Git y JUnit, que son los que necesitamos).
4. Crea tu usuario administrador.

## 2. (Opcional) Configurar JDK y Maven dentro de Jenkins
Solo si `java` y `mvn` NO están en el PATH del servicio de Jenkins:
1. **Manage Jenkins > Tools**.
2. En **JDK installations** agrega uno con nombre `JDK17` y la ruta de tu JDK (JAVA_HOME).
3. En **Maven installations** agrega uno con nombre `Maven3` (puedes marcar "Install automatically").
4. En el `Jenkinsfile` descomenta el bloque `tools { ... }` con esos mismos nombres.

## 3. Opción A (recomendada): Pipeline con el Jenkinsfile
Jenkins lee el `Jenkinsfile` desde un repositorio Git. No hace falta GitHub: sirve un repositorio local.

1. Descomprime el zip y, dentro de la carpeta `psp7-regression`, ejecuta:
   ```
   git init
   git add .
   git commit -m "Programa 7"
   git branch      # anota el nombre de la rama: master o main
   ```
2. En Jenkins: **New Item** > nombre `psp7-regression` > **Pipeline** > **OK**.
3. En la sección **Pipeline**:
   - **Definition**: `Pipeline script from SCM`
   - **SCM**: `Git`
   - **Repository URL**: la ruta de la carpeta, por ejemplo `C:/Users/TuUsuario/psp7-regression` (Windows)
     o `/home/tuusuario/psp7-regression` (Linux/macOS)
   - **Branch Specifier**: `*/master` o `*/main`, según el paso 1
   - **Script Path**: `Jenkinsfile`
4. **Save** y luego **Build Now**.

El pipeline ejecuta tres etapas: **Compilar**, **Pruebas unitarias** (mvn test) y **Ejecutar programa**.

## 4. Opción B (más simple, sin Git): Proyecto Freestyle
1. **New Item** > nombre `psp7-regression-freestyle` > **Freestyle project** > **OK**.
2. **General > Advanced > Use custom workspace**: escribe la ruta de la carpeta descomprimida.
3. **Build Steps > Add build step**:
   - Windows: **Execute Windows batch command** con `mvn -B clean test`
   - Linux/macOS: **Execute shell** con `mvn -B clean test`
4. **Post-build Actions > Publish JUnit test result report**: `target/surefire-reports/*.xml`
5. **Save** y **Build Now**.

## 5. Cómo leer los resultados
- **Console Output** (en el build, menú izquierdo): el log completo. Debe terminar en `Finished: SUCCESS`.
- **Test Result**: lista de las 38 pruebas. Todas deben estar en verde (0 fallos).
- **Stage View** (solo Opción A): las etapas con su tiempo; verde = pasó, rojo = falló.
- **Build Artifacts**: `resultados.txt`, `resultados6.txt` y `resultados7.txt` (tablas de resultados).
- Para tu reporte, toma capturas de **Test Result** y de **Console Output**.

## 6. Problemas comunes
| Síntoma | Causa y solución |
|---|---|
| `'mvn' is not recognized` / `mvn: command not found` | Maven no está en el PATH del servicio de Jenkins. Agrégalo y reinicia Jenkins, o usa la sección 2. |
| `invalid target release: 17` | Tu JDK es anterior a 17. Instala JDK 17+ o cambia `maven.compiler.source/target` en `pom.xml`. |
| `couldn't find any revision to build` o `Couldn't find any revision` | El **Branch Specifier** no coincide con tu rama (`master` vs `main`). |
| `detected dubious ownership in repository` | Ejecuta `git config --global --add safe.directory "*"` con el usuario que corre Jenkins. |
| `No test report files were found` | Las pruebas no corrieron: revisa antes el error de compilación en Console Output. |
| Falla al descargar dependencias | Sin Internet o con proxy. Configura el proxy de Maven en `settings.xml`. |

## 7. (Opcional) Que se ejecute solo
En la configuración del job, **Build Triggers > Poll SCM** con `H/5 * * * *` revisa cada 5 minutos si hay commits nuevos y corre el pipeline.
