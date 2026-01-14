package software.ulpgc.moneycalculator.application.queen;

import software.ulpgc.moneycalculator.application.queen.io.WebService;
import software.ulpgc.moneycalculator.application.queen.swing.Desktop;
import software.ulpgc.moneycalculator.architecture.control.ExchangeMoneyCommand;
import software.ulpgc.moneycalculator.architecture.io.ExchangeRateLoader;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Desktop desktop = Desktop.create(loadCurrencies());
        configureCommands(desktop);
        desktop.setVisible(true);
    }

    private static List<software.ulpgc.moneycalculator.architecture.model.Currency> loadCurrencies() {
        return new WebService.CurrencyLoader().loadAll();
    }

    private static void configureCommands(Desktop desktop) {
        desktop.addCommand("exchange", createExchangeCommand(desktop));
    }

    private static ExchangeMoneyCommand createExchangeCommand(Desktop desktop) {
        return new ExchangeMoneyCommand(
                desktop.moneyDialog(),
                desktop.currencyDialog(),
                createExchangeLoader(),
                desktop.moneyDisplay()
        );
    }

    private static ExchangeRateLoader createExchangeLoader() {
        return new WebService.ExchangeRateLoader();
    }
}