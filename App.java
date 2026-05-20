import java.util.ArrayList;
import java.util.List;

import Personagens.Atirador;
import Personagens.Lutador;
import Personagens.Mago;
import Personagens.Personagem;

public class App {
    public static void main(String[] args) throws Exception {
        List<Personagem> campeões = new ArrayList<>();
        campeões.add(new Atirador("Saul", 230, 400, 83, "Super tiro"));
        campeões.add(new Lutador("Juan", 150, 650, 72, "Julgamento"));
        campeões.add(new Mago("Kespler", 298, 300, 31, "Cura divina"));

        
        ((Atirador) campeões.get(0)).atacar(campeões.get(2));
        ((Atirador) campeões.get(0)).atacar(campeões.get(2));
        ((Atirador) campeões.get(0)).atacar(campeões.get(2));
        ((Atirador) campeões.get(0)).atacar(campeões.get(2));
        ((Atirador) campeões.get(0)).atacar(campeões.get(2));
        
        

    }
}
