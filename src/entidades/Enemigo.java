package entidades;
public class Enemigo extends Entidad {
    private TipoEnemigo tipo;
    private int Xp;
    private boolean isBoss;
    public Enemigo(String nombre, int pa, int ps,int xp,boolean isBoss,TipoEnemigo tipo){
        super(nombre, ps, pa);
        this.tipo = tipo;
        this.Xp = xp;
        this.isBoss = isBoss;
    }

    public int getXp(){
        return Xp;
    }

    public boolean getIsBoss(){
        return isBoss;
    }

    public boolean isBoss(){
        return getIsBoss() == true;
    }

    @Override
    public void atacar(Entidad objetivo){
        System.out.println(nombre + "Ataca a "+ objetivo.getNombre()+" con "+ Pa+" puntos de ataque");
        objetivo.recibirDano(Pa);
    }

}
