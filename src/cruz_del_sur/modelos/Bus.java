package cruz_del_sur.modelos;

import cruz_del_sur.enums.ClaseEnum;

public class Bus {

    private String placa;
    private ClaseEnum clase;
    private int capacidad;
    private double variacionPrecio;

    public Bus(String placa, ClaseEnum clase, int capacidad, double variacionPrecio) {
        setPlaca(placa);
        setClase(clase);
        setCapacidad(capacidad);
        setVariacionPrecio(variacionPrecio);
    }

    // Getters
    public String getPlaca()           { return placa; }
    public ClaseEnum getClase()        { return clase; }
    public int getCapacidad()          { return capacidad; }
    public double getVariacionPrecio() { return variacionPrecio; }

    // Nombre legible de la clase para mostrar en pantalla
    public String getNombreClase() {
        switch (clase) {
            case ICA_EXPRESS:   return "Ica Express  ";
            case EVOLUTION:     return "Evolution    ";
            case SUITE:         return "Suite        ";
            case CONFORT_SUITE: return "Confort Suite";
            default:            return clase.name();
        }
    }

    // Setters con validación
    public void setPlaca(String placa) {
        if (placa == null || placa.trim().isEmpty())
            throw new IllegalArgumentException("La placa no puede estar vacía.");
        this.placa = placa.trim().toUpperCase();
    }

    public void setClase(ClaseEnum clase) {
        if (clase == null)
            throw new IllegalArgumentException("La clase no puede ser nula.");
        this.clase = clase;
    }

    public void setCapacidad(int capacidad) {
        if (capacidad <= 0)
            throw new IllegalArgumentException("La capacidad debe ser mayor a 0.");
        this.capacidad = capacidad;
    }

    public void setVariacionPrecio(double variacionPrecio) {
        if (variacionPrecio < 0)
            throw new IllegalArgumentException("La variación de precio no puede ser negativa.");
        this.variacionPrecio = variacionPrecio;
    }

    @Override
    public String toString() {
        return String.format("Bus[placa=%s, clase=%s, capacidad=%d, variacion=+S/%.2f]",
                placa, getNombreClase(), capacidad, variacionPrecio);
    }
}
