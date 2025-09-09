public class TemperaturaPromedio {

    /**
     * Función para calcular el promedio de temperaturas por ciudad.
     * @param temperaturas Matriz de temperaturas donde cada fila representa una ciudad
     *                     y cada columna una semana.
     * @return Vector con el promedio de temperaturas de cada ciudad.
     */
    public static double[] calcularPromedio(double[][] temperaturas) {
        int numCiudades = temperaturas.length;
        int numSemanas = temperaturas[0].length;
        double[] promedios = new double[numCiudades];

        // Recorrer cada ciudad
        for (int i = 0; i < numCiudades; i++) {
            double suma = 0;
            // Sumar todas las temperaturas de la ciudad
            for (int j = 0; j < numSemanas; j++) {
                suma += temperaturas[i][j];
            }
            // Calcular promedio
            promedios[i] = suma / numSemanas;
        }

        return promedios;
    }

    public static void main(String[] args) {
        // Ejemplo de temperaturas: 3 ciudades durante 4 semanas
        double[][] temperaturas = {
            {25.5, 26.0, 24.8, 25.2},  // Ciudad 1
            {30.0, 29.5, 30.2, 29.8},  // Ciudad 2
            {15.0, 14.5, 15.2, 15.8}   // Ciudad 3
        };

        // Llamar a la función para calcular promedios
        double[] promedios = calcularPromedio(temperaturas);

        // Mostrar resultados
        for (int i = 0; i < promedios.length; i++) {
            System.out.println("Promedio de la Ciudad " + (i+1) + ": " + promedios[i] + " °C");
        }
    }
}
