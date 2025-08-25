public class Solicitud {
    private String name; //Nombre del cliente
    private String encargado; //Nombre del encargado del evento
    private double fecha; //Fecha del evento
    private double horario; //Horario del evento
    private String tipoEvento; //Tipo de evento
    private boolean pagado; //Indica si el evento ya fue pagado
    //Constructor
    public Solicitud(String name, String encargado, double fecha, double horario, String tipoEvento, boolean pagado)
    {
        this.name = name;
        this.fecha = fecha;
        this.horario = horario;
        this.tipoEvento = tipoEvento;
        this.pagado = pagado;
    }
    //Getters de la clase
    public String getName()
    {
        return name;
    }

    public String getEncargado()
    {
        return encargado;
    }

    public double getFecha()
    {
        return fecha;
    }

    public double getHorario()
    {
        return horario;
    }
    
    public String getTipoEvento()
    {
        return tipoEvento;
    }
    public boolean isPagado()
    {
        return pagado;
    }
}
