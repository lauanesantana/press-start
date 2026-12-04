package model;

public class Vaga {
    
    private int id;
    private int ongId;
    private String titulo;
    private String descricao;
    private String data;
    private int quantidade;

    public Vaga(int id) {
        setId(id);
    }

    public int getId() {
        return id;
    }

    private void setId(int id) {
        if( id < 0 ) {
            throw new IllegalArgumentException("id não pode ser < 0");
        }
        this.id = id;
    }

    public int getOngId() {
        return ongId;
    }

    public void setOngId(int ongId) {
        if( ongId < 0 ) {
            throw new IllegalArgumentException("ongId não pode ser < 0");
        }
        this.ongId = ongId;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if( titulo == null ) {
            throw new IllegalArgumentException("titulo não pode ser null");
        }
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        if( data == null ) {
            throw new IllegalArgumentException("data não pode ser null");
        }
        this.data = data;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if( quantidade < 0 ) {
            throw new IllegalArgumentException("quantidade não pode ser < 0");
        }
        this.quantidade = quantidade;
    }
    
}
