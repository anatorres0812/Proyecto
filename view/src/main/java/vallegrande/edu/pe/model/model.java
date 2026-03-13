package vallegrande.edu.pe.model;

public class model {

    private String codigoPrestamo;
    private String nombreEstudiante;
    private String codigoEstudiante;
    private String libro;
    private String fechaPrestamo;
    private String fechaDevolucion;

    public model(String codigoPrestamo, String nombreEstudiante,
                 String codigoEstudiante, String libro,
                 String fechaPrestamo, String fechaDevolucion){

        this.codigoPrestamo = codigoPrestamo;
        this.nombreEstudiante = nombreEstudiante;
        this.codigoEstudiante = codigoEstudiante;
        this.libro = libro;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
    }

    public String getCodigoPrestamo(){
        return codigoPrestamo;
    }

    public String getNombreEstudiante(){
        return nombreEstudiante;
    }

    public String getCodigoEstudiante(){
        return codigoEstudiante;
    }

    public String getLibro(){
        return libro;
    }

    public String getFechaPrestamo(){
        return fechaPrestamo;
    }

    public String getFechaDevolucion(){
        return fechaDevolucion;
    }
}