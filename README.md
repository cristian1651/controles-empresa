# Aplicación Inmobiliaria en Kotlin - Android Studio

## 📱 Descripción
Aplicación Android desarrollada en Kotlin que permite visualizar un listado de propiedades inmobiliarias con opción de ver detalles de cada propiedad, menú contextual y navegación mejorada con Up Button.

## ✨ Características

### 1. **Elementos de Interfaz Gráfica**
- ListView personalizado con imagen, ubicación y precio de propiedades
- Pantalla de detalle con información completa de la propiedad
- Intent explícitos para navegación entre actividades
- Up Button para regresar al listado principal

### 2. **Context Menu**
Menú contextual al mantener presionado un elemento del ListView con opciones:
- Agregar
- Eliminar
- Avanzar
- Retroceder
- Menú principal

### 3. **ListView Personalizado**
- Adaptador personalizado (BaseAdapter) con ViewHolder para optimización
- Mostrar imagen, ubicación, precio y tipo de publicación (Venta/Arriendo)
- Mejor experiencia visual y performance

## 📁 Estructura del Proyecto

```
app/src/main/
├── java/com/example/cristian_salinas_20260507/
│   ├── MainActivity.kt
│   ├── DetallePropiedad.kt
│   ├── Propiedad.kt
│   └── Adaptador.kt
├── res/
│   ├── layout/
│   │   ├── activity_main.xml
│   │   ├── activity_detalle.xml
│   │   └── elementos_lista.xml
│   ├── menu/
│   │   └── menu_contextual.xml
│   ├── drawable/
│   │   ├── casa1.jpg
│   │   └── casa2.jpg
│   └── values/
│       └── strings.xml
└── AndroidManifest.xml
```

## 🔧 Requisitos
- Android Studio (versión reciente)
- Kotlin 1.5+
- API mínima: 21
- JDK 11+

## 🚀 Instalación

1. Clona el repositorio:
   ```bash
   git clone https://github.com/CRISTIAN1651/CONTROLES-EMPRESA.git
   ```

2. Abre el proyecto en Android Studio:
   - File → Open → Selecciona la carpeta del proyecto

3. Agrega las imágenes en `app/src/main/res/drawable/`:
   - casa1.jpg
   - casa2.jpg

4. Ejecuta la aplicación:
   - Abre Device Manager
   - Crea un AVD (emulador)
   - Presiona el botón ▶ Run

## 📝 Archivos Principales

### MainActivity.kt
Actividad principal que muestra el ListView con propiedades y maneja:
- Clic en elementos para ver detalle
- Context menu con opciones

### DetallePropiedad.kt
Actividad secundaria que muestra:
- Imagen completa de la propiedad
- Ubicación, precio y tipo
- Up Button para regresar

### Propiedad.kt
Data class que modela una propiedad:
- ubicacion: String
- precio: String
- tipo: String
- imagen: Int (ID del drawable)

### Adaptador.kt
Adaptador personalizado que:
- Extiende BaseAdapter
- Infla el layout de elementos_lista.xml
- Asigna datos a cada elemento del ListView

## 🎨 Personalización

### Cambiar nombre de la app:
Edita `res/values/strings.xml`:
```xml
<string name="app_name">Tu nombre aquí</string>
```

### Agregar más propiedades:
Edita `MainActivity.kt` y agrega a la lista:
```kotlin
propiedades.add(Propiedad("Ciudad", "$precio", "Tipo", R.drawable.imagen))
```

## 📸 Pantallas

1. **Listado Principal**: Muestra propiedades con imagen, ubicación y precio
2. **Detalle de Propiedad**: Imagen grande e información completa
3. **Context Menu**: Opciones rápidas al presionar largo en un elemento

## 👨‍💻 Autor
- **Cristian Salinas**
- Usuario GitHub: @cristian1651
- Email: supercristiansalinasflores@gmail.com

## 📄 Licencia
Este proyecto es de código abierto y disponible para propósitos educativos.

## 🤝 Contribuciones
Las contribuciones son bienvenidas. Siéntete libre de:
- Reportar bugs
- Sugerir mejoras
- Hacer pull requests

---
**Proyecto educativo desarrollado con ❤️ en Kotlin para Android Studio**