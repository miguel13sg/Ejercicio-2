public class Salon {
    private int numero; //Número del salón
    private int capacidad; //Capacidad de personas para e salón
    private double costo; //Costo por hora
    private String tipo; //Tipo de salon
    private boolean disponible; //Disponibilidad del salón
    private Solicitud reserva; //Reserva actual del salón
    //Constructor
    public Salon(int numero, int capacidad, double costo, String tipo)
    {
        this.numero = numero;
        this.capacidad = capacidad;
        this.costo = costo;
        this.tipo = tipo;
        this.disponible = true;
        this.reserva = null;
    }
    //Getters 
    public int getNumero()
    {
        return numero;
    }

    public int getCapacidad()
    {
        return capacidad;
    }

    public double getCosto()
    {
        return costo;
    }

    public String getTipo()
    {
        return tipo;
    }

    public boolean isDisponible()
    {
        return disponible;
    }

    public Solicitud getReserva()
    {
        return reserva;
    }
    //Setter para disponibilidad
    public void setDisponible(boolean a)
    {
        this.disponible = a;
    }
    //Métodos del salón
    //Reserva el salón
    public boolean reservar(Solicitud s)
    {
        if(disponible)
        {
            this.reserva = s;
            this.disponible = false;
            return true;
        }
        return false;
    }
    //Libera el salón
    public void liberar()
    {
        this.disponible = true;
        this.reserva = null;
    }
}