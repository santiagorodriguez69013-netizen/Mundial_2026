package com.mundial2026.app;

import com.mundial2026.data.DataLoader;
import com.mundial2026.model.Team;
import com.mundial2026.model.Stadium;
import com.mundial2026.model.Referee;
import com.mundial2026.model.Player;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class Main {

    private static List<Team> teams;
    private static String[] args;

    public static void main(String[] args) {
        Main.args = args;
        SwingUtilities.invokeLater(Main::createAndShowGui);
    }
    private static void createAndShowGui() {

        JFrame frame = new JFrame("Mundial 2026 - Información");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setSize(1000, 650);

        JTabbedPane tabs = new JTabbedPane();

        List<Team> teams = DataLoader.loadTeams();
        List<Stadium> stadiums = DataLoader.loadStadiums();
        List<Referee> refs = DataLoader.loadRefs();

        String[] resultCols = {"Grupo", "Equipo A", "Equipo B", "Resultado"};
        DefaultTableModel resultModel = new DefaultTableModel(resultCols, 0);

        resultModel.addRow(new Object[]{"A", "México", "Sudáfrica", "2 - 0"});
        resultModel.addRow(new Object[]{"A", "Corea del Sur", "Chequia", "2 - 1"});
        resultModel.addRow(new Object[]{"A", "México", "Chequia", "1 - 0"});
        resultModel.addRow(new Object[]{"A", "Sudáfrica", "Corea del Sur", "1 - 1"});

        resultModel.addRow(new Object[]{"B", "Canadá", "Bosnia", "1 - 1"});
        resultModel.addRow(new Object[]{"B", "Qatar", "Suiza", "1 - 1"});
        resultModel.addRow(new Object[]{"B", "Suiza", "Bosnia", "4 - 1"});
        resultModel.addRow(new Object[]{"B", "Canadá", "Qatar", "6 - 0"});

        resultModel.addRow(new Object[]{"C", "Brasil", "Marruecos", "1 - 1"});
        resultModel.addRow(new Object[]{"C", "Haití", "Escocia", "0 - 1"});
        resultModel.addRow(new Object[]{"C", "Escocia", "Marruecos", "0 - 3"});
        resultModel.addRow(new Object[]{"C", "Brasil", "Haití", "4 - 0"});

        resultModel.addRow(new Object[]{"D", "Estados Unidos", "Paraguay", "4 - 1"});
        resultModel.addRow(new Object[]{"D", "Australia", "Turquía", "2 - 0"});
        resultModel.addRow(new Object[]{"D", "EE.UU.", "Turquía", "3 - 4"});
        resultModel.addRow(new Object[]{"D", "Australia", "Paraguay", "1 - 2"});

        resultModel.addRow(new Object[]{"E", "Alemania", "Curazao", "7 - 1"});
        resultModel.addRow(new Object[]{"E", "Costa de Marfil", "Ecuador", "1 - 0"});
        resultModel.addRow(new Object[]{"E", "Alemania", "Costa de Marfil", "3 - 2"});
        resultModel.addRow(new Object[]{"E", "Ecuador", "Curazao", "2 - 0"});

        resultModel.addRow(new Object[]{"F", "Países Bajos", "Japón", "2 - 2"});
        resultModel.addRow(new Object[]{"F", "Suecia", "Túnez", "5 - 1"});
        resultModel.addRow(new Object[]{"F", "Suecia", "Países Bajos", "0 - 3"});
        resultModel.addRow(new Object[]{"F", "Japón", "Túnez", "1 - 0"});

        resultModel.addRow(new Object[]{"G", "Bélgica", "Egipto", "1 - 1"});
        resultModel.addRow(new Object[]{"G", "Irán", "Nueva Zelanda", "2 - 2"});
        resultModel.addRow(new Object[]{"G", "Irán", "Bélgica", "2 - 4"});
        resultModel.addRow(new Object[]{"G", "Nueva Zelanda", "Egipto", "1 - 3"});

        resultModel.addRow(new Object[]{"H", "España", "Cabo Verde", "0 - 0"});
        resultModel.addRow(new Object[]{"H", "Arabia Saudita", "Uruguay", "1 - 1"});
        resultModel.addRow(new Object[]{"H", "España", "Arabia Saudita", "0 - 1"});
        resultModel.addRow(new Object[]{"H", "Uruguay", "Cabo Verde", "1 - 0"});

        resultModel.addRow(new Object[]{"I", "Francia", "Senegal", "3 - 1"});
        resultModel.addRow(new Object[]{"I", "Irak", "Noruega", "1 - 4"});
        resultModel.addRow(new Object[]{"I", "Francia", "Irak", "6 - 0"});
        resultModel.addRow(new Object[]{"I", "Noruega", "Senegal", "2 -2"});

        resultModel.addRow(new Object[]{"J", "Argentina", "Argelia", "3 - 0"});
        resultModel.addRow(new Object[]{"J", "Austria", "Jordania", "3 - 1"});
        resultModel.addRow(new Object[]{"J", "Argentina", "Austria", "2 - 0"});
        resultModel.addRow(new Object[]{"J", "Argelia", "Jordania", "0 - 0"});

        resultModel.addRow(new Object[]{"K", "Portugal", "Congo DR", "1 - 1"});
        resultModel.addRow(new Object[]{"K", "Uzbekistán", "Colombia", "1 - 3"});
        resultModel.addRow(new Object[]{"K", "Portugal", "Uzbekistán", "0 - 2"});
        resultModel.addRow(new Object[]{"K", "Colombia", "Congo DR", "2 - 1"});

        resultModel.addRow(new Object[]{"L", "Inglaterra", "Croacia", "4 - 2"});
        resultModel.addRow(new Object[]{"L", "Ghana", "Panamá", "1 - 0"});
        resultModel.addRow(new Object[]{"L", "Inglaterra", "Ghana", "3 - 0"});
        resultModel.addRow(new Object[]{"L", "Croacia", "Panamá", "5 - 2"});

        JTable resultTable = new JTable(resultModel);
        tabs.add("Resultados", new JScrollPane(resultTable));

// Tabla de posiciones (ejemplo con algunos grupos)
        String[] posCols = {"Equipo", "Puntos", "GF", "GC"};
        DefaultTableModel posModel = new DefaultTableModel(posCols, 0);

// Grupo A
        posModel.addRow(new Object[]{"México", 3, 2, 0});
        posModel.addRow(new Object[]{"Corea del Sur", 3, 2, 1});
        posModel.addRow(new Object[]{"Sudáfrica", 0, 0, 2});
        posModel.addRow(new Object[]{"Chequia", 0, 1, 2});

// Grupo B
        posModel.addRow(new Object[]{"Canadá", 1, 1, 1});
        posModel.addRow(new Object[]{"Bosnia", 1, 1, 1});
        posModel.addRow(new Object[]{"Qatar", 1, 1, 1});
        posModel.addRow(new Object[]{"Suiza", 1, 1, 1});

// Grupo C
        posModel.addRow(new Object[]{"Brasil", 1, 1, 1});
        posModel.addRow(new Object[]{"Marruecos", 1, 1, 1});
        posModel.addRow(new Object[]{"Escocia", 3, 1, 0});
        posModel.addRow(new Object[]{"Haití", 0, 0, 1});

// Grupo D
        posModel.addRow(new Object[]{"Estados Unidos", 3, 4, 1});
        posModel.addRow(new Object[]{"Australia", 3, 2, 0});
        posModel.addRow(new Object[]{"Paraguay", 0, 1, 4});
        posModel.addRow(new Object[]{"Turquía", 0, 0, 2});

// Grupo E
        posModel.addRow(new Object[]{"Alemania", 3, 7, 1});
        posModel.addRow(new Object[]{"Costa de Marfil", 3, 1, 0});
        posModel.addRow(new Object[]{"Ecuador", 0, 0, 1});
        posModel.addRow(new Object[]{"Curazao", 0, 1, 7});

        JTable posTable = new JTable(posModel);
        tabs.add("Posiciones", new JScrollPane(posTable));


        String[] teamCols = {"País", "Confederacion", "Grupo", "Ver jugadores"};
        DefaultTableModel teamModel = new DefaultTableModel(teamCols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Team t : teams) {
            teamModel.addRow(new Object[] {
                    t.country, t.confederation, t.group, "Ver jugadores"});
        }

        JTable teamTable = new JTable(teamModel);
        teamTable.setRowHeight(25);

        teamTable.getColumn("Ver jugadores").setCellRenderer(new ButtonRenderer());
        teamTable.getColumn("Ver jugadores").setCellEditor(new ButtonEditor(new JCheckBox(), teams));

        tabs.add("Equipos", new JScrollPane(teamTable));

        String[] stadiumCols = {"Estadio", "Ciudad", "País", "Capacidad"};
        DefaultTableModel stadiumModel = new DefaultTableModel(stadiumCols, 0);

        for (Stadium s : stadiums) {
            stadiumModel.addRow(new Object[]{s.name, s.city, s.country, s.capacity});
        }
        JTable stadiumTable = new JTable(stadiumModel);
        stadiumTable.setRowHeight(22);
        tabs.add("Estadios", new JScrollPane(stadiumTable));

        String[] refCols = {"Nombre", "País", "Rol"};
        DefaultTableModel refModel = new DefaultTableModel(refCols, 0);

        for (Referee r : refs) {
            refModel.addRow(new Object[]{r.name, r.country, r.role});
        }
        JTable refTable = new JTable(refModel);
        refTable.setRowHeight(22);
        tabs.add("Árbitros", new JScrollPane(refTable));

        frame.add(tabs);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    public static void setTeams(List<Team> teams) {
        Main.teams = teams;
    }
    public static String[] getArgs() {
        return args;
    }
    public static List<Team> getTeams() {
        return teams;
    }
    static class ButtonRenderer extends JButton implements javax.swing.table.TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
        }
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus,
                                                       int row, int column) {
            // Mostrar el texto que venga en la celda (por ejemplo "Ver jugadores")
            setText(value == null ? "" : value.toString());
            return this;
        }
    }
    static class ButtonEditor extends DefaultCellEditor {
        protected JButton button;
        private String label;
        private boolean clicked;
        private final List<Team> teams; // lista de equipos para acceder a los jugadores
        private int row; // fila donde se hizo clic

        public ButtonEditor(JCheckBox checkBox, List<Team> teams) {
            super(checkBox);
            this.teams = teams;
            button = new JButton();
            button.setOpaque(true);
            button.addActionListener(event -> actionPerformed(event));
        }
        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                                                     boolean isSelected, int row, int column) {
            label = (value == null) ? "" : value.toString();
            button.setText(label);
            clicked = true;
            this.row = row;
            return button;
        }
        @Override
        public Object getCellEditorValue() {
            // Cuando se termina la edición y el botón fue clicado, abrimos el diálogo
            if (clicked) {
                // Protección por si la lista de equipos no tiene esa fila
                if (row >= 0 && row < teams.size()) {
                    showPlayersDialog(teams.get(row));
                } else {
                    // Si no hay equipo, mostrar mensaje (evita errores)
                    JOptionPane.showMessageDialog(null, "Equipo no disponible");
                }
            }
            clicked = false;
            return label;
        }
        @Override
        public boolean stopCellEditing() {
            clicked = false;
            return super.stopCellEditing();
        }
        private void showPlayersDialog(Team team) {
            JDialog dialog = new JDialog((Frame) null, "Jugadores - " + team.country, true);

            String[] cols = {"Número", "Nombre", "Posición"};
            DefaultTableModel model = new DefaultTableModel(cols, 0);

            if (team.players != null) {
                for (Player p : team.players) {
                    model.addRow(new Object[]{p.number, p.name, p.position});
                }
            }
            JTable table = new JTable(model);
            table.setRowHeight(22);

            dialog.add(new JScrollPane(table));
            dialog.setSize(500, 400);
            dialog.setLocationRelativeTo(null);
            dialog.setVisible(true);
        }
        private void actionPerformed(ActionEvent e) {
            fireEditingStopped();
        }
    }
}
