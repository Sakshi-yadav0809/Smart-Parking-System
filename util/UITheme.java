package util;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import java.awt.*;

/**
 * UITheme – Centralized color/font/style constants.
 * All GUI classes use this so the app looks consistent.
 */
public class UITheme {

    // ── Colours ──────────────────────────────────────────────────────────────
    public static final Color BG           = new Color(245, 247, 250);
    public static final Color PRIMARY      = new Color(37,  99,  235);  // blue
    public static final Color PRIMARY_DARK = new Color(29,  78,  216);
    public static final Color SUCCESS      = new Color(22,  163,  74);  // green
    public static final Color DANGER       = new Color(220,  38,  38);  // red
    public static final Color WARNING      = new Color(234, 179,   8);  // amber
    public static final Color EV_BLUE      = new Color(99,  102, 241);  // indigo
    public static final Color TEXT_DARK    = new Color(17,   24,  39);
    public static final Color TEXT_MID     = new Color(75,   85,  99);
    public static final Color TEXT_LIGHT   = new Color(156, 163, 175);
    public static final Color CARD_BG      = Color.WHITE;
    public static final Color BORDER_COLOR = new Color(229, 231, 235);
    public static final Color SLOT_FREE    = new Color(187, 247, 208);  // light green
    public static final Color SLOT_OCC     = new Color(254, 202, 202);  // light red
    public static final Color SLOT_EV      = new Color(199, 210, 254);  // light indigo

    // ── Fonts ─────────────────────────────────────────────────────────────────
    public static final Font FONT_TITLE   = new Font("Segoe UI", Font.BOLD,  20);
    public static final Font FONT_HEADING = new Font("Segoe UI", Font.BOLD,  15);
    public static final Font FONT_LABEL   = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_INPUT   = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_BTN     = new Font("Segoe UI", Font.BOLD,  13);
    public static final Font FONT_SMALL   = new Font("Segoe UI", Font.PLAIN, 11);

    // ── Borders ───────────────────────────────────────────────────────────────
    public static Border cardBorder() {
        return BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(16, 20, 16, 20)
        );
    }
    public static Border paddedBorder(int v, int h) {
        return new EmptyBorder(v, h, v, h);
    }

    // ── Factory Methods ───────────────────────────────────────────────────────

    /** Standard text field */
    public static JTextField makeTextField(int cols) {
        JTextField tf = new JTextField(cols);
        tf.setFont(FONT_INPUT);
        tf.setForeground(TEXT_DARK);
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(6, 10, 6, 10)
        ));
        tf.setBackground(Color.WHITE);
        return tf;
    }

    /** Standard combo box */
    public static <T> JComboBox<T> makeCombo(T[] items) {
        JComboBox<T> cb = new JComboBox<>(items);
        cb.setFont(FONT_INPUT);
        cb.setBackground(Color.WHITE);
        cb.setForeground(TEXT_DARK);
        return cb;
    }

    /** Filled primary button */
    public static JButton makePrimaryBtn(String text) {
        JButton btn = new JButton(text);
        styleBtn(btn, PRIMARY, Color.WHITE);
        return btn;
    }

    /** Filled success button */
    public static JButton makeSuccessBtn(String text) {
        JButton btn = new JButton(text);
        styleBtn(btn, SUCCESS, Color.WHITE);
        return btn;
    }

    /** Filled danger button */
    public static JButton makeDangerBtn(String text) {
        JButton btn = new JButton(text);
        styleBtn(btn, DANGER, Color.WHITE);
        return btn;
    }

    /** Logout button – white text with white border, placed in the blue header */
    public static JButton makeLogoutBtn(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BTN);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(true);
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.WHITE, 1, true),
            new EmptyBorder(6, 16, 6, 16)
        ));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    /** Outlined (ghost) button */
    public static JButton makeOutlineBtn(String text) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BTN);
        btn.setForeground(PRIMARY);
        btn.setBackground(Color.WHITE);
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(PRIMARY, 1, true),
            new EmptyBorder(7, 18, 7, 18)
        ));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        return btn;
    }

    private static void styleBtn(JButton btn, Color bg, Color fg) {
        btn.setFont(FONT_BTN);
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(9, 20, 9, 20));
    }

    /** Heading label */
    public static JLabel makeHeading(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_HEADING);
        lbl.setForeground(TEXT_DARK);
        return lbl;
    }

    /** Small muted label */
    public static JLabel makeSubLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_SMALL);
        lbl.setForeground(TEXT_MID);
        return lbl;
    }

    /** Apply global LAF tweaks once at startup */
    public static void applyGlobalDefaults() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        UIManager.put("OptionPane.messageFont", FONT_LABEL);
        UIManager.put("OptionPane.buttonFont",  FONT_BTN);
    }
}
