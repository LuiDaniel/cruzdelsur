package cruz_del_sur.modelos;

public class Boleta {

    private String codigo;
    private Reserva reserva;
    private double precio;
    private double igv;
    private double descuento;
    private double total;
    private String fechaEmision;
    private String metodoPago;

    public Boleta(String codigo, Reserva reserva, double precio, double descuento, String fechaEmision, String metodoPago) {
        setCodigo(codigo);
        setReserva(reserva);
        setPrecio(precio);
        setDescuento(descuento);
        setFechaEmision(fechaEmision);
        setMetodoPago(metodoPago);
        calcularTotales();
    }

    private void calcularTotales() {
        double base = precio - descuento;
        this.igv   = base * 0.18;
        this.total = base + igv;
    }

    // Getters
    public String getCodigo()       { return codigo; }
    public Reserva getReserva()     { return reserva; }
    public double getPrecio()       { return precio; }
    public double getIgv()          { return igv; }
    public double getDescuento()    { return descuento; }
    public double getTotal()        { return total; }
    public String getFechaEmision() { return fechaEmision; }
    public String getMetodoPago()   { return metodoPago; }

    // Setters con validación
    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty())
            throw new IllegalArgumentException("El código de boleta no puede estar vacío.");
        this.codigo = codigo.trim();
    }

    public void setReserva(Reserva reserva) {
        if (reserva == null)
            throw new IllegalArgumentException("La reserva no puede ser nula.");
        this.reserva = reserva;
    }

    public void setPrecio(double precio) {
        if (precio < 0)
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        this.precio = precio;
    }

    public void setDescuento(double descuento) {
        if (descuento < 0)
            throw new IllegalArgumentException("El descuento no puede ser negativo.");
        this.descuento = descuento;
    }

    public void setFechaEmision(String fechaEmision) {
        if (fechaEmision == null || fechaEmision.trim().isEmpty())
            throw new IllegalArgumentException("La fecha de emisión no puede estar vacía.");
        this.fechaEmision = fechaEmision.trim();
    }

    public void setMetodoPago(String metodoPago) {
        if (metodoPago == null || metodoPago.trim().isEmpty())
            throw new IllegalArgumentException("El método de pago no puede estar vacío.");
        this.metodoPago = metodoPago.trim();
    }

    @Override
    public String toString() {
        return String.format("Boleta[codigo=%s, total=S/%.2f, fecha=%s]", codigo, total, fechaEmision);
    }
}
