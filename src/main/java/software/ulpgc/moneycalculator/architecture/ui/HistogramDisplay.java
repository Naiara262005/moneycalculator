package software.ulpgc.moneycalculator.architecture.ui;

import software.ulpgc.moneycalculator.architecture.model.Conversion;
import java.util.List;

public interface HistogramDisplay {
    void show(List<Conversion> history);
}