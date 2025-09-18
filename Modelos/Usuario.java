package Modelos;
import java.util.ArrayList;
import java.util.List;

public class Usuario{
    private String nome;
    private String email;
    private String telefone;
    private List<GerenciadorReserva> reservas;

    public Usuario(String nome, String email, String telefone){
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.reservas = new ArrayList<>();
    }
    // ========== Getters ========== //
    public String getNome(){
        return nome;
    }

    public String getEmail(){
        return email;
    }

    public String getTelefone(){
        return telefone;
    }

    public List<GerenciadorReserva> getReservas(){
        return reservas;
    }

    // ---------- Métodos ---------- //
    public void adicionarReserva(GerenciadorReserva reserva){
        reservas.add(reserva);
        System.out.println("Reserva adicionada para " + nome + " no restaurante " + reserva.getRestaurante().getNome() + " em " + reserva.getHorario());
    }

    public int contarReservasDia(int ano, int mes, int dia){
        int count = 0;
        for(GerenciadorReserva r : reservas){
            if (r.getHorario().getYear() == ano && r.getHorario().getMonthValue() == mes && r.getHorario(). getDayOfMonth() == dia) {
                count++;
            }
        }
        return count;
    }

}






