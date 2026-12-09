import java.util.ArrayList;

public class Hotel {

    ArrayList<Quarto> quartos = new ArrayList<>();

    public void adicionarQuarto (Quarto quarto){
      quartos.add(quarto);
    }

    public void listarQuarto(){
        System.out.println("==========================");
        System.out.println("     Lista de Quartos     ");
        System.out.println("==========================");

        for (int i = 0; i < quartos.size(); i++){
            System.out.println("Numero: " + quartos.get(i).getNumero());
            System.out.println("Tipo : " + quartos.get(i).getTipo());

            if (quartos.get(i).getDisponibilidade()){
                System.out.println("Disponibilidade : Disponivel");
            } else {
                System.out.println("Disponibilidade : Indisponivel");
            }

            System.out.println();

        }
    }

    public void reservarQuarto(int numeroQuarto){
        for (int i = 0; i < quartos.size(); i++){
            if (quartos.get(i).getNumero() == numeroQuarto){
                if (quartos.get(i).getDisponibilidade()){

                    quartos.get(i).setDisponibilidade(false);
                    System.out.println("Quarto Reservado");
                } else {
                    System.out.println("Quarto Indisponivel");
                }
                return;

            }
        }

        System.out.println("Quarto nao encontrado");
    }

    public void cancelarReserva (int numeroQuarto){
        for (int i = 0; i < quartos.size(); i++){
            if (quartos.get(i).getNumero() == numeroQuarto){
                if (quartos.get(i).getDisponibilidade()){

                    quartos.get(i).setDisponibilidade(false);
                    System.out.println("Quarto nao estava reservado");
                } else {
                    quartos.get(i).setDisponibilidade(true);
                    System.out.println("Reserva Cancelada: ");
                }
                return;

            }
        }

        System.out.println("Quarto nao encontrado");

    }

}
