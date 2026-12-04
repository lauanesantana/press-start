package model;


public class TipoUsuario {
    
    private int id; 
    private String moduloAdministrativo;
    private String moduloOng;
    private String moduloVoluntario;
    
    
    public TipoUsuario (int id){
        this.id = id; 
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if ( id < 0) {
            throw new IllegalArgumentException ("Id não pode ser = 0"); 
            
        }
        this.id = id; 
    }
    

    public String getModuloAdministrativo() {
        return moduloAdministrativo;
    }

    public void setModuloAdministrativo(String moduloAdministrativo) {
        
        if ( moduloAdministrativo == null ) { 
          throw new IllegalArgumentException ("moduloAdministrativo não pode ser null");   
        }
        this.moduloAdministrativo = moduloAdministrativo; 
    }

    public String getModuloOng() {
        return moduloOng;
    }

    public void setModuloOng(String moduloOng) {
         if ( moduloOng == null ) { 
          throw new IllegalArgumentException ("moduloOng não pode ser null");   
        }
        this.moduloOng = moduloOng;
    }

    public String getModuloVoluntario() {
        return moduloVoluntario;
    }

    public void setModuloVoluntario(String moduloVoluntario) {
        if ( moduloVoluntario == null ) { 
          throw new IllegalArgumentException ("moduloVoluntario não pode ser null");   
        }
        this.moduloVoluntario = moduloVoluntario; 
    }

}
