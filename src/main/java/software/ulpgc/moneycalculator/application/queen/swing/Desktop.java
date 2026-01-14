package software.ulpgc.moneycalculator.application.queen.swing;

import software.ulpgc.moneycalculator.architecture.control.Command;
import software.ulpgc.moneycalculator.architecture.model.Conversion;
import software.ulpgc.moneycalculator.architecture.model.Currency;
import software.ulpgc.moneycalculator.architecture.model.Money;
import software.ulpgc.moneycalculator.architecture.ui.CurrencyDialog;
import software.ulpgc.moneycalculator.architecture.ui.MoneyDialog;
import software.ulpgc.moneycalculator.architecture.ui.MoneyDisplay;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Desktop extends JFrame {
    private final Map<String, Command> commands = new HashMap<>();
    private final List<Conversion> history = new ArrayList<>();

    private final ExchangePanel exchangePanel;
    private final HistoryPanel historyPanel;
    private final CurrencyHistogram histogramPanel;

    public static Desktop create(List<Currency> currencies) {
        return new Desktop(currencies);
    }

    private Desktop(List<Currency> currencies) {
        this.exchangePanel = new ExchangePanel(currencies, this::execute);
        this.historyPanel = new HistoryPanel();
        this.histogramPanel = CurrencyHistogram.create();
        init();
    }

    private void init() {
        setTitle("Money Calculator");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        layoutComponents();
    }

    private void layoutComponents() {
        setLayout(new BorderLayout());
        add(exchangePanel, BorderLayout.NORTH);
        add(centerPanel(), BorderLayout.CENTER);
    }

    private JPanel centerPanel() {
        JPanel p = new JPanel(new GridLayout(1, 2));
        p.add(historyPanel);
        p.add(histogramPanel);
        return p;
    }

    public void addCommand(String name, Command command) {
        commands.put(name, command);
    }

    private void execute(String command) {
        commands.getOrDefault(command, () -> {}).execute();
    }

    public MoneyDialog moneyDialog() {
        return exchangePanel::getMoney;
    }

    public CurrencyDialog currencyDialog() {
        return exchangePanel::getCurrency;
    }

    public MoneyDisplay moneyDisplay() {
        return this::refresh;
    }

    private void refresh(Money result) {
        history.add(new Conversion(exchangePanel.getMoney(), result));

        exchangePanel.set(result);
        historyPanel.refresh(history);
        histogramPanel.show(history);
    }
}