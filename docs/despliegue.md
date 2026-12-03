# Proceso de despliegue

1. Actualizar `versionCode` y `versionName` en `app/build.gradle.kts`.
2. Generar la clave de carga (solo la primera vez):
   `keytool -genkeypair -v -keystore upload-keystore.jks -keyalg RSA -keysize 2048 -validity 10000 -alias upload`
3. Compilar el paquete firmado: `./gradlew clean bundleRelease`
4. Verificar la firma: `keytool -printcert -jarfile app-release.aab`
5. Validar el paquete: `java -jar bundletool.jar validate --bundle=app-release.aab`
6. Revisar el manifiesto: `java -jar bundletool.jar dump manifest --bundle=app-release.aab`
7. Generar APK de prueba y estimar tamaño de descarga con `bundletool build-apks` y `get-size total`.
8. Subir el AAB a Play Console en el canal de prueba interna y activar la firma de apps de Google Play.
9. Completar ficha de tienda, clasificación de contenido, seguridad de los datos y política de privacidad.
10. Ejecutar la prueba cerrada (12 verificadores durante 14 días para cuentas personales nuevas).
11. Solicitar acceso a producción y publicar con lanzamiento progresivo (20 %, 50 %, 100 %).
12. Etiquetar la versión en Git: `git tag -a v1.0.0 -m "Versión 1.0.0"`.
