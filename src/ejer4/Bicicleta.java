package ejer4;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Bicicleta {
    public static final int KM_REVISION = 500;
    public static final int MESES_REVISION = 6;

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private static int contadorBicicletas = 0;

    private final String codigo;
    private String modelo;
    private double kmTotales;
    private EstadoBici estado;
    private LocalDate fechaUltimaRevision;

    //constructores
    public Bicicleta(String modelo, LocalDate fechaUltimaRevision){
        contadorBicicletas++;
        this.codigo = String.format("B-%03d", contadorBicicletas);
        this.estado = EstadoBici.DISPONIBLE;
        this.kmTotales = 0;
        if(!esModeloValido(modelo)) {
            this.modelo = "DESCONOCIDO";
        } else {
            this.modelo = modelo;
        }
        this.fechaUltimaRevision = fechaUltimaRevision;
    }

    public Bicicleta(String modelo){
        this(modelo, LocalDate.now());
    }

    public static int getContadorBicicletas() {
        return contadorBicicletas;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getModelo() {
        return modelo;
    }

    public boolean setModelo(String modelo) {
        if(!esModeloValido(modelo)){
            return false;
        } else {
            this.modelo = modelo;
            return true;
        }
    }

    public boolean esModeloValido(String modelo){
        return modelo != null && !modelo.isBlank();
    }

    public double getKmTotales() {
        return kmTotales;
    }

    public EstadoBici getEstado() {
        return estado;
    }

    public void setEstado(EstadoBici estado) {
        this.estado = estado;
    }

    public LocalDate getFechaUltimaRevision() {
        return fechaUltimaRevision;
    }

    public static int getBicicletasCreadas(){
        return contadorBicicletas;
    }

    //comportamiento
    public boolean alquilar(){
        if(this.estado != EstadoBici.DISPONIBLE) {
            return false;
        }
        estado = EstadoBici.EN_USO;
        return true;
    }

    public boolean devolver(double km) {
        if (this.estado != EstadoBici.EN_USO || km < 0) {
            return false;
        }
        this.kmTotales += km;
        this.estado = EstadoBici.DISPONIBLE;
        return true;
    }

    public boolean enviarAReparacion() {
        if(this.estado != EstadoBici.DISPONIBLE) {
            return false;
        }
        estado = EstadoBici.EN_REPARACION;
        return true;
    }

    public boolean necesitaRevision(LocalDate hoy){
        LocalDate fechaLimite = this.fechaUltimaRevision.plusMonths(MESES_REVISION);
        return this.kmTotales > KM_REVISION ||
                !fechaLimite.isAfter(hoy);
    }

    @Override
    public String toString() {
        return String.format("%s | %s | %.1f | %s | revision: %s" ,
                this.codigo, this.modelo, this.kmTotales, this.estado, this.fechaUltimaRevision.format(FORMATO));
    }
}
