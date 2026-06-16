package cruz_del_sur.modelos;

public class Ruta {

    private String id;
    private String origen;
    private String destino;
    private int distanciaKm;
    private int duracion;
    private double precio;

    public Ruta(String id, String origen, String destino, int distanciaKm, int duracion, double precio) {
        setId(id);
        setOrigen(origen);
        setDestino(destino);
        setDistanciaKm(distanciaKm);
        setDuracion(duracion);
        setPrecio(precio);
    }

    // Getters
    public String getId()         { return id; }
    public String getOrigen()     { return origen; }
    public String getDestino()    { return destino; }
    public int getDistanciaKm()   { return distanciaKm; }
    public int getDuracion()      { return duracion; }
    public double getPrecio()     { return precio; }

    // Setters con validación
    public void setId(String id) {
        if (id == null || id.trim().isEmpty())
            throw new IllegalArgumentException("El ID de ruta no puede estar vacío.");
        this.id = id.trim();
    }

    public void setOrigen(String origen) {
        if (origen == null || origen.trim().length() < 2)
            throw new IllegalArgumentException("El origen debe tener al menos 2 caracteres.");
        this.origen = origen.trim();
    }

    public void setDestino(String destino) {
        if (destino == null || destino.trim().length() < 2)
            throw new IllegalArgumentException("El destino debe tener al menos 2 caracteres.");
        this.destino = destino.trim();
    }

    public void setDistanciaKm(int distanciaKm) {
        if (distanciaKm < 0)
            throw new IllegalArgumentException("La distancia no puede ser negativa.");
        this.distanciaKm = distanciaKm;
    }

    public void setDuracion(int duracion) {
        if (duracion <= 0)
            throw new IllegalArgumentException("La duración debe ser mayor a 0.");
        this.duracion = duracion;
    }

    public void setPrecio(double precio) {
        if (precio < 0)
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        this.precio = precio;
    }

    @Override
    public String toString() {
        return String.format("Ruta[id=%s, %s -> %s, %dh, S/%.2f]",
                id, origen, destino, duracion, precio);
    }
}
