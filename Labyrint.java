import java.util.*;

class Labyrint{
    int antRader;
    int antKolonner;
    Rute[][] rute;

    public Labyrint(int antRader, int antKolonner) {
        this.antRader = antRader;
        this.antKolonner = antKolonner;
        this.rute = new Rute[antRader][antKolonner];
    }

    public void addRuter(){
        for(int i = 0; i < antRader; i++){
            for(int x = 0; x < antKolonner; x++){
                rute[i][x] = new HvitRute();
            }
        }
    }

    @Override
    public String toString(){
        return antRader + " " + antKolonner + " " +
        "\n" + Arrays.deepToString(rute);
    }

}