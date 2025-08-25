public class Controlador {
    private Salon[] salones; //Lista de salones
    private Solicitud[] listaEspera; //Lista de espera
    private int indexSalon = 0; //Índice para salones
    private int indexEspera = 0; //Índice para lista de espera
    //Constructor
    public Controlador(int maxSalones, int maxEspera)
    {
        salones = new Salon[maxSalones];
        listaEspera = new Solicitud[maxEspera];
    }
    //Métodos
    //Crea un nuevo salón
    public void crearSalon(int n, int c, double co, String t)
    {
        if(indexSalon < salones.length)
        {
            salones[indexSalon++] = new Salon(n, c, co, t);
        }
    }
    //Asigna un salón a una solicitud
    public String asignarSalon(Solicitud s)
    {
        for(int i = 0; i < salones.length; i++)
        {
            Salon actual = salones[i];
            if(actual != null && actual.isDisponible())
            {
                if(!s.isPagado())
                {
                    agregarListaEspera(s);
                    return "La solicitud no ha sido pagada. Ha sido añadida a la lista de espera.";
                }
                if(actual.getTipo().equalsIgnoreCase("Grande") && !s.getTipoEvento().equalsIgnoreCase("VIP"))
                {
                    agregarListaEspera(s);
                    return "El salón grande solo está disponible para eventos VIP. Su solicitud ha sido añadida a la lista de espera.";
                }
                actual.reservar(s);
                return "Salón No. " + actual.getNumero() + " asignado exitosamente al evento: " + s.getName();
            }
        }
        agregarListaEspera(s);
        return "No hay salones disponibles. Su solicitud ha sido añadida a la lista de espera.";
    }
    //Agrega una solicitud a la lista de espera
    private void agregarListaEspera(Solicitud s)
    {
        if(indexEspera < listaEspera.length)
        {
            listaEspera[indexEspera++] = s;
        }
    }
    //Getters de la clase
    public Salon[] getSalones()
    {
        return salones;
    }

    public Solicitud[] getListaEspera()
    {
        return listaEspera;
    }
}