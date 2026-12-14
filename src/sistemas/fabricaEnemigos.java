package sistemas;
 
import java.util.*;
import entidades.Enemigo;
import entidades.TipoEnemigo;

public class fabricaEnemigos {
    private static final Random r = new Random();
    public static Enemigo crearEnemigo(TipoEnemigo tipo){
        switch (tipo){
            case Alux:
                return new Enemigo("Alux", 15, 40,15,false,TipoEnemigo.Alux);
            case Balam: 
                return new Enemigo("Balam", 40, 30,20,false,TipoEnemigo.Balam);
            case Xtabay:
                return new Enemigo("Xtabay",18,30,15,false,TipoEnemigo.Xtabay);
            case Tukuluchu:
                return new Enemigo("Tukuluchu",80,90,50,false,TipoEnemigo.Tukuluchu);
            case Uay_Chivo:
                return new Enemigo("Uay Chivo",25,55,20,false,TipoEnemigo.Uay_Chivo);
            case Camazotz:
                return new Enemigo("Camazotz",90,110,90,false,TipoEnemigo.Camazotz);
            case AH_PUCH:
                return new Enemigo("Ah Puch",190,300,200,true,TipoEnemigo.AH_PUCH);
            default:
                throw new IllegalArgumentException("Tipo de enemigo no valido: " + tipo);
        }
    }

    public static Enemigo crearAleatorio(List<TipoEnemigo> posibles){
        if(posibles == null || posibles.isEmpty()){
            return null;
        }
        TipoEnemigo elegido = posibles.get(r.nextInt(posibles.size()));
        return crearEnemigo(elegido);
    }
}
