package cruz_del_sur.modelos;

public class Viaje {

    private String id;
    private Ruta ruta;
    private Bus bus;
    private String fechaSalida;
    private String horaPartida;
    private int asientosDisp;

    public Viaje(String id, Ruta ruta, Bus bus, String fechaSalida, String horaPartida, int asientosDisp) {
        setId(id);
        setRuta(ruta);
        setBus(bus);
        setFechaSalida(fechaSalida);
        setHoraPartida(horaPartida);
        setAsientosDisp(asientosDisp);
    }

    // Getters
    public String getId()          { return id; }
    public Ruta getRuta()          { return ruta; }
    public Bus getBus()            { return bus; }
    public String getFechaSalida() { return fechaSalida; }
    public String getHoraPartida() { return horaPartida; }
    public int getAsientosDisp()   { return asientosDisp; }

    // Setters con validación
    public void setId(String id) {
        if (id == null || id.trim().isEmpty())
            throw new IllegalArgumentException("El ID de viaje no puede estar vacío.");
        this.id = id.trim();
    }

    public void setRuta(Ruta ruta) {
        if (ruta == null)
            throw new IllegalArgumentException("La ruta no puede ser nula.");
        this.ruta = ruta;
    }

    public void setBus(Bus bus) {
        if (bus == null)
            throw new IllegalArgumentException("El bus no puede ser nulo.");
        this.bus = bus;
    }

    public void setFechaSalida(String fechaSalida) {
        if (fechaSalida == null || fechaSalida.trim().isEmpty())
            throw new IllegalArgumentException("La fecha de salida no puede estar vacía.");
        this.fechaSalida = fechaSalida.trim();
    }

    public void setHoraPartida(String horaPartida) {
        if (horaPartida == null || horaPartida.trim().isEmpty())
            throw new IllegalArgumentException("La hora de partida no puede estar vacía.");
        this.horaPartida = horaPartida.trim();
    }

    public void setAsientosDisp(int asientosDisp) {
        if (asientosDisp < 0)
            throw new IllegalArgumentException("Los asientos disponibles no pueden ser negativos.");
        this.asientosDisp = asientosDisp;
    }

    public void reducirAsiento() {
        if (asientosDisp <= 0)
            throw new IllegalStateException("No hay asientos disponibles.");
        this.asientosDisp--;
    }

    public void aumentarAsiento() {
        this.asientosDisp++;
    }

    public double getPrecioFinal() {
        return ruta.getPrecio() + bus.getVariacionPrecio();
    }

    @Override
    public String toString() {
        return String.format("Viaje[id=%s, %s->%s, fecha=%s, hora=%s, asientos=%d, precio=S/%.2f]",
                id, ruta.getOrigen(), ruta.getDestino(), fechaSalida, horaPartida, asientosDisp, getPrecioFinal());
    }
}
