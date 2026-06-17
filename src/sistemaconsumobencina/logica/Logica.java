/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemaconsumobencina.logica;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Logica {

    // Inicio Array | Variables
    ArrayList<String> listaVehiculos = new ArrayList<>();
    private static final String ARCHIVOTXT = "vehiculos.txt";

    // Registrar Datos
    public boolean registroDatos(String patente, String km, String litrosCargados) {

        try {
            double kmInt = Double.parseDouble(km);
            double litrosInt = Double.parseDouble(litrosCargados);
            double rendimiento = kmInt / litrosInt;

            if (kmInt <= 0 || litrosInt <= 0) {
                return false;
            }

            String lineaDatos = patente + ";" + km + ";" + litrosCargados + ";" + String.format(java.util.Locale.US, "%.2f", rendimiento);

            listaVehiculos.add(lineaDatos);
            return guardarRegistroTxt(lineaDatos);
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Leer Registros Iniciales en TXT
    public boolean leerRegistrosTxt() {
        File validarArchivo = new File(ARCHIVOTXT);

        if (!validarArchivo.exists()) {
            return false;
        }

        try (FileReader fr = new FileReader(ARCHIVOTXT);
             BufferedReader br = new BufferedReader(fr)) {

            listaVehiculos.clear();
            String lineaRegistroTxt;

            while ((lineaRegistroTxt = br.readLine()) != null) {
                if (!lineaRegistroTxt.trim().isEmpty()) {
                    listaVehiculos.add(lineaRegistroTxt);
                }
            }
            return true;
        } catch (IOException e) {
            return false;
        }

    }

    // Guardar Registro en TXT
    public boolean guardarRegistroTxt(String lineaAppend) {

        try (FileWriter fw = new FileWriter(ARCHIVOTXT, true);
             BufferedWriter bw = new BufferedWriter(fw)) {

            bw.write(lineaAppend);
            bw.newLine();

            return true;
        } catch (IOException e) {
            return false;
        }
    }

    // Mostrar Registro de Datos
    public boolean mostrarRegistros(javax.swing.JTextArea areaDatos) {
        areaDatos.setText("");
        areaDatos.append("--- Datos Registrados ---\n");

        if (listaVacia()) {
            areaDatos.append("No existen datos registrados.");
        } else {
            for (String linea : listaVehiculos) {
                String[] datos = separarLinea(linea);
                String patente = datos[0];
                String km = datos[1];
                String litros = datos[2];
                String rendimiento = datos[3];

                areaDatos.append("\nPatente: " + patente + " | km: " + km + " | Litros: " + litros + " | Rendimiento: " + rendimiento.replace(",", ".") + " km/L");

            }
            areaDatos.append("\n");
        }
        return true;
    }

    // Mosta Estadísticas (Promedio, Mínimo, Máximo).
    public boolean mostrarEstadisticas(javax.swing.JTextArea areaDatos) {
        areaDatos.setText("");
        areaDatos.append("--- Estadísticas (promedio, mínimo, máximo) ---\n");

        if (listaVacia()) {
            areaDatos.append("No existen datos registrados.");
            return false;
        }

        String[] primeraLinea = separarLinea(listaVehiculos.get(0));
        double maxRendimiento = Double.parseDouble(primeraLinea[3].replace(",", "."));
        double minRendimiento = Double.parseDouble(primeraLinea[3].replace(",", "."));
        String patenteMax = primeraLinea[0];
        String patenteMin = primeraLinea[0];
        double sumaTotal = 0;

        for (String linea : listaVehiculos) {
            String[] datos = separarLinea(linea);
            double rendimiento = Double.parseDouble(datos[3].replace(",", "."));
            String patente = datos[0];

            sumaTotal += rendimiento;

            // Condicional de maxRendimiento
            if (rendimiento > maxRendimiento) {
                maxRendimiento = rendimiento;
                patenteMax = patente;
            }

            // Condicional de minRendimiento
            if (rendimiento < minRendimiento) {
                minRendimiento = rendimiento;
                patenteMin = patente;
            }
        }

        double promedio = sumaTotal / listaVehiculos.size();
        areaDatos.append("\nPromedio General: " + String.format(java.util.Locale.US, "%.2f", promedio) + " km/L\n");
        areaDatos.append("\nPeor Rendimiento: " + minRendimiento + " km/L (Patente: " + patenteMin + ")\n");
        areaDatos.append("\nMejor Rendimiento: " + maxRendimiento + " km/L (Patente: " + patenteMax + ")");

        return true;
    }

    // Filtrar Bajo Rendimiento
    public void filtrarBajoRendimiento(javax.swing.JTextArea areaDatos) {
        areaDatos.setText("");
        areaDatos.append("--- VEHÍCULOS BAJO RENDIMIENTO (menor a 10 km/L) ---\n");

        if (listaVacia()) {
            areaDatos.append("No existen datos registrados.");
        }

        boolean encontrado = false;
        for (String linea : listaVehiculos) {
            String[] datos = separarLinea(linea);
            double rendimiento = Double.parseDouble(datos[3].replace(",", "."));
            if (rendimiento < 10) {
                areaDatos.append("\nPatente: " + datos[0] + " | Rendimiento: " + rendimiento + " km/L");
                encontrado = true;
            }
        }

        if (!encontrado) {
            areaDatos.append("No se encontraron vehículos rendimiento menor a 10km/L.");
        }

    }

    // Mostrar Último Registro
    public void mostrarUltimoRegistro(javax.swing.JTextArea areaUltimoRegistro) {
        if (listaVacia()) {
            areaUltimoRegistro.setText("--- ÚLTIMO REGISTRO ---\n");
            areaUltimoRegistro.append("No existen datos registrados.");
            return;
        }

        String ultimaLinea = listaVehiculos.get(listaVehiculos.size() - 1);

        if (ultimaLinea.trim().isEmpty()) {
            areaUltimoRegistro.setText("No hay registros previos.");
            return;
        }

        String[] datos = separarLinea(ultimaLinea);

        areaUltimoRegistro.setText("--- ÚLTIMO REGISTRO ---");
        areaUltimoRegistro.append("\nPatente: " + datos[0]);
        areaUltimoRegistro.append("\nKilómetros: " + datos[1]);
        areaUltimoRegistro.append("\nLitros: " + datos[2]);
        areaUltimoRegistro.append("\nRendimiento: " + datos[3].replace(",", ".") + " km/L");


    }

    // Leer la Lista para Separar Datos
    public String[] separarLinea(String linea) {
        String[] separado = linea.split(";");

        for (int i = 0; i < separado.length; i++) {
            separado[i] = separado[i].trim();
        }
        return separado;
    }

    // Validar lista vacia
    public boolean listaVacia() {
        return listaVehiculos.isEmpty();
    }


}
