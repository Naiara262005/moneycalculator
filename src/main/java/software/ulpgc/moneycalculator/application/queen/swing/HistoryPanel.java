package software.ulpgc.moneycalculator.application.queen.swing;

import software.ulpgc.moneycalculator.architecture.model.Conversion;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class HistoryPanel extends JScrollPane {
    private final JTextArea area;

    public HistoryPanel() {
        setViewportView(area = createArea());
    }

    private JTextArea createArea() {
        JTextArea t = new JTextArea();
        t.setEditable(false);
        t.setFont(new Font("Monospaced", Font.PLAIN, 12));
        return t;
    }

    public void refresh(List<Conversion> list) {
        area.setText(buildText(list));
    }

    private String buildText(List<Conversion> list) {
        StringBuilder sb = new StringBuilder();
        list.forEach(c -> sb.append(format(c)));
        return sb.toString();
    }

    private String format(Conversion c) {
        return String.format("%s %.2f -> %s %.2f\n",
                c.from().currency().code(), c.from().amount(),
                c.to().currency().code(), c.to().amount());
    }
}