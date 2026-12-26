package game;

import java.util.Random;
import java.util.Scanner;

import Items.Arma;
import Items.ArmaMitica;
import Items.Item;
import Items.Pocion;
import entidades.Enemigo;
import entidades.Jugador;
import entidades.NPC;
import entidades.TipoEnemigo;
import mundo.Mundo;
import sistemas.fabricaEnemigos;
import sistemas.SistemaCombate;
import sistemas.fabricaEnemigos;

public class Juego {
    private Scanner scanner;
    private Menu menu;
    private Mundo mundo;
    private Jugador jugador;
    private boolean jugando = true;
    private Random random = new Random();

    public Juego() {
        scanner = new Scanner(System.in);
        menu = new Menu(scanner);
        System.out.print("Ingresa el nombre de tu jugador");
        String nombreJugador = scanner.nextLine().trim();
        if(nombreJugador.isEmpty()){
            nombreJugador = "Guerrero maya";
        }
        // Primero creamos al jugador para que Mundo pueda asignarle su posición inicial del JSON
        jugador = new Jugador(nombreJugador, 150, 5);
        mundo = new Mundo("src/mundo/mapa.json", jugador);
    }

    public void iniciar() {
        while (jugando) {
            boolean seMovio = menu.menuPrincipal(jugador, mundo);
            if (seMovio) {
                if (mundo.hayArmaLegendaria(jugador.getX(), jugador.getY())) {
                    encontrarArmaLegendaria();
                    mundo.recogerArmaLegendaria(jugador.getX(), jugador.getY());
                }

                Mundo.TipoEvento evento = mundo.generarEvento(jugador.getX(), jugador.getY());
                switch (evento) {
                    case ENEMIGO:
                        iniciarCombate();
                        break;
                    case JEFE:
                        iniciarCombateJefe();
                        break;
                    case NPC:
                        interactuarConNpc();
                        break;
                    case ITEM:
                        encontrarItem();
                        break;
                    case TRAMPA:
                        eventoTrampa();
                        break;
                    case MEJORA:
                        eventoMejora();
                        break;
                    case NADA:
                        break;
                }
            }
            mundo.limpiarCasilla(jugador.getX(), jugador.getY());
        }
    }

    public void encontrarArmaLegendaria() {
        ArmaMitica arma = ArmaMitica.EspadaNoche();

        System.out.println("¡Has encontrado un arma legendaria!");
        System.out.println("Arma legendaria: " + arma.getNombre());
        jugador.getInventario().agregarItem(arma);
        if (!jugador.tieneArmaEquipada()) {
            jugador.equiparArma(arma); // Corregido: antes pasaba 'item' en lugar de 'arma'
        } else {
            System.out.println("El arma se fue a tu inventario.");
        }
    }

    private void iniciarCombate() {
        Enemigo enemigo = fabricaEnemigos.crearAleatorio(mundo.getZonaActual().getEnemigosPosibles());
        if (enemigo == null){
            System.out.println("DEBUG: SALIO POR QUE ES NULL");
            return;
        }
        System.out.println("[DEBUG] Enemigo creado: " + enemigo.getNombre() + " | PS: " + enemigo.getPs());

        SistemaCombate combate = new SistemaCombate(scanner);
        combate.iniciarCombate(jugador, enemigo);
    }

    private void iniciarCombateJefe() {
        TipoEnemigo tipoJefe = mundo.getZonaActual().getJefeZona();
        if (tipoJefe == null) return;

        Enemigo jefe = fabricaEnemigos.crearEnemigo(tipoJefe);
        System.out.println("\n¡La oscuridad del Xibalbá te envuelve! Te enfrentas a " + jefe.getNombre() + ".");
        SistemaCombate combate = new SistemaCombate(scanner);
        combate.iniciarCombate(jugador, jefe);

        if (!jefe.estaVivo() && jugador.estaVivo()) {
            System.out.println("¡Has derrotado a " + jefe.getNombre() + " y salvado las tierras mayas!");
            jugando = false;
        }
    }

    private void interactuarConNpc() {
        NPC npc = mundo.obtenerNpcActual(jugador.getX(), jugador.getY());
        if (npc == null) return;

        System.out.println("\n[" + npc.getNombre() + "]: \"" + npc.getDialogo() + "\"");
        // Aquí conectaremos el menú de compra/venta cuando tengamos el oro en Jugador
    }

    private void encontrarItem() {
        Item item;
        if (random.nextBoolean()) {
            item = new Pocion("Pocion de salud", 30);
        } else {
            Arma[] armas = {
                Arma.espadaMadera(),
                Arma.Arco(),
                Arma.Daga(),
                Arma.Hacha(),
                Arma.espadaCarmesi()
            };
            item = armas[random.nextInt(armas.length)];
        }

        System.out.println("Has encontrado un item: " + item.getNombre());
        jugador.getInventario().agregarItem(item);
        if (item instanceof Arma) {
            if (!jugador.tieneArmaEquipada()) {
                jugador.equiparArma((Arma) item);
            } else {
                System.out.println("El arma se fue a tu inventario.");
            }
        }
    }

    private void eventoTrampa() {
        System.out.println("¡Has caído en una trampa! Has perdido 20 puntos de salud.");
        jugador.recibirDano(20);
        if (!jugador.estaVivo()) {
            System.out.println("¡Has muerto! Fin del juego.");
            System.exit(0);
        }
    }

    private void eventoMejora() {
        System.out.println("Una magia antigua ha mejorado tus puntos de ataque en 10.");
        jugador.AumentarPa(10);
    }
}