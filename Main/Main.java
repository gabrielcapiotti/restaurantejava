package Main;

import Modelos.*;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        // Criando restaurante (10 mesas, cada mesa comporta até 4 pessoas)
        Restaurante restaurante = new Restaurante("Cantina da Vovó", 10, 4);

        // Criando usuários
        Usuario u1 = new Usuario("João Silva", "joao@email.com", "119999999");
        Usuario u2 = new Usuario("Maria Souza", "maria@email.com", "118888888");
        Usuario u3 = new Usuario("Carlos Lima", "carlos@email.com", "117777777");

        // Criando horários de reserva
        LocalDateTime hoje20h = LocalDateTime.now().withHour(20).withMinute(0).withSecond(0).withNano(0);
        LocalDateTime hoje21h = LocalDateTime.now().withHour(21).withMinute(0).withSecond(0).withNano(0);

        // Criando reservas
        
        GerenciadorReserva r1 = new GerenciadorReserva(u1, restaurante, hoje20h, 8, "Mesa perto da janela", 90);
        GerenciadorReserva r2 = new GerenciadorReserva(u2, restaurante, hoje20h, 25, "Aniversário", 120);
        GerenciadorReserva r3 = new GerenciadorReserva(u3, restaurante, hoje21h, 5, null, 60);

        // Tentando adicionar reservas
        restaurante.adicionarReserva(r1); // Deve confirmar (8 pessoas = 2 mesas)
        restaurante.adicionarReserva(r2); // Deve confirmar se couber (25 pessoas = 7 mesas)
        restaurante.adicionarReserva(r3); // Pode falhar se não houver mesas livres

        restaurante.listarReservasDoDiaFormatadas(hoje20h.getYear(), hoje20h.getMonthValue(), hoje20h.getDayOfMonth());
    }
}
