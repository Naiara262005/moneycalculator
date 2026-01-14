package software.ulpgc.moneycalculator.application.queen.io;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import software.ulpgc.moneycalculator.architecture.model.Currency;
import software.ulpgc.moneycalculator.architecture.model.ExchangeRate;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class WebService {
    private static final String ApiKey = "aeb1cd5ef6081142040d717f";
    private static final String BaseUrl = "https://v6.exchangerate-api.com/v6/" + ApiKey + "/";

    public static class CurrencyLoader implements software.ulpgc.moneycalculator.architecture.io.CurrencyLoader {
        @Override
        public List<Currency> loadAll() {
            try {
                return fetchCurrencies();
            } catch (IOException e) {
                return Collections.emptyList();
            }
        }

        private List<Currency> fetchCurrencies() throws IOException {
            String json = loadJson(BaseUrl + "codes");
            return parseCurrencies(json);
        }

        private List<Currency> parseCurrencies(String json) {
            JsonObject root = new Gson().fromJson(json, JsonObject.class);
            return parseArray(root.getAsJsonArray("supported_codes"));
        }

        private List<Currency> parseArray(JsonArray array) {
            List<Currency> list = new ArrayList<>();
            for (JsonElement element : array) list.add(parseCurrency(element.getAsJsonArray()));
            return list;
        }

        private Currency parseCurrency(JsonArray tuple) {
            return new Currency(tuple.get(0).getAsString(), tuple.get(1).getAsString());
        }
    }

    public static class ExchangeRateLoader implements software.ulpgc.moneycalculator.architecture.io.ExchangeRateLoader {
        @Override
        public ExchangeRate load(Currency from, Currency to) {
            try {
                return fetchRate(from, to);
            } catch (IOException e) {
                return null;
            }
        }

        private ExchangeRate fetchRate(Currency from, Currency to) throws IOException {
            String url = BaseUrl + "pair/" + from.code() + "/" + to.code();
            double rate = parseRate(loadJson(url));
            return new ExchangeRate(LocalDate.now(), from, to, rate);
        }

        private double parseRate(String json) {
            JsonObject root = new Gson().fromJson(json, JsonObject.class);
            return root.get("conversion_rate").getAsDouble();
        }
    }

    private static String loadJson(String url) throws IOException {
        try (InputStream is = new URL(url).openStream()) {
            return new String(is.readAllBytes());
        }
    }
}