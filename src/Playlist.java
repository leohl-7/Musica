
import java.util.ArrayList;

public class Playlist {

    private String nombre;
    private ArrayList<Cancion> canciones;

    public Playlist(String nombre) {
        this.nombre = nombre;
        this.canciones = new ArrayList<>();
    }

    public void agregarCancion(Cancion c) {
        canciones.add(c);
    }

    public int getNumeroCanciones() {
        return canciones.size();
    }

    public int calcularDuracionTotal() {
        int total = 0;

        for (Cancion cancion : canciones) {
            total = total + cancion.getDuracion();
        }

        return total;
    }

    public void mostrarPlaylist() {
        System.out.println("Playlist: " + nombre);

        for (Cancion cancion : canciones) {
            System.out.println("- " + cancion.getTitulo()
                    + " (" + cancion.getArtista()
                    + ") - " + cancion.getDuracion() + " s");
        }
    }
}
