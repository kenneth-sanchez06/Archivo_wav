package generaWav;
import java.io.DataOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import static java.lang.constant.ConstantDescs.NULL;
/**
 *
 * @author kenne
 */
public final class GeneraWAV {
    private static final int BIT_MUESTRA = 16;
    private static final int AMPLITUD = 32000;
    private static final int MAX_ARMONICO = 20000;
    private static final int PCM_FORMAT = 1;
    private static final int CANAL_MONO = 1;
    private static final int SUBCHUNK_PCM = 16;
    private static final int SIN_RIFF_Y_SIZE = 36;
    private static final int OCHO_BITS = 8;
    private static final int DIECISEIS_BITS = 16;
    private static final int VEINTICUATRO_BITS = 24;
    private static final int CONSTANTE_BITS = 0xFF;
    private static final int BITS_POR_BYTE = 8;
    private String nombre;
    private int iTiempo;
    private int iArmonico;
    private int iFrecuencia;
    private int numMuestras;
    private int bytesMuestra;
    private int tamanioDatos;
    private int tamanioChunk;
    private int byteRate;
    private int blockAlign;
    /**
     * Escribe un archivo wav con los datos.
     * @param miNombre Nombre del wav
     * @param tiempo Duracion audio
     * @param frecuencia muestreo Hz
     * @param armonico Frecuencia armonica
     * @throws FileNotFoundException Si el archivo no existe
     * @throws IOException si hay error al escribir
     * @throws java.lang.IllegalArgumentException si los
     * parametros no son validos.
     * @throws java.lang.NullPointerException si es nulo
     */
    public void escribe(String miNombre,
            int tiempo, int frecuencia, int armonico)
            throws FileNotFoundException, IOException {
        setNombre(miNombre);
        setiTiempo(tiempo);
        setiArmonico(armonico);
        setiFrecuencia(frecuencia);
        //Este try fue con ayuda de la IA
        try (FileOutputStream fos = new FileOutputStream(miNombre);
             DataOutputStream dos = new DataOutputStream(fos)) {
            setNumMuestras(getiTiempo(), getiFrecuencia());
            setBytesMuestra();
            setTamanioDatos(getNumMuestras(), getBytesMuestra());
            setTamanioChunk(getTamanioDatos());
            setByteRate(getiFrecuencia(), getBytesMuestra());
            setBlockAlign(getBytesMuestra());
            escribirCabecera(dos);
            escribirDatosMuestra(dos);
        }
    }
    /**
     * Escribe el encabezado.
     * @param dos Flujo de salida de datos donde
     * se escribira la informacion.
     * @throws IOException si hay error al escribir
     */
    public void escribirCabecera(DataOutputStream dos)
            throws IOException {
        dos.writeBytes("RIFF");
        escribirLittleEndianInt(
                dos, getTamanioChunk());
        dos.writeBytes("WAVE");
        dos.writeBytes("fmt ");
        escribirLittleEndianInt(
                dos, SUBCHUNK_PCM);
        escribirLittleEndianShort(
                dos, (short) PCM_FORMAT);
        escribirLittleEndianShort(
                dos, (short) CANAL_MONO);
        escribirLittleEndianInt(
                dos, getiFrecuencia());
        escribirLittleEndianInt(
                dos, getByteRate());
        escribirLittleEndianShort(
                dos, (short) getBlockAlign());
        escribirLittleEndianShort(
                dos, (short) BIT_MUESTRA);
        dos.writeBytes("data");
        escribirLittleEndianInt(
                dos, getTamanioDatos());
    }
    /**
     * Tranforma a llitle endian (enteros).
     * @param dos Flujo de salida de datos donde
     * se escribira la informacion.
     * @param valor valor entero para escribir
     * @throws IOException si hay error al escribir
     */
    public void escribirLittleEndianInt(
            DataOutputStream dos, int valor)
        throws IOException {
        dos.writeByte(
                valor & CONSTANTE_BITS);
        dos.writeByte(
                (valor >> OCHO_BITS) & CONSTANTE_BITS);
        dos.writeByte(
                (valor >> DIECISEIS_BITS) & CONSTANTE_BITS);
        dos.writeByte(
                (valor >> VEINTICUATRO_BITS) & CONSTANTE_BITS);
    }
    /**
     * Tranforma a llitle endian (short).
     * @param dos Flujo de salida de datos donde
     * se escribira la informacion.
     * @param valor valor short para escribir
     * @throws IOException si hay error al escribir
     */
     public void escribirLittleEndianShort(
             DataOutputStream dos, short valor)
        throws IOException {
        dos.writeByte(
                valor & CONSTANTE_BITS);
        dos.writeByte(
                (valor >> OCHO_BITS) & CONSTANTE_BITS);
        }
     /**
      * Escribe lo datos.
      * @param dos Flujo de salida de datos donde
     * se escribira la informacion.
      * @throws IOException si hay error al escribir
      */
     public void escribirDatosMuestra(
             DataOutputStream dos)
             throws IOException {
         for (int i = 0; i < getNumMuestras(); i++) {
             double angulo = 2.0 * Math.PI
                     * getiArmonico()
                     * (float) i / getiFrecuencia();
             short valorMuestra = (short) (AMPLITUD
                     * Math.sin(angulo));
             escribirLittleEndianShort(
                     dos, valorMuestra);
         }
     }
    /**
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param elNombre the elNombre to set
     */
    public void setNombre(String elNombre) {
        if (elNombre == NULL) {
            throw new NullPointerException(
                    "No debe ser nulo");
        }
        if (elNombre.trim().isEmpty()
                || !elNombre.toLowerCase().endsWith(".wav")
                || elNombre.compareTo(".wav") == 0) {
            throw new IllegalArgumentException(
                    "No debe estar vacio el nombre o debe contener el .wav");
        }
        this.nombre = elNombre;
    }

