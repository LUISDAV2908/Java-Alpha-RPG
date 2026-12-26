package entidades;

import Items.Item;
import java.util.List;
public class NPC {
    private String nombre;
    private String dialogo;
    private int x;
    private int y;
    private List<Item> tienda;

    public NPC(String nombre, String dialogo, int x, int y, List<Item> tienda) {
        this.nombre = nombre;
        this.dialogo = dialogo;
        this.x = x;
        this.y = y;
        this.tienda = tienda;
    }

    public String getNombre() { 
        return nombre; 
    }
    public String getDialogo() { 
        return dialogo; 
    }
    public int getX() { 
        return x; 
    }
    public int getY() { 
        return y; 
    }
    public List<Item> getTienda() { 
        return tienda; 
    }
}
