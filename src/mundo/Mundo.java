package mundo;

import com.google.gson.Gson;
import entidades.Jugador;
import entidades.NPC;

import java.io.FileReader;
import java.io.Reader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class Mundo {
    public enum TipoEvento {
        NADA, ENEMIGO, ITEM, TRAMPA, MEJORA, NPC, JEFE
    }

    private Map<String, Zona> grafoZonas = new HashMap<>();//uso hashmap para crear nodos para el mapa
    private Zona zonaActual;
    private Random random = new Random();

    // Clase auxiliar interna para que Gson mapee la raíz del JSON
    private static class DatosMapaJSON {
        String zonaInicial;
        int xInicial;
        int yInicial;
        List<Zona> zonas;
        List<Conexion> conexiones;
    }

    public Mundo(String rutaJson, Jugador jugador) {
        cargarDesdeJson(rutaJson, jugador);
    }

    private void cargarDesdeJson(String rutaJson, Jugador jugador) {
        try (Reader reader = new FileReader(rutaJson)) {
            Gson gson = new Gson();
            DatosMapaJSON datos = gson.fromJson(reader, DatosMapaJSON.class);

            // 1. Crear nodos (Zonas) y construir sus matrices 10x10
            for (Zona z : datos.zonas) {
                z.inicializarMatriz();
                grafoZonas.put(z.getId(), z);
            }

            // 2. Conectar aristas (Puentes/Portales)
            for (Conexion c : datos.conexiones) {
                Zona origen = grafoZonas.get(c.getOrigenId());
                if (origen != null) {
                    origen.agregarConexion(c);
                }
            }

            // 3. Ubicar al jugador en la zona inicial
            this.zonaActual = grafoZonas.get(datos.zonaInicial);
            jugador.setPosicion(datos.xInicial, datos.yInicial);

        } catch (Exception e) {
            throw new RuntimeException("Error cargando el mapa JSON: " + e.getMessage(), e);
        }
    }

    // Verifica si el jugador pisó un puente/portal y lo mueve al nodo destino
    public boolean verificarCambioDeZona(Jugador jugador) {
        Conexion conexion = zonaActual.obtenerConexionEn(jugador.getX(), jugador.getY());
        if (conexion != null) {
            Zona nuevaZona = grafoZonas.get(conexion.getDestinoId());
            if (nuevaZona != null) {
                this.zonaActual = nuevaZona;
                jugador.setPosicion(conexion.getXDestino(), conexion.getYDestino());
                System.out.println("\n>>> " + conexion.getDescripcion() + " <<<");
                System.out.println("Has llegado a: " + zonaActual.getNombre());
                System.out.println(zonaActual.getDescripcion());
                return true;
            }
        }
        return false;
    }

    public TipoEvento generarEvento(int x, int y) {
        if (zonaActual.obtenerNpcEn(x, y) != null) {
            return TipoEvento.NPC;
        }
        if (zonaActual.getMatriz()[y][x] == 'J' && zonaActual.getJefeZona() != null) {
            return TipoEvento.JEFE;
        }
        if (zonaActual.isEsZonaSegura()) {
            return TipoEvento.NADA; // En Kajtalil K'iin no hay trampas ni monstruos
        }

        int posibilidad = random.nextInt(100);
        if (posibilidad < 10) {
            System.out.println("¡Has caído en una trampa! Has perdido 20 puntos de salud.");
            return TipoEvento.TRAMPA;
        } else if (posibilidad < 15) {
            System.out.println("¡Has encontrado una mejora! Has ganado 10 puntos de ataque.");
            return TipoEvento.MEJORA;
        } else if (posibilidad < 35) {
            System.out.println("Has encontrado un item.");
            return TipoEvento.ITEM;
        } else if (posibilidad < 55) {
            System.out.println("¡Ha aparecido un enemigo! Prepárate para el combate.");
            return TipoEvento.ENEMIGO;
        }
        return TipoEvento.NADA;
    }

    public Zona getZonaActual() {
        return zonaActual;
    }

    public boolean moverJugador(Jugador jugador, String direccion) {
        int nuevaX = jugador.getX();
        int nuevaY = jugador.getY();

        switch (direccion.toUpperCase()) {
            case "W": nuevaY--; break;
            case "S": nuevaY++; break;
            case "A": nuevaX--; break;
            case "D": nuevaX++; break;
            default:
                System.out.println("Dirección inválida.");
                return false;
        }

        if (!zonaActual.isTransitable(nuevaX, nuevaY)) {
            System.out.println("El camino está bloqueado en esa dirección.");
            return false;
        }

        jugador.setPosicion(nuevaX, nuevaY);
        System.out.println("Te moviste a: (" + nuevaX + "," + nuevaY + ") en " + zonaActual.getNombre());

        // Verificar si pisó una arista (puente/portal) hacia otra zona del grafo
        Conexion conexion = zonaActual.obtenerConexionEn(nuevaX, nuevaY);
        if (conexion != null) {
            Zona destino = grafoZonas.get(conexion.getDestinoId());
            if (destino != null) {
                this.zonaActual = destino;
                jugador.setPosicion(conexion.getXDestino(), conexion.getYDestino());
                System.out.println("\n>>> " + conexion.getDescripcion() + " <<<");
                System.out.println("=== " + zonaActual.getNombre() + " ===");
                System.out.println(zonaActual.getDescripcion());
            }
        }
        return true;
    }

    public boolean hayArmaLegendaria(int x, int y) {
        return zonaActual.getMatriz()[y][x] == 'L';
    }

    public void recogerArmaLegendaria(int x, int y) {
        zonaActual.getMatriz()[y][x] = '.';
    }

    public void limpiarCasilla(int x, int y) {
        char c = zonaActual.getMatriz()[y][x];
        if (c != 'P' && c != 'N' && c != '#') {
            zonaActual.getMatriz()[y][x] = '.';
        }
    }

    public NPC obtenerNpcActual(int x, int y) {
        return zonaActual.obtenerNpcEn(x, y);
    }
}