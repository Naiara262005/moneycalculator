package software.ulpgc.moneycalculator.application.queen.swing;

import software.ulpgc.moneycalculator.architecture.model.Currency;
import software.ulpgc.moneycalculator.architecture.model.Money;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.function.Consumer;

public class ExchangePanel extends JPanel {
    private final JComboBox<Currency> inputCurrency;
    private final JComboBox<Currency> outputCurrency;
    private final JTextField amountField;
    private final JTextField resultField;
    private final Consumer<String> commandBus;

    public ExchangePanel(List<Currency> currencies, Consumer<String> commandBus) {
        this.commandBus = commandBus;
        this.inputCurrency = combo(currencies);
        this.outputCurrency = combo(currencies);
        this.amountField = field(true);
        this.resultField = field(false);
        build();
    }

    private void build() {
        setLayout(new FlowLayout());
        add(amountField);
        add(inputCurrency);
        add(resultField);
        add(outputCurrency);
        add(button("Exchange"));
    }

    private JComboBox<Currency> combo(List<Currency> list) {
        return new JComboBox<>(list.toArray(new Currency[0]));
    }

    private JTextField field(boolean editable) {
        JTextField f = new JTextField(10);
        f.setEditable(editable);
        return f;
    }

    private JButton button(String text) {
        JButton b = new JButton(text);
        b.addActionListener(e -> commandBus.accept("exchange"));
        return b;
    }

    public Money getMoney() {
        return new Money(toDouble(amountField.getText()), (Currency) inputCurrency.getSelectedItem());
    }

    public Currency getCurrency() {
        return (Currency) outputCurrency.getSelectedItem();
    }

    public void set(Money money) {
        resultField.setText(String.format("%.2f", money.amount()));
    }

    private double toDouble(String s) {
        try { return Double.parseDouble(s); } catch (Exception e) { return 0; }
    }
}