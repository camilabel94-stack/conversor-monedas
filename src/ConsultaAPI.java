import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

public class ConsultaAPI {

    public static void main(String[] args) throws IOException, InterruptedException {

        // 1️⃣ Conectar a la API
        String direccion = "https://v6.exchangerate-api.com/v6/6e6f12844b744894ede7187e/latest/USD";
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(direccion))
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        // 2️⃣ Leer JSON con Gson
        Gson gson = new Gson();
        JsonObject jsonObject = gson.fromJson(response.body(), JsonObject.class);
        JsonObject rates = jsonObject.getAsJsonObject("conversion_rates");

        // Guardar tasas de las monedas
        double ars = rates.get("ARS").getAsDouble();
        double brl = rates.get("BRL").getAsDouble();
        double cop = rates.get("COP").getAsDouble();

        // 3️⃣ Menú interactivo
        Scanner lectura = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 7) {
            System.out.println("\n*************************************************");
            System.out.println("Sea bienvenido/a al Conversor de Moneda =]");
            System.out.println("1) Dólar (USD) => Peso argentino (ARS)");
            System.out.println("2) Peso argentino (ARS) => Dólar (USD)");
            System.out.println("3) Dólar (USD) => Real brasileño (BRL)");
            System.out.println("4) Real brasileño (BRL) => Dólar (USD)");
            System.out.println("5) Dólar (USD) => Peso colombiano (COP)");
            System.out.println("6) Peso colombiano (COP) => Dólar (USD)");
            System.out.println("7) Salir");
            System.out.println("*************************************************");
            System.out.print("Elija una opción válida: ");

            opcion = lectura.nextInt();
            lectura.nextLine(); // limpia buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la cantidad en USD: ");
                    double usd = lectura.nextDouble();
                    lectura.nextLine();
                    System.out.println(usd + " USD = " + (usd * ars) + " ARS");
                    break;
                case 2:
                    System.out.print("Ingrese la cantidad en ARS: ");
                    double pesos = lectura.nextDouble();
                    lectura.nextLine();
                    System.out.println(pesos + " ARS = " + (pesos / ars) + " USD");
                    break;
                case 3:
                    System.out.print("Ingrese la cantidad en USD: ");
                    usd = lectura.nextDouble();
                    lectura.nextLine();
                    System.out.println(usd + " USD = " + (usd * brl) + " BRL");
                    break;
                case 4:
                    System.out.print("Ingrese la cantidad en BRL: ");
                    double real = lectura.nextDouble();
                    lectura.nextLine();
                    System.out.println(real + " BRL = " + (real / brl) + " USD");
                    break;
                case 5:
                    System.out.print("Ingrese la cantidad en USD: ");
                    usd = lectura.nextDouble();
                    lectura.nextLine();
                    System.out.println(usd + " USD = " + (usd * cop) + " COP");
                    break;
                case 6:
                    System.out.print("Ingrese la cantidad en COP: ");
                    double pesosCo = lectura.nextDouble();
                    lectura.nextLine();
                    System.out.println(pesosCo + " COP = " + (pesosCo / cop) + " USD");
                    break;
                case 7:
                    System.out.println("¡Gracias por usar el conversor!");
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }
        }

        lectura.close();
    }
}
