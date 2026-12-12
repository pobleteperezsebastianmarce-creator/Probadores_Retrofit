# Probadores Rincón Sur

## Integrantes

- Sebastián Poblete
- Sebastián Almendra

## Endpoints

Base: `http://localhost:8080`

Cada recurso tiene listar, buscar por id, crear, actualizar y eliminar.

- `/api/tiendas`
- `/api/trabajadores`
- `/api/informes`
- `/api/usos-probadores`

En el emulador la app usa `http://10.0.2.2:8080/`.

## Cómo levantarlo

1. En Laragon, Start All para que MySQL quede en el puerto 3306. Si Windows tiene el servicio MySQL80 encendido, hay que detenerlo antes, porque ocupa el mismo puerto.
2. En HeidiSQL: usuario `root`, contraseña vacía, puerto 3306, base `rinconsur_db`.
3. En la carpeta del backend: `.\mvnw.cmd spring-boot:run`. Dejar esa ventana abierta. El servidor queda en el puerto 8080.
4. En Android Studio, abrir esta carpeta y ejecutar la app en el emulador.

## Firma

Copiar `keystore.properties.example` a `keystore.properties` y completar las claves del archivo `rinconsur-release.jks`, alias `key0`. Ese archivo de claves y `keystore.properties` no se suben al repositorio. Con eso, el build release usa la misma firma.
