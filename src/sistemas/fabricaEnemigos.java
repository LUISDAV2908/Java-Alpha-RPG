package sistemas;
 
import java.util.*;
import entidades.Enemigo;
import entidades.TipoEnemigo;

public class fabricaEnemigos {
    private static final Random r = new Random();
    public static Enemigo crearEnemigo(TipoEnemigo tipo){
        switch (tipo){
            case ALUX:
                return new Enemigo("Alux", 15, 40,15,false,TipoEnemigo.ALUX);
            case BALAM: 
                return new Enemigo("Balam", 40, 30,20,false,TipoEnemigo.BALAM);
            case XTABAY:
                return new Enemigo("Xtabay",18,30,15,false,TipoEnemigo.XTABAY);
            case TUKULUCHU:
                return new Enemigo("Tukuluchu",80,90,50,false,TipoEnemigo.TUKULUCHU);
            case UAY_CHIVO:
                return new Enemigo("Uay Chivo",25,55,20,false,TipoEnemigo.UAY_CHIVO);
            case CAMAZOTZ:
                return new Enemigo("Camazotz",90,110,90,false,TipoEnemigo.CAMAZOTZ);
            case AH_PUCH:
                return new Enemigo("Ah Puch",190,300,200,true,TipoEnemigo.AH_PUCH);
            default:
                throw new IllegalArgumentException("Tipo de enemigo no valido: " + tipo);
        }
    }

    public static Enemigo crearAleatorio(List<TipoEnemigo> posibles){
        System.out.println("[DEBUG FABRICA] Lista recibida: " + posibles);
        if(posibles == null || posibles.isEmpty()){
            System.out.println("[DEBUG FABRICA] La lista es null o está vacía. Revisa el nombre en mapa.json y Zona.java");
            return null;
        }
        TipoEnemigo elegido = posibles.get(r.nextInt(posibles.size()));
        if (elegido == null) {
            System.out.println("[ERROR] Hay un nombre de enemigo en mapa.json que no coincide con TipoEnemigo.");
            return null;
        }
        return crearEnemigo(elegido);
    }
}
