package Agendamento_Medico.Entities;

public class Horarios {
    private String[] especialidades;
    private String[] horarios;
    private boolean[] disponivel;
    public Horarios() {
        this.especialidades = new String[]{"Dentista", "Psicologo", "Dentista", "Cardiologista"};
        this.horarios = new String[]{"10:00", "14:00", "16:00", "08:00"};
        this.disponivel = new boolean[]{true, false, true, true};
    }
    public void exibirMenuEspecialidades() {
        System.out.println("\nEspecialidades disponiveis na clinica:");
        System.out.println("1 - Dentista");
        System.out.println("2 - Psicologo");
        System.out.println("3 - Cardiologista");
    }
    public boolean listarHorarios(String esp) {
        System.out.println("\nHorarios encontrados para " + esp + ":");
        boolean encontrou = false;

        for (int i = 0; i < especialidades.length; i++) {
            if (especialidades[i].equalsIgnoreCase(esp)) {
                String status = disponivel[i] ? "[LIVRE]" : "[OCUPADO]";
                System.out.println(i + " - Consulta com " + especialidades[i] + " as " + horarios[i] + " " + status);
                encontrou = true;
            }
        }
        return encontrou;
    }
    public boolean agendar(int indice) {
        if (indice >= 0 && indice < disponivel.length && disponivel[indice]) {
            disponivel[indice] = false; 
            return true;
        }
        return false;
    }
}