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
    public int contarCancionesDeArtista(String artista) {
        int contador = 0;

        for (Cancion c : canciones) {
            if (c.getArtista().equals(artista)) {
                contador = contador + 1;
            }
        }

        return contador;
    }

    public Cancion buscarPorTitulo(String titulo) {

        for (Cancion c : canciones) {

            if (c.getTitulo().equals(titulo)) {
                return c;
            }

        }

        return null;
    }

    public Cancion cancionMasLarga() {
        Cancion masLarga = null;

        for (Cancion c : canciones) {
            if (masLarga == null || c.getDuracion() >
                    masLarga.getDuracion()) {
                masLarga = c;
            }
        }

        return masLarga;
    }

    public boolean eliminarCancion(String titulo) {
        Cancion c = buscarPorTitulo(titulo);

        if (c != null) {
            canciones.remove(c);
            return true;
        }

        return false;
    }

    public void mostrarCancionesDeArtista(String artista) {
        for (Cancion c : canciones) {
            if (c.getArtista().equals(artista)) {
                System.out.println("- " + c.getTitulo());
            }
        }
    }


}
