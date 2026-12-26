package game;
import java.util.Scanner;

import Items.Arma;
import Items.Item;
import Items.Pocion;
import entidades.Jugador;
import mundo.Mundo;

public class Menu{
    private Scanner scanner;

    public Menu(Scanner scanner){
        this.scanner = scanner;
    }

    public void mostrarMapaMundo(Mundo mundo){
        String idActual = mundo.getZonaActual().getId();

        String pueblo = idActual.equals("kajtalil_kiin") ? "[*Pueblo*]" : "[ Pueblo ]";
        String bosque = idActual.equals("kaaxil_balam") ? "[*Bosque*]" : "[ Bosque ]";
        String pradera = idActual.equals("kooben_nikte") ? "[*Pradera*]" : "[ Pradera ]";
        String volcan = idActual.equals("kaakil_wits") ? "[*Volcan*]" : "[ Volcan ]";
        String ciudad = idActual.equals("noj_kaaj_kujoob") ? "[*Ciudad*]" : "[ Ciudad ]";

        System.out.println("\n--- Mapa del Mundo ---");
        System.out.println("              " + pradera);
        System.out.println("                  |");
        System.out.println(pueblo + " --- " + bosque + " --- " + volcan + " --- " + ciudad);
        System.out.println("(* = Tu ubicacion actual)");
    }

    
    public void mostrarInventario(Jugador jugador){
        System.out.println("---Inventario---");
        jugador.getInventario().mostrarItems();
        System.out.println("Selecciona un item(-1 para salir de inventario)");
        int opcion = scanner.nextInt();
        scanner.nextLine();
        if(opcion>= 0 && opcion < jugador.getInventario().getTamaño()){
            Item item = jugador.getInventario().obtenerItem(opcion);
            if(item instanceof Arma){
                item.usar(jugador);
            } 
            if(item instanceof Pocion){
                jugador.getInventario().usarItem(opcion, jugador);
            
            }
        }else if(opcion == -1) {
            return;
        }else{
            System.out.println("Opcion no valida");
        }
        
    }

    public boolean menuPrincipal(Jugador jugador, Mundo mundo){
        limpiarPantalla();
        mostrarMapaMundo(mundo);
        mostrarMapa(jugador, mundo);
        System.out.println(jugador.getNombre() + " | Vida: " + jugador.getPs() + " | Oro: " + jugador.getOro());
        System.out.print("[WASD] Mover | [F] Inventario | [L] Salir > ");

        String entrada = scanner.nextLine().trim().toUpperCase();
        if (entrada.isEmpty()) {
            return false;
        }

        char tecla = entrada.charAt(0);
        switch (tecla) {
            case 'W':
            case 'A':
            case 'S':
            case 'D':
                return mundo.moverJugador(jugador, String.valueOf(tecla));
            case 'F':
                mostrarInventario(jugador);
                return false;
            case 'L':
                System.out.println("Saliendo del juego...");
                System.exit(0);
                return false;
            default:
                System.out.println("Tecla no valida. Usa W, A, S, D, F o L.");
                return false;
        }
    }
    public void mostrarMapa(Jugador jugador, Mundo mundo) {
        char[][] matriz = mundo.getZonaActual().getMatriz();
        System.out.println("\n=== " + mundo.getZonaActual().getNombre() + " ===");
        for (int y = 0; y < matriz.length; y++) {
            for (int x = 0; x < matriz[y].length; x++) {
                if (jugador.getX() == x && jugador.getY() == y) {
                    System.out.print("@ ");
                } else {
                    System.out.print(matriz[y][x] + " ");
                }
            }
            System.out.println();
        }
        System.out.println("Leyenda: @ Jugador | # Muro | N Vendedor | P Puente/Portal | L Cofre | J Jefe");
    }
    public void limpiarPantalla() {
    try {
        String os = System.getProperty("os.name");
        if (os.contains("Windows")) {
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } else {
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }
    } catch (Exception e) {
        // Respaldo por si la consola del IDE no soporta códigos ANSI ni cls
        for (int i = 0; i < 40; i++) {
            System.out.println();
        }
    }
}

}
