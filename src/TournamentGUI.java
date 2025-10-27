
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.List;

public class TournamentGUI extends JFrame {

    private TournamentManager manager;
    private Tournament currentTournament;

    private JPanel mainPanel;
    private CardLayout cardLayout;

    private JPanel mainMenuPanel, tournamentMenuPanel;
    private JTable teamTable;
    private DefaultTableModel tableModel;

    public TournamentGUI() {
        manager = new TournamentManager();

        setTitle("Sports Tournament Manager");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        createMainMenu();
        createTournamentMenu();

        add(mainPanel);
        cardLayout.show(mainPanel, "MAIN");
    }

    // Main menu
    private void createMainMenu() {
        mainMenuPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);

        JButton addTournamentBtn = new JButton("Add Tournament");
        JButton editTournamentBtn = new JButton("Edit Tournament");
        JButton exitBtn = new JButton("Exit");

        gbc.gridx = 0; gbc.gridy = 0; mainMenuPanel.add(addTournamentBtn, gbc);
        gbc.gridy = 1; mainMenuPanel.add(editTournamentBtn, gbc);
        gbc.gridy = 2; mainMenuPanel.add(exitBtn, gbc);

        addTournamentBtn.addActionListener(e -> addTournamentDialog());
        editTournamentBtn.addActionListener(e -> editTournamentDialog());
        exitBtn.addActionListener(e -> System.exit(0));

        mainPanel.add(mainMenuPanel, "MAIN");
    }

    // Tournament menu
    private void createTournamentMenu() {
        tournamentMenuPanel = new JPanel(new BorderLayout());

        JPanel topPanel = new JPanel();
        JButton addTeamBtn = new JButton("Add Team");
        JButton updateResultBtn = new JButton("Update Result");
        JButton backBtn = new JButton("Back to Main Menu");
        topPanel.add(addTeamBtn);
        topPanel.add(updateResultBtn);
        topPanel.add(backBtn);
        tournamentMenuPanel.add(topPanel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new String[]{"Team Name","Matches","Wins","Draws","Defeats","Points"},0);
        teamTable = new JTable(tableModel);
        tournamentMenuPanel.add(new JScrollPane(teamTable), BorderLayout.CENTER);

        addTeamBtn.addActionListener(e -> addTeamDialog());
        updateResultBtn.addActionListener(e -> updateResultDialog());
        backBtn.addActionListener(e -> {
            currentTournament = null;
            cardLayout.show(mainPanel, "MAIN");
        });

        mainPanel.add(tournamentMenuPanel, "TOURNAMENT");
    }

    private void addTournamentDialog() {
        JTextField nameField = new JTextField();
        String[] sports = {"Cricket", "Football"};
        JComboBox<String> sportBox = new JComboBox<>(sports);

        Object[] message = {"Tournament Name:", nameField, "Sport:", sportBox};

        int option = JOptionPane.showConfirmDialog(this, message, "Add Tournament", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String name = nameField.getText().trim();
            String sport = (String)sportBox.getSelectedItem();
            if (!name.isEmpty()) {
                manager.createTournament(name, sport);
                JOptionPane.showMessageDialog(this, "Tournament added successfully!");
            }
        }
    }

    private void editTournamentDialog() {
        List<Tournament> tournaments = manager.getAllTournaments();
        if (tournaments.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No tournaments found!");
            return;
        }

        String[] tournamentNames = tournaments.stream().map(Tournament::getName).toArray(String[]::new);
        String selectedName = (String) JOptionPane.showInputDialog(this, "Select Tournament:", "Edit Tournament",
                JOptionPane.PLAIN_MESSAGE, null, tournamentNames, tournamentNames[0]);

        if (selectedName != null) {
            currentTournament = tournaments.stream()
                    .filter(t -> t.getName().equals(selectedName))
                    .findFirst()
                    .orElse(null);

            if (currentTournament != null) {
                loadTeamTable();
                cardLayout.show(mainPanel, "TOURNAMENT");
            }
        }
    }

    private void addTeamDialog() {
        String teamName = JOptionPane.showInputDialog(this, "Enter Team Name:");
        if (teamName != null && !teamName.trim().isEmpty()) {
            manager.addTeam(teamName, currentTournament.getId());
            loadTeamTable();
        }
    }

    private void updateResultDialog() {
        int row = teamTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a team from the table first!");
            return;
        }

        String teamName = (String) tableModel.getValueAt(row,0);
        JTextField matchesField = new JTextField();
        JTextField winsField = new JTextField();
        JTextField drawsField = new JTextField();
        JTextField defeatsField = new JTextField();

        Object[] message = {
                "Team: " + teamName,
                "Matches:", matchesField,
                "Wins:", winsField,
                "Draws:", drawsField,
                "Defeats:", defeatsField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Update Result", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                int matches = Integer.parseInt(matchesField.getText().trim());
                int wins = Integer.parseInt(winsField.getText().trim());
                int draws = Integer.parseInt(drawsField.getText().trim());
                int defeats = Integer.parseInt(defeatsField.getText().trim());

                manager.updateTeamResult(teamName, currentTournament.getId(), matches, wins, draws, defeats);
                loadTeamTable();
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid input! Please enter numbers only.");
            }
        }
    }

    private void loadTeamTable() {
        tableModel.setRowCount(0);
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM teams WHERE tournament_id=? ORDER BY points DESC, wins DESC")) {
            ps.setInt(1, currentTournament.getId());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                tableModel.addRow(new Object[]{
                        rs.getString("name"),
                        rs.getInt("matches"),
                        rs.getInt("wins"),
                        rs.getInt("draws"),
                        rs.getInt("defeats"),
                        rs.getInt("points")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TournamentGUI gui = new TournamentGUI();
            gui.setVisible(true);
        });
    }
}