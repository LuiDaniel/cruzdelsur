package cruz_del_sur.modelos;

import cruz_del_sur.enums.EstadoEnum;

public class Reserva {

    private String id;
    private Usuario usuario;
    private Viaje viaje;
    private EstadoEnum estado;
    private String fechaReserva;

    public Reserva(String id, Usuario usuario, Viaje viaje, String fechaReserva) {
        setId(id);
        setUsuario(usuario);
        setViaje(viaje);
        setFechaReserva(fechaReserva);
        this.estado = EstadoEnum.ACTIVA;
    }

    // Getters
    public String getId()             { return id; }
    public Usuario getUsuario()       { return usuario; }
    public Viaje getViaje()           { return viaje; }
    public EstadoEnum getEstado()     { return estado; }
    public String getFechaReserva()   { return fechaReserva; }

    // Setters con validación
    public void setId(String id) {
        if (id == null || id.trim().isEmpty())
            throw new IllegalArgumentException("El ID de reserva no puede estar vacío.");
        this.id = id.trim();
    }

    public void setUsuario(Usuario usuario) {
        if (usuario == null)
            throw new IllegalArgumentException("El usuario no puede ser nulo.");
        this.usuario = usuario;
    }

    public void setViaje(Viaje viaje) {
        if (viaje == null)
            throw new IllegalArgumentException("El viaje no puede ser nulo.");
        this.viaje = viaje;
    }

    public void setEstado(EstadoEnum estado) {
        if (estado == null)
            throw new IllegalArgumentException("El estado no puede ser nulo.");
        this.estado = estado;
    }

    public void setFechaReserva(String fechaReserva) {
        if (fechaReserva == null || fechaReserva.trim().isEmpty())
            throw new IllegalArgumentException("La fecha de reserva no puede estar vacía.");
        this.fechaReserva = fechaReserva.trim();
    }

    @Override
    public String toString() {
        return String.format("Reserva[id=%s, usuario=%s, viaje=%s->%s, estado=%s]",
                id, usuario.getNombre(),
                viaje.getRuta().getOrigen(), viaje.getRuta().getDestino(),
                estado);
    }
}
