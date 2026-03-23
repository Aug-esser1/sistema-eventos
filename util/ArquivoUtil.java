package util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArquivoUtil {

    private static final String ARQUIVO = "events.data";

    // SALVAR lista de eventos no arquivo
    public static void salvar(List<String> eventos) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO))) {

            for (String evento : eventos) {
                writer.write(evento);
                writer.newLine();
            }

            System.out.println("Dados salvos com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo!");
            e.printStackTrace();
        }
    }

    // LER eventos do arquivo
    public static List<String> ler() {
        List<String> eventos = new ArrayList<>();

        File file = new File(ARQUIVO);

        // Se não existir, retorna vazio
        if (!file.exists()) {
            return eventos;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(ARQUIVO))) {

            String linha;

            while ((linha = reader.readLine()) != null) {
                eventos.add(linha);
            }

        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo!");
            e.printStackTrace();
        }

        return eventos;
    }
}
