# Generador de Archivos de Audio WAV en Java

Aplicación en Java dentro del paquete `generaWav` que lee parámetros desde un archivo de configuración y genera un archivo de audio sin compresión en formato **WAV PCM** (16 bits, mono) con una onda senoidal a partir de la frecuencia armónica, la frecuencia de muestreo y la duración indicadas.

## Tecnologías
- Java (`java.io`, `java.lang.Math`)

## Estructura del proyecto
```text
├── generaWav/
│   ├── EjecutaWAV.java: Punto de entrada de línea de comandos que recibe la ruta de un archivo de configuración, lee secuencialmente el nombre del archivo .wav de salida, la frecuencia de muestreo, el armónico y la duración (tiempo), valida que los valores numéricos sean enteros y delega la generación a GeneraWAV.
│   └── GeneraWAV.java: Valida los parámetros (nombre terminado en .wav y no vacío, duración positiva, frecuencia de muestreo positiva y armónico mayor a 0 y menor a 20000 Hz), calcula el tamaño de muestras, byteRate, blockAlign y tamaños de chunk, escribe la cabecera RIFF/WAVE/fmt /data en little-endian y sintetiza las muestras PCM de una onda senoidal (AMPLITUD * Math.sin(...)).
└── README.md
```

## Ejecución
- Clona o descarga el repositorio.
- ColocaColoca EjecutaWAV.java y GeneraWAV.java dentro de una carpeta llamada generaWav.

## Autor
Angel Kenneth Sánchez Sandoval
