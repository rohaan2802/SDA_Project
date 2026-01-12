package inventory.ui;

import Business_Logic.ProductService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.Map;

public class ProductSearchPanel extends JPanel {

    private final ProductService productService;

    private JTextField searchField;
    private JTable resultsTable;
    private DefaultTableModel model;
    private JPopupMenu suggestionPopup;
    private JList<String> suggestionList;
    private DefaultListModel<String> suggestionModel;

    public ProductSearchPanel(ProductService productService) {
        this.productService = productService;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(Color.WHITE);

        // Search Bar
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(Color.WHITE);

        JLabel searchLabel = new JLabel("Search Product:");
        searchLabel.setFont(StyleConstants.REGULAR_FONT);
        searchPanel.add(searchLabel);

        searchField = new JTextField(20);
        searchPanel.add(searchField);

        JButton searchBtn = new JButton("Search");
        searchBtn.setBackground(StyleConstants.ACCENT_COLOR);
        searchBtn.setForeground(Color.BLACK);
        searchBtn.addActionListener(e -> performSearch());
        searchPanel.add(searchBtn);

        add(searchPanel, BorderLayout.NORTH);

        // Table
        String[] columns = {"ID", "Name", "Category", "Price", "Stock Quantity"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };

        resultsTable = new JTable(model);
        resultsTable.setAutoCreateRowSorter(true);
        add(new JScrollPane(resultsTable), BorderLayout.CENTER);

        // Auto-complete components
        suggestionPopup = new JPopupMenu();
        suggestionModel = new DefaultListModel<>();
        suggestionList = new JList<>(suggestionModel);
        suggestionList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        suggestionPopup.add(new JScrollPane(suggestionList));
        suggestionPopup.setFocusable(false);
        suggestionList.setFocusable(false);

        suggestionList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                String selected = suggestionList.getSelectedValue();
                if (selected != null) {
                    searchField.setText(selected);
                    suggestionPopup.setVisible(false);
                    performSearch();
                }
            }
        });

        // Auto-search while typing
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                showSuggestions();
                performSearch();
            }
            public void removeUpdate(DocumentEvent e) {
                showSuggestions();
                performSearch();
            }
            public void changedUpdate(DocumentEvent e) {}
        });

        // Keyboard navigation for popup
        addKeyboardListeners();

        performSearch(); // initial load
    }

    // Called from UpdateProductPanel after update
    public void refreshSearch() {
        performSearch();
        showSuggestions();
    }

    public void showSuggestions() {
        String typed = searchField.getText().trim();

        if (typed.isEmpty()) {
            suggestionPopup.setVisible(false);
            return;
        }

        suggestionModel.clear();

        List<String> suggestions = productService.getSearchSuggestions(typed);

        if (suggestions.isEmpty()) {
            suggestionPopup.setVisible(false);
            return;
        }

        for (String s : suggestions) {
            suggestionModel.addElement(s);
        }

        suggestionList.setModel(suggestionModel);
        suggestionPopup.setFocusable(false);
        suggestionList.setFocusable(false);
        suggestionPopup.show(searchField, 0, searchField.getHeight());
        searchField.requestFocusInWindow();
    }

    public void performSearch() {
        String query = searchField.getText().trim();
        model.setRowCount(0);

        List<Map<String, Object>> rows = productService.searchProducts(query);

        for (Map<String, Object> row : rows) {
            Object[] tableRow = {
                    row.get("id"),
                    row.get("name"),
                    row.get("category"),
                    row.get("price"),
                    row.get("stock")
            };
            model.addRow(tableRow);
        }
    }

    private void addKeyboardListeners() {
        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int key = e.getKeyCode();

                if (key == KeyEvent.VK_UP) {
                    int selected = suggestionList.getSelectedIndex();
                    if (selected > 0) {
                        suggestionList.setSelectedIndex(selected - 1);
                    }
                }

                if (key == KeyEvent.VK_DOWN) {
                    int selected = suggestionList.getSelectedIndex();
                    if (selected < suggestionList.getModel().getSize() - 1) {
                        suggestionList.setSelectedIndex(selected + 1);
                    }
                }

                if (key == KeyEvent.VK_ENTER) {
                    String selected = suggestionList.getSelectedValue();
                    if (selected != null) {
                        searchField.setText(selected);
                        suggestionPopup.setVisible(false);
                        performSearch();
                    }
                }

                if (key == KeyEvent.VK_ESCAPE) {
                    suggestionPopup.setVisible(false);
                }
            }
        });
    }

    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        if (visible) {
            searchField.setText("");
            model.setRowCount(0);
            performSearch();
        }
    }
}
