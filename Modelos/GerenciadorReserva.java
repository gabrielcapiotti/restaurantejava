package Modelos;
import java.time.LocalDateTime;
import java.util.UUID;

public class GerenciadorReserva {
    public enum Status {
        PENDENTE, CONFIRMADA, CANCELADA, FINALIZADA
    }

    private String id;
    private Usuario usuario;
    private Restaurante restaurante;
    private LocalDateTime horario;
    private int numeroPessoas;
    private String observacoes;
    private Status status;
    private int duracaoMinutos;

    public GerenciadorReserva(Usuario usuario, Restaurante restaurante, LocalDateTime horario, int numeroPessoas,String observacoes, int duracaoMinutos){
        if (numeroPessoas <= 0) throw new IllegalArgumentException("Número de pessoas deve ser maior que zero.");
        if(horario.isBefore(LocalDateTime.now())) throw new IllegalArgumentException("Não é possível reservar para o passado.");

        this.id = UUID.randomUUID().toString();
        this.usuario = usuario;
        this.restaurante = restaurante;
        this.horario = horario;
        this.numeroPessoas = numeroPessoas;
        this.observacoes = observacoes;
        this.duracaoMinutos = duracaoMinutos;
        this.status = Status.PENDENTE;
    }

    // ============ Getters ============ //

    public String getId(){
        return id;
    }

    public Usuario getUsuario(){
        return usuario;
    }

    public Restaurante getRestaurante(){
        return restaurante;
    }

    public LocalDateTime getHorario(){
        return horario;
    }

    public int getNumeroPessoas(){
        return numeroPessoas;
    }

    public String getObservacoes(){
        return observacoes;
    }

    public Status getStatus(){
        return status;
    }

    public int getDuracaoMinutos(){
        return duracaoMinutos;
    }

    // ============= Métodos ============ //

    public void confirmarReserva(){
        this.status = Status.CONFIRMADA;
    }

    public void cancelarReserva(){
        this.status = Status.CANCELADA;
    }

    public void finalizarReserva(){
        this.status = Status.FINALIZADA;
    }

    public boolean isAtiva(){
        return status == Status.PENDENTE || status == Status.CONFIRMADA;
    }

    @Override
    public String toString() {
        return "[Reserva " + id.substring(0, 6) + "] " +
                numeroPessoas + " pessoas no restaurante " + restaurante.getNome() +
                " feita por " + usuario.getNome() + " em " + horario +
                " | Status: " + status +
                (observacoes != null ? " | Obs: " + observacoes : "");
    }


    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";

// Método para exibir uma reserva colorida
    public void exibirReserva() {
        String statusColor;
        switch (getStatus()) {
            case CONFIRMADA -> statusColor = GREEN + getStatus() + RESET;
            case CANCELADA -> statusColor = RED + getStatus() + RESET;
            case PENDENTE -> statusColor = YELLOW + getStatus() + RESET;
            default -> statusColor = getStatus().toString();
        }

        System.out.printf("| %-15s | %-20s | %-16s | %-10d | %-15s |\n",
                getUsuario().getNome(),
                getRestaurante().getNome(),
                getHorario(),
                getNumeroPessoas(),
                statusColor);
    }

}
