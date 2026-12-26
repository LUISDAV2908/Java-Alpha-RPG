package mundo;
import entidades.NPC;
import entidades.TipoEnemigo;
import java.util.ArrayList;
import java.util.List;


public class Zona {
    private String id;
    private String nombre;
    private String descripcion;
    private boolean esZonaSegura;
    private List<String> mapaFilas;
    private transient char[][] matriz;
    private List<NPC> npcs = new ArrayList<>();
    private List<TipoEnemigo> enemigosPosibles;
    private TipoEnemigo JefeZona;
    private transient List<Conexion> conexiones = new ArrayList<>();

    public void inicializarMatriz() {
        matriz = new char[10][10];
        for(int y = 0; y<10; y++){
            String fila = mapaFilas.get(y);
            for(int x = 0; x < 10; x++){
                matriz[y][x] = fila.charAt(x);
            }
        }
    }

    public boolean isTransitable(int x, int y){
        if(x<0 || x >=10 || y<0 || y>=10)return false;
        return matriz[y][x] != '#';
    }

    public Conexion obtenerConexionEn(int x, int y){
        for(Conexion c: conexiones){
            if(c.getXOrigen()== x && c.getYOrigen() == y){
                return c;
            }
        }
        return null;
    }

    public NPC obtenerNpcEn(int x, int y){
        if(npcs == null)return null;
        for(NPC npc : npcs){
            if(npc.getX() == x && npc.getY() == y){
                return npc;
            }
        }
        return null;
    }

    public void agregarConexion(Conexion c) {
        if (conexiones == null) conexiones = new ArrayList<>();
        conexiones.add(c);
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public boolean isEsZonaSegura() { return esZonaSegura; }
    public char[][] getMatriz() { return matriz; }
    public List<TipoEnemigo> getEnemigosPosibles() { return enemigosPosibles; }
    public TipoEnemigo getJefeZona() { return JefeZona; }
    public List<NPC> getNpcs() { return npcs; }
}
