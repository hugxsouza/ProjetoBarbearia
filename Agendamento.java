package model;

public class Agendamento {

    private Cliente cliente;
    private Barbeiro barbeiro;
    private Servico servico;
    private String data;
    private String horario;

    public Agendamento(Cliente cliente, Barbeiro barbeiro, Servico servico, String data, String horario) {
        this.cliente = cliente;
        this.barbeiro = barbeiro;
        this.servico = servico;
        this.data = data;
        this.horario = horario;
    }

    public String getInfo() {
        return cliente.getNome() + " | " +
               servico.getNome() + " | " +
               data + " | " +
               horario;
    }
}