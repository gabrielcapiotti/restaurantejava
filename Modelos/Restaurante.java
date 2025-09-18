package Modelos;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Restaurante {
    private String nome;
    private int totalMesas;
    private int capacidadePorMesa;
    private List<GerenciadorReserva> reservas;

    public Restaurante(String nome, int totalMesas, int capacidadePorMesa){
        this.nome=nome;
        this.totalMesas=totalMesas;
        this.capacidadePorMesa=capacidadePorMesa;
        this.reservas=new ArrayList<>();
    }

    // ========== Getters ========== //

    public String getNome(){
        return nome;
    }

    public int getTotalMesas(){
        return totalMesas;
    }

    public int getCapacidadePorMesa(){
        return capacidadePorMesa;
    }

    public List<GerenciadorReserva> getReservas(){
        return reservas;
    }

    // =========== Métodos ========== //

    public boolean adicionarReserva(GerenciadorReserva reserva){
        if (verificarDisponibilidade(reserva.getHorario(), reserva.getDuracaoMinutos(), reserva.getNumeroPessoas())) {
            reservas.add(reserva);
            reserva.confirmarReserva();
            System.out.println("✅ Reserva CONFIRMADA para " + reserva.getUsuario().getNome() +
                    " no restaurante " + nome + " em " + reserva.getHorario() +
                    " | Pessoas: " + reserva.getNumeroPessoas());
            return true;
        } else {
            System.out.println("❌ Não foi possível reservar. Restaurante lotado nesse horário.");
            return false;
        }
    }

    public void cancelarReserva(GerenciadorReserva reserva){
        if (reservas.contains(reserva)) {
            reserva.cancelarReserva();
            System.out.println("❌ Reserva cancelada para " + reserva.getUsuario().getNome() +
                " no restaurante " + nome + " em " + reserva.getHorario());
        } else {
            System.out.println("Reserva não encontrada.");
        }
    }

    public void finalizarReserva(GerenciadorReserva reserva){
        if (reservas.contains(reserva)) {
            reserva.finalizarReserva();
            System.out.println("✔️ Reserva finalizada para " + reserva.getUsuario().getNome() +
                " no restaurante " + nome + " em " + reserva.getHorario());
        } else {
            System.out.println("Reserva não encontrada.");
        }
    }

    private int contarMesasOcupadas(LocalDateTime horario, int duracao) {
        int count = 0;
        LocalDateTime fimReservaNova = horario.plusMinutes(duracao);

        for(GerenciadorReserva r : reservas){
            if (r.isAtiva()) {
                LocalDateTime inicioExistente = r.getHorario();
                LocalDateTime fimExistente = inicioExistente.plusMinutes(r.getDuracaoMinutos());


                //verifica conflito de horários entre as interseções//
                if(horario.isBefore(fimExistente) && fimReservaNova.isAfter(inicioExistente)){
                    count += Math.ceil((double) r.getNumeroPessoas() / capacidadePorMesa);
                }
            }
        }
        return count;
    }

    // verificar disponibilidade considerando duração da reserva //
    public boolean verificarDisponibilidade(LocalDateTime horario, int duracao, int numeroPessoas){
        int mesasNecessarias = (int) Math.ceil((double) numeroPessoas / capacidadePorMesa);
        int mesasOcupadas = contarMesasOcupadas(horario, duracao);
        return(mesasOcupadas + mesasNecessarias) <= totalMesas;
    }

    // Método para listar reservas do dia em tabela
    public void listarReservasDoDiaFormatadas(int ano, int mes, int dia) {
        System.out.println("+-----------------+----------------------+------------------+------------+-----------------+");
        System.out.println("| Usuário         | Restaurante          | Horário           | Pessoas    | Status          |");
        System.out.println("+-----------------+----------------------+------------------+------------+-----------------+");

        for (GerenciadorReserva r : reservas) {
            if (r.getHorario().getYear() == ano &&
                r.getHorario().getMonthValue() == mes &&
                r.getHorario().getDayOfMonth() == dia) {
                r.exibirReserva(); // exibe cada reserva com cores
            }
        }

        System.out.println("+-----------------+----------------------+------------------+------------+-----------------+");
    }
}



