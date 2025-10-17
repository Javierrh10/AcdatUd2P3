import java.io.File;
import java.io.IOException;

/**
 * Esta clase implementa un mini administrador de archivos que permite realizar
 * operaciones básicas como borrar archivos o directorios, renombrarlos y cambiar
 * sus permisos de lectura, escritura y ejecución.
 *
 * @Autor: Javier Raposo Huelva
 * @Version: 2025:10
 */

public class MiniAdminSwitch {

    public static void main(String[] args) {
        if (args.length < 3) {
            imprimirUso();
            return;
        }

        File base = new File(args[0]);
        if (!base.exists() || !base.isDirectory()) {
            System.err.println("La ruta base debe existir y ser un directorio.");
            return;
        }

        String operacion = args[1];

        try {
            switch (operacion) {
                case "borrar":
                    String rutaRel = args[2];
                    borrarSeguro(base, rutaRel); // TODO implementar
                    break;

                case "renombrar":
                    if (args.length < 4) {
                        System.err.println("Faltan <origenRel> <destinoRel>.");
                        return;
                    }
                    String origenRel = args[2];
                    String destinoRel = args[3];
                    renombrarSeguro(base, origenRel, destinoRel); // TODO implementar
                    break;

                case "permiso":
                    if (args.length < 5) {
                        System.err.println("Faltan <rutaRel> <permiso> <on|off>.");
                        return;
                    }
                    String ruta = args[2];
                    String permiso = args[3].toLowerCase();
                    String valor = args[4].toLowerCase();
                    boolean activar;

                    switch (valor) {
                        case "on":
                        case "true":
                            activar = true;
                            break;
                        case "off":
                        case "false":
                            activar = false;
                            break;
                        default:
                            System.err.println("El valor debe ser on|off o true|false.");
                            return;
                    }

                    cambiarPermiso(base, ruta, permiso, activar); // TODO implementar
                    break;

                default:
                    System.err.println("Operación no reconocida: " + operacion);
                    imprimirUso();
            }
        } catch (IOException e) {
            System.err.println("[main] IOException: " + e.getMessage());
        }
    }

    private static void imprimirUso() {
        System.err.println("Uso:");
        System.err.println("  java MiniAdminSwitch <rutaBase> borrar <rutaRel>");
        System.err.println("  java MiniAdminSwitch <rutaBase> renombrar <origenRel> <destinoRel>");
        System.err.println("  java MiniAdminSwitch <rutaBase> permiso <rutaRel> <lectura|escritura|ejecucion> <on|off>");
    }

    // TODO: borrarSeguro
    // 1. Crear File objetivo = new File(base, rutaRel)
    // 2. Si no existe -> lanzar IOException("No existe")
    // 3. Si es directorio:
    //    - listar contenido
    //    - si null -> lanzar IOException("No se pudo listar")
    //    - si tiene elementos -> lanzar IOException("Directorio no vacío")
    // 4. Intentar borrar con delete()
    //    - si true -> mostrar mensaje de éxito
    //    - si false -> lanzar IOException("No se pudo borrar")
    // 5. Capturar SecurityException y envolver en IOException
    // 6. finally -> mostrar mensaje "[borrar] Fin"
    private static void borrarSeguro(File base, String rutaRel) throws IOException {

        try {
            File objetivo = new File(base, rutaRel);
            if (!objetivo.exists()) {
                throw new IOException("No existe");
            } else if (objetivo.isDirectory()) {
                String[] lista = objetivo.list();
                if (lista.length == 0) {
                    throw new IOException("No se pudo listar");
                } else {
                    throw new IOException("Directorio no vacío");
                }
            }
            if (objetivo.delete()) {
                System.out.println("Borrado con éxito.");
            } else {
                throw new IOException("No se pudo borrar");
            }


        } catch (SecurityException e) {
            throw new IOException("SecurityException: " + e.getMessage());
        } finally {
            System.out.println("[borrar] Fin");
        }
    }

    // TODO: renombrarSeguro
    // 1. Crear File origen y destino
    // 2. Si origen no existe -> mensaje de error
    // 3. Si destino existe -> mensaje de error
    // 4. Si el directorio padre del destino no existe -> mensaje de error
    // 5. Usar renameTo()
    //    - si true -> mensaje de éxito
    //    - si false -> mensaje de fallo
    // 6. Capturar SecurityException
    // 7. finally -> mensaje "[renombrar] Fin"
    private static void renombrarSeguro(File base, String origenRel, String destinoRel) {
        try {
            File origen = new File(base, origenRel);
            File destino = new File(base, destinoRel);

            if (!origen.exists()) {
                System.err.println("El archivo origen no existe.");
            } else if (destino.exists()) {
                System.err.println("El archivo destino ya existe.");
            } else if (origen.getParent() == null) {
                System.err.println("El directorio padre del destino no existe.");
            } else {
                if (origen.renameTo(destino)) {
                    System.out.println("Renombrado con éxito.");
                } else {
                    System.err.println("No se pudo renombrar.");
                }
            }
        } catch (SecurityException e) {
            System.err.println("SecurityException: " + e.getMessage());
        } finally {
            System.out.println("[renombrar] Fin");
        }
    }

    // TODO: cambiarPermiso
    // 1. Crear File f = new File(base, rutaRel)
    // 2. Si no existe -> mensaje de error
    // 3. Usar switch(permiso):
    //    - lectura   -> setReadable(activar, false)
    //    - escritura -> setWritable(activar, false)
    //    - ejecucion -> setExecutable(activar, false)
    //    - otro -> mensaje "Permiso no válido"
    // 4. Mostrar resultado según boolean devuelto
    // 5. Capturar SecurityException
    // 6. finally -> mensaje "[permiso] Fin"
    private static void cambiarPermiso(File base, String rutaRel, String permiso, boolean activar) {
        // TODO implementar

        File f = new File(base, rutaRel);
        if (!f.exists()) {
            System.err.println("El archivo no existe.");
        }

        switch ( permiso){
            case "lectura":
                if (f.setReadable(activar, false)){
                    System.out.println("Permiso de lectura cambiado con éxito.");
                } else {
                    System.err.println("No se pudo cambiar el permiso de lectura.");
                }
            case "escritura":
        }


    }
}

//System.err.println("TODO cambiarPermiso (" + permiso + " -> " + (activar ? "on" : "off") + ")");