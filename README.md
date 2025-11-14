# HappyBirthday / Presentation Card – Jetpack Compose

## Estructura Fundamental de la Aplicación

## Componentes principales

### `PresentationCard`

Funciona como pantalla base, mostrando una tarjeta de presentación personal con:

* `Surface` como fondo general.
* `Column` centrada con logo, nombre y subtítulo.
* Otra `Column` inferior con datos de contacto (`PresentationCardFooter`).

### `PresentationCardContent`

Incluye:

* Logo (`AndroidLogo`).
* Identidad personal (nombre + rol).
* Sección inferior de contacto mediante `PresentationCardFooter` para teléfono, redes y correo.

### `PresentationCardFooter`

Componente reutilizable que contiene:

* Un icono (`Icons.Filled.Call`, `Icons.Filled.Share`, `Icons.Filled.Email`, etc.).
* Un texto asociado (teléfono, usuario, email).
* Colores y estilo coherente en toda la tarjeta.

### `AndroidLogo`

Muestra:

* Un recuadro con color de fondo personalizado.
* Icono cargado desde recursos (`painterResource(R.drawable.android_icon)`).
* Texto "android" con tipografía en negrita y color blanco.

---

## Diseño y Composición Visual

Este proyecto utiliza:

* **`Surface`** para definir fondos y áreas visuales.
* **`Column`, `Row` y `Box`** para estructurar el layout.
* **`Image` e `Icon`** para elementos gráficos.
* Colores personalizados en formato HEX (`Color(0xFFd7f1d6)`, `Color(0xFF366c33)`, etc.).
* Alineación centrada mediante `Alignment` y `Arrangement`.

Ejemplo de un componente estilizado:

```kotlin
Icon(
    painter = icon,
    contentDescription = "android logo",
    tint = Color(0xFF67e689),
    modifier = modifier
        .width(64.dp)
        .height(64.dp)
        .align(Alignment.CenterHorizontally)
)
```

---

## Componentes Adicionales (Ejemplos Educativos)

### `ComposeChallenge`

Diseño en cuadrícula de 4 tarjetas (2×2), utilizando:

* `Row` + `Column`.
* `weight()` para distribuir el espacio de manera uniforme.

![Compose Challenge](Compose%20Challenge.png)

---

### `TaskCompleted`

Pantalla centrada con:

* Imagen superior (`R.drawable.ic_task_completed`).
* Mensaje principal en negrita.
* Texto secundario con un tono motivacional.

![Task Completed](Task%20Completed.png)

---

### `ComposeArticle`

Simula un artículo/tutorial con:

* Imagen de cabecera (`R.drawable.bg_compose_background`).
* Título grande (`jetpack_compose_tutorial_title`).
* Párrafos con alineación justificada (`TextAlign.Justify`).

---

### `GreetingImage` y `GreetingText`

Muestran una felicitación de cumpleaños utilizando:

* Imagen de fondo semitransparente (`alpha = 0.5f`) cargada desde recursos (`R.drawable.androidparty`).
* Texto grande de felicitación (`message`) y firma (`from`) centrados dentro de un `Box` que ocupa toda la pantalla.

Ejemplo simplificado:

```kotlin
Box(modifier) {
    Image(
        painter = image,
        contentDescription = null,
        contentScale = ContentScale.Crop,
        alpha = 0.5f
    )
    GreetingText(
        message = message,
        from = from,
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    )
}
```

---

## Previsualización

Las vistas previas permiten inspeccionar la UI sin compilar la aplicación completa.

```kotlin
@Preview(showBackground = true)
@Composable
fun BirthdayCardPreview() {
    PresentationCard()
    // También se pueden previsualizar:
    // ComposeChallenge()
    // TaskCompleted(modifier = Modifier.fillMaxSize())
    // ComposeArticle(modifier = Modifier.fillMaxSize())
}
```

---

## Conceptos Esenciales de Jetpack Compose

* La UI es **declarativa**: describes cómo debe verse la interfaz y Compose se encarga de actualizarla.
* Los composables deben ser **reutilizables** y **modulares**.
* El parámetro `modifier` permite personalizar padding, tamaño, alineación y otros aspectos desde el exterior del componente.
* Aunque en este proyecto no se usa mucho estado, en Compose el estado se gestiona con herramientas como `remember` y `mutableStateOf`.

---

## Ejemplos de Interés

### Fondo personalizado para la pantalla principal

```kotlin
Surface(
    modifier = modifier.fillMaxSize(),
    color = Color(0xFFd7f1d6)
) {
    PresentationCardContent()
}
```

### Icono + texto en la misma fila

```kotlin
Row(
    horizontalArrangement = Arrangement.Center,
    verticalAlignment = Alignment.CenterVertically
) {
    Icon(
        icon,
        contentDescription = "contact icon",
        tint = Color(0xFF366c33),
        modifier = modifier.padding(end = 8.dp)
    )
    Text(
        text = text,
        fontSize = 14.sp,
        color = Color(0xFF366c33)
    )
}
```

### Imagen de fondo con transparencia

```kotlin
Image(
    painter = image,
    contentDescription = null,
    contentScale = ContentScale.Crop,
    alpha = 0.5f
)
```

---

## Vista principal del proyecto

![Presentation Card](Presentation%20Card.png)

---

## Recursos Recomendados

* **Material 3 Components:** [https://m3.material.io](https://m3.material.io)
* **Guía oficial Jetpack Compose:** [https://developer.android.com/jetpack/compose](https://developer.android.com/jetpack/compose)
* **Layouts en Compose:** [https://developer.android.com/jetpack/compose/layouts](https://developer.android.com/jetpack/compose/layouts)
* **Estado en Compose:** [https://developer.android.com/jetpack/compose/state](https://developer.android.com/jetpack/compose/state)
