package software.ulpgc.moneycalculator.application.queen.swing;

import software.ulpgc.moneycalculator.architecture.model.Conversion;
import software.ulpgc.moneycalculator.architecture.ui.HistogramDisplay;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CurrencyHistogram extends JPanel implements HistogramDisplay {
    private final Map<String, Double> totals = new HashMap<>();

    public static CurrencyHistogram create() {
        return new CurrencyHistogram();
    }

    private CurrencyHistogram() {
    }

    @Override
    public void show(List<Conversion> history) {
        calculate(history);
        repaint();
    }

    private void calculate(List<Conversion> history) {
        totals.clear();
        history.forEach(this::accumulate);
    }

    private void accumulate(Conversion c) {
        totals.merge(c.to().currency().code(), c.to().amount(), Double::sum);
    }


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawGraph((Graphics2D) g);
    }

    private void drawGraph(Graphics2D g) {
        if (totals.isEmpty()) return;
        int barWidth = width() / totals.size();
        drawBars(g, barWidth, maxVal());
    }

    private void drawBars(Graphics2D g, int width, double max) {
        int index = 0;
        for (String key : totals.keySet()) drawBar(g, index++, key, width, max);
    }

    private void drawBar(Graphics2D g, int idx, String key, int width, double max) {
        int height = calculateHeight(totals.get(key), max);
        int x = idx * width;
        int y = height() - height;

        paintRect(g, x, y, width, height);
        paintLabel(g, key, x, height());
    }

    private void paintRect(Graphics2D g, int x, int y, int w, int h) {
        g.setColor(Color.BLUE);
        g.fillRect(x + 2, y, w - 4, h);
    }

    private void paintLabel(Graphics2D g, String text, int x, int y) {
        g.setColor(Color.BLACK);
        g.drawString(text, x + 10, y - 5);
    }

    private int calculateHeight(double value, double max) {
        return (int) ((value / max) * height());
    }

    private double maxVal() {
        return totals.values().stream().max(Double::compare).orElse(1.0);
    }

    private int width() { return getWidth(); }
    private int height() { return getHeight(); }
}