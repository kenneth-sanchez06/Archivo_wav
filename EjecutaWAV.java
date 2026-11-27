package generaWav;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/**
 *
 * @author kenne
 */
public final class EjecutaWAV {
    /**
     * Contructor vacio para no inicializar.
     */
    private EjecutaWAV() { }
    /**
     * Punto de entrada principal.
     * @param args the command line arguments
     * @throws FileNotFoundException si el archivo no existe
     * @throws IOException si ocurre un error de entrada o salida
     * @throws java.lang.IllegalArgumentException si
     * los argumentos son invalidos.
     */
    public static void main(String[] args)
            throws FileNotFoundException, IOException {
        if (args.length != 1) {
            throw new IllegalArgumentException(
                "Error: Se requiere un único argumento con la ruta del archivo."
            );
        }

        String rutaArchivoConf = args[0];
        String nombreArchivoWAV;
        int frecMuestreo;
        int armonico;
        int tiempo;
    /**
     * @param args the command line arguments
     */
        try (BufferedReader lector = new BufferedReader(
                new FileReader(rutaArchivoConf))) {
            nombreArchivoWAV = leerLinea(
                    lector, "nombre de archivo");
            String frecMuestreoStr = leerLinea(
                    lector, "frecuencia de muestreo");
            String armonicoStr = leerLinea(
                    lector, "armónico");
            String tiempoStr = leerLinea(
                    lector, "tiempo");
            frecMuestreo = parsearEntero(
                    frecMuestreoStr, "frecuencia de muestreo");
            armonico = parsearEntero(
                    armonicoStr, "frecuencia de armónico");
            tiempo = parsearEntero(
                    tiempoStr, "duración");

        } catch (FileNotFoundException e) {
            // Propaga la excepción de archivo no encontrado.
            throw new FileNotFoundException(
                    "Archivo de configuración no encontrado: "
                            + rutaArchivoConf);
        }
        GeneraWAV generador = new GeneraWAV();
        generador.escribe(nombreArchivoWAV,
                tiempo, frecMuestreo, armonico);
    }
    /**
     * Lee una linea del lector y verifica que no sea nula.
     * @param lector Objeto BuffereReader para la lectura del archivo
     * @param nombreParam Nombre del parametro leido
     * @return  La linea leida del archivo
     * @throws IOException si la linea es nula
     */
    private static String leerLinea(
            BufferedReader lector, String nombreParam)
        throws IOException {
        String linea = lector.readLine();
        if (linea == null) {
            throw new IOException(
                    "Archivo de configuración incompleto. Falta: "
                            + nombreParam);
        }
        return linea;
    }
    /**
     * Parsea una cadena de texto a un entero.
     * @param valorStr La cadena de texto a parsear
     * @param nombreParam El nombre del parametro para el error
     * @return El valor entero parseado
     */
    private static int parsearEntero(
            String valorStr, String nombreParam) {
        try {
            return Integer.parseInt(valorStr.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "Valor inválido para '"
                        + nombreParam + "': "
                        + valorStr, e);
        }
    }
}