package project;

import java.awt.*;
import javax.swing.JButton;

public class RoundedButton extends JButton {

    private static final long serialVersionUID = 1L;

    public RoundedButton(String text) {
        super(text);

        setOpaque(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setForeground(Color.WHITE);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);

        FontMetrics fm = g2.getFontMetrics();
        Rectangle r = new Rectangle(0, 0, getWidth(), getHeight());

        int x = r.x + (r.width - fm.stringWidth(getText())) / 2;
        int y = r.y + ((r.height - fm.getHeight()) / 2) + fm.getAscent();

        g2.setFont(getFont());
        g2.setColor(getForeground());
        g2.drawString(getText(), x, y);

        g2.dispose();
    }

    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(getBackground().darker());
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);

        g2.dispose();
    }
}