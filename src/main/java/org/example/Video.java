public class Video {
    protected String titulo;

    public Video(String titulo) {
        this.titulo = titulo;
    }


    public String info() {
        return "" + titulo;
    }
}