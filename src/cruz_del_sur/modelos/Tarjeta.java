package cruz_del_sur.modelos;

import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Tarjeta {

    private String numero;
    private String titular;
    private String vencimiento;
    private String cvv;

    public Tarjeta(String numero, String titular, String vencimiento, String cvv) {
        setNumero(numero);
        setTitular(titular);
        setVencimiento(vencimiento);
        setCvv(cvv);
    }

    // Getters
    public String getNumero()      { return numero; }
    public String getTitular()     { return titular; }
    public String getVencimiento() { return vencimiento; }
    public String getCvv()         { return cvv; }

    // Setters con validación
    public void setNumero(String numero) {
        if (numero == null || !numero.matches("\\d{16}"))
            throw new IllegalArgumentException("El número de tarjeta debe tener 16 dígitos.");
        this.numero = numero;
    }

    public void setTitular(String titular) {
        if (titular == null || titular.trim().split("\\s+").length < 2)
            throw new IllegalArgumentException("Ingrese el nombre completo del titular.");
        this.titular = titular.trim();
    }

    public void setVencimiento(String vencimiento) {
        try {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("MM/yy");
            YearMonth fechaVenc = YearMonth.parse(vencimiento, fmt);
            if (fechaVenc.isBefore(YearMonth.now()))
                throw new IllegalArgumentException("La tarjeta ya está vencida.");
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Formato de fecha inválido. Use MM/AA (Ej: 12/28).");
        }
        this.vencimiento = vencimiento;
    }

    public void setCvv(String cvv) {
        if (cvv == null || !cvv.matches("\\d{3}"))
            throw new IllegalArgumentException("El CVV debe tener exactamente 3 dígitos.");
        this.cvv = cvv;
    }
}