    /**
     * @return the iTiempo
     */
    public int getiTiempo() {
        return iTiempo;
    }

    /**
     * @param elTiempo the elTiempo to set
     */
    public void setiTiempo(int elTiempo) {
        if (elTiempo <= 0) {
            throw new IllegalArgumentException(
                    "No se pueden ingresar valores negativos");
        }
        this.iTiempo = elTiempo;
    }
    /**
     * @return the iArmonico
     */
    public int getiArmonico() {
        return iArmonico;
    }
    /**
     * @param elArmonico the elArmonico to set
     */
    public void setiArmonico(
            int elArmonico) {
        if (elArmonico <= 0) {
            throw new IllegalArgumentException(
                    "No debe ser menor a 0");
            } else {
            if (elArmonico >= MAX_ARMONICO) {
                throw new IllegalArgumentException(
                        "No debe superar los 20000");
                }
        }
        this.iArmonico = elArmonico;
    }

    /**
     * @return the iFrecuencia
     */
    public int getiFrecuencia() {
        return iFrecuencia;
    }

    /**
     * @param laFrecuencia the laFrecuencia to set
     */
    public void setiFrecuencia(
            int laFrecuencia) {
        if (laFrecuencia <= 0) {
        throw new IllegalArgumentException(
                "Deeben ser positivos y mayor a 0");
        }
        this.iFrecuencia = laFrecuencia;
    }

    /**
     * @return the numMuestras
     */
    public int getNumMuestras() {
        return numMuestras;
    }

    /**
     * @param tiempo tiempo guardado
     * @param frecuencia frecuencia guardada
     */
    public void setNumMuestras(
            int tiempo, int frecuencia) {
        numMuestras = tiempo * frecuencia;
    }

    /**
     * @return the bytesMuestra
     */
    public int getBytesMuestra() {
        return bytesMuestra;
    }
    /**
     * aigna el valor a bytes por muestra.
     */
    public void setBytesMuestra() {
        bytesMuestra = BIT_MUESTRA / BITS_POR_BYTE;
    }

    /**
     * @return the tamanioDatos
     */
    public int getTamanioDatos() {
        return tamanioDatos;
    }

    /**
     * @param otroNumMuestras obtiene el numMuestras
     * @param otroBytesMuestra obtiene el bytesMuestra
     */
    public void setTamanioDatos(int otroNumMuestras,
            int otroBytesMuestra) {
        tamanioDatos = otroNumMuestras
                * otroBytesMuestra;
    }

    /**
     * @return the tamanioChunk
     */
    public int getTamanioChunk() {
        return tamanioChunk;
    }

    /**
     * @param elTamanioDatos obtiene el tamanio de datos
     */
    public void setTamanioChunk(
            int elTamanioDatos) {
        tamanioChunk = elTamanioDatos + SIN_RIFF_Y_SIZE;
    }

    /**
     * @return the byteRate
     */
    public int getByteRate() {
        return byteRate;
    }

    /**
     * @param laFrecuencia obtiene la laFrecuencia
     * @param otroBytesMuestra obtiene el otroBytesMuestra
     */
    public void setByteRate(
            int laFrecuencia, int otroBytesMuestra) {
        byteRate = laFrecuencia
                * otroBytesMuestra * CANAL_MONO;
    }

    /**
     * @return the blockAlign
     */
    public int getBlockAlign() {
        return blockAlign;
    }

    /**
     * @param otroBytesMuestra obtiene el otroBytesMuestra
     */
    public void setBlockAlign(
            int otroBytesMuestra) {
        blockAlign = otroBytesMuestra * CANAL_MONO;
    }
}