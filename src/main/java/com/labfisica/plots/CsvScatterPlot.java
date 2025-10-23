package com.labfisica.plots;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import java.io.*;
import java.nio.file.*;

public class CsvScatterPlot {

    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Uso: java CsvScatterPlot <archivo.csv> <titulo>");
            return;
        }

        String csvFile = args[0];
        String title = args[1];
        String outputFile = "output/" + title.replace(" ", "_") + ".png";

        XYSeries series = new XYSeries(title);

        try (BufferedReader br = Files.newBufferedReader(Paths.get(csvFile))) {
            String line;
            br.readLine(); // omitir encabezado
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                double x = Double.parseDouble(parts[0]);
                double y = Double.parseDouble(parts[1]);
                series.add(x, y);
            }
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        XYSeriesCollection dataset = new XYSeriesCollection(series);
        JFreeChart chart = ChartFactory.createScatterPlot(
                title, "x", "y", dataset
        );

        try (OutputStream out = new FileOutputStream(outputFile)) {
            ChartUtils.writeChartAsPNG(out, chart, 600, 400);
            System.out.println("Gráfico guardado en: " + outputFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
