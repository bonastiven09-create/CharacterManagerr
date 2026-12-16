package com.unpri.charactermanager.view;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.text.ParseException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.Border;
import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

/** Form input karakter baru. Pesan error tampil di bawah field. */
public class CharacterFormPanel extends JPanel {

    private static final int MIN_NAME = 3;
    private static final int MAX_NAME = 20;

    private final CharacterManager manager;
    private final Runnable onAdded;

    private final JTextField nameField = new JTextField(14);
    private final JComboBox<CharacterType> roleBox = new JComboBox<>(CharacterType.values());
    private final JSpinner levelSpinner = new JSpinner(
            new SpinnerNumberModel(1, Character.MIN_LEVEL, Character.MAX_LEVEL, 1));
    private final JLabel errorLabel = new JLabel(" ");

    private final Border nameBorder = nameField.getBorder();     // border asli
    private final Border spinnerBorder = levelSpinner.getBorder();

    public CharacterFormPanel(CharacterManager manager, Runnable onAdded) {
        super(new GridBagLayout());
        this.manager = manager;
        this.onAdded = onAdded;
        setBackground(AppTheme.BG_MAIN);
        setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));

        // Teks yang salah jangan diam-diam dikembalikan saat fokus pindah ke tombol
        levelText().setFocusLostBehavior(JFormattedTextField.PERSIST);

        JButton addButton = new JButton("Tambah");
        addButton.addActionListener(e -> submit());   // ActionListener minimal
        nameField.addActionListener(e -> submit());   // tombol Enter

        addCell(createLabel("Nama"), 0, 0, 1);
        addCell(createLabel("Role"), 1, 0, 1);
        addCell(createLabel("Level (1-99)"), 2, 0, 1);
        addCell(nameField, 0, 1, 1);
        addCell(roleBox, 1, 1, 1);
        addCell(levelSpinner, 2, 1, 1);
        addCell(addButton, 3, 1, 1);

        errorLabel.setFont(AppTheme.FONT_BODY);
        errorLabel.setForeground(AppTheme.ERROR);
        addCell(errorLabel, 0, 2, 4);
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(AppTheme.FONT_BODY);
        label.setForeground(AppTheme.TEXT_MAIN);
        return label;
    }

    private void addCell(JComponent component, int x, int y, int width) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = x;
        c.gridy = y;
        c.gridwidth = width;
        c.weightx = (x == 0) ? 1.0 : 0.0;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(2, 0, 2, 8);
        add(component, c);
    }

    private JFormattedTextField levelText() {
        return ((JSpinner.DefaultEditor) levelSpinner.getEditor()).getTextField();
    }

    private void submit() {
        resetError();

        String name = nameField.getText().trim();
        String error = validateName(name);
        if (error != null) {
            showError(error, nameField);
            return;
        }

        try {
            commitLevel();
        } catch (ParseException ex) {
            showError("Level harus angka bulat 1 sampai 99", levelSpinner);
            return;
        }
        CharacterType type = (CharacterType) roleBox.getSelectedItem();
        int level = (Integer) levelSpinner.getValue();

        try {
            if (!manager.addCharacter(new Character(name, type, level))) {
                showError("Nama sudah dipakai, pilih nama lain", nameField);
                return;
            }
        } catch (IllegalArgumentException ex) {       // aturan karakter (Model)
            showError(ex.getMessage(), levelSpinner);
            return;
        } catch (IllegalStateException ex) {          // aturan daftar (Model)
            showError(ex.getMessage(), nameField);
            return;
        }

        onAdded.run();
        nameField.setText("");
        roleBox.setSelectedIndex(0);
        levelSpinner.setValue(Character.MIN_LEVEL);
        nameField.requestFocusInWindow();
    }

    private void commitLevel() throws ParseException {
        String text = levelText().getText().trim();
        if (!text.matches("\\d+")) {                  // commitEdit saja menerima "12abc"
            throw new ParseException(text, 0);
        }
        levelText().setText(text);
        levelSpinner.commitEdit();
    }

    /** Urutan: kelengkapan, panjang, format, keunikan. Hanya mengembalikan pesan. */
    private String validateName(String name) {
        if (name.isEmpty()) {
            return "Nama wajib diisi, contoh: Srikandi";
        }
        if (name.length() < MIN_NAME || name.length() > MAX_NAME) {
            return "Nama harus " + MIN_NAME + " sampai " + MAX_NAME + " karakter";
        }
        if (name.contains("  ")) {
            return "Gunakan satu spasi saja di antara kata";
        }
        if (!name.matches("\\p{L}[\\p{L}\\p{N} '-]*")) {
            return "Awali dengan huruf; hanya huruf, angka, spasi, ' atau -";
        }
        if (manager.isNameTaken(name)) {
            return "Nama '" + name + "' sudah dipakai, pilih nama lain";
        }
        return null;
    }

    private void showError(String message, JComponent field) {
        errorLabel.setText("Periksa: " + message);    // teks, bukan warna saja
        field.setBorder(AppTheme.ERROR_BORDER);
        if (field == levelSpinner) {
            levelText().requestFocusInWindow();
        } else {
            field.requestFocusInWindow();
        }
    }

    private void resetError() {
        errorLabel.setText(" ");
        nameField.setBorder(nameBorder);
        levelSpinner.setBorder(spinnerBorder);
    }
}
