# PruebasUnitariasSmartWallet 
## Nombre: Saul Tualombo
Guía de Ejecución de Pruebas Unitarias con Maven 🚀

Este documento detalla el proceso de configuración y ejecución de las pruebas unitarias para el proyecto PruebasUnitariasSmartWallet utilizando Apache Maven en un entorno Windows/PowerShell.

🛠️ 1. Configuración del Entorno

Antes de compilar o probar el proyecto, es necesario asegurarse de que las herramientas de línea de comandos estén disponibles en la sesión actual.

Agrega la ruta de los binarios de Maven a tus variables de entorno (específico para la sesión actual de PowerShell) y verifica la instalación:

# Agregar Maven al PATH
$env:Path += ";C:\Program Files\Apache\apache-maven-3.9.15\bin"

# Verificar la versión instalada
mvn -v


Salida esperada:

Apache Maven 3.9.15
Maven home: C:\Program Files\Apache\apache-maven-3.9.15
Java version: 23, vendor: Oracle Corporation
OS name: "windows 11", arch: "amd64"


⚠️ 2. Solución de Problemas Comunes (Falta de POM)

Si intentas ejecutar Maven fuera del directorio del proyecto, obtendrás un error BUILD FAILURE.

[ERROR] The goal you specified requires a project to execute but there is no POM in this directory...


¿Por qué ocurre? Maven requiere un archivo pom.xml (Project Object Model) en la raíz del directorio donde se ejecuta el comando para saber qué dependencias descargar y cómo compilar el proyecto.

🏃 3. Ejecución de las Pruebas

Para ejecutar las pruebas correctamente, navega hasta el directorio raíz del proyecto donde se encuentra el archivo pom.xml y ejecuta el ciclo de pruebas:

# Navegar al directorio del proyecto
cd ".\Desktop\Programas de Estudio\PruebasUnitariasSmartWallet\"

# Ejecutar las pruebas unitarias
mvn test


Durante este proceso, Maven realizará lo siguiente:

Resolución de dependencias: Descargará de Maven Central todos los plugins requeridos (maven-compiler-plugin, maven-surefire-plugin, dependencias de JUnit).

Compilación: Verificará el código fuente (src/main/java) y el código de pruebas (src/test/java).

Ejecución: Utilizará el plugin Surefire para correr la suite de pruebas mediante JUnit Platform.

📊 4. Análisis de Resultados

Al ejecutar las pruebas en la clase SmartWalletTest, la consola registrará las validaciones de las reglas de negocio (casos límite o excepciones controladas):

❌ Error: El usuario Standard no puede superar los $5,000 de saldo.

❌ Error: El monto a retirar debe ser mayor a 0.

❌ Error: Fondos insuficientes.

❌ Error: El monto a depositar debe ser mayor a 0.

Resumen del Reporte (Surefire)

[INFO] Results:
[INFO] 
[INFO] Tests run: 9, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  4.748 s


✅ Conclusión: Las 9 pruebas unitarias diseñadas han pasado exitosamente, lo que confirma que la lógica de negocio de la Smart Wallet (depósitos, retiros y límites de usuarios) funciona de acuerdo a los requerimientos establecidos.
