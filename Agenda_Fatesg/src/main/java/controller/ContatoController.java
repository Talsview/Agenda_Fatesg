package controller;

import java.io.File;
import java.io.FileWriter;
import java.nio.file.Files;
import java.util.List;
import javax.swing.JOptionPane;
import model.Contato;
import util.TipoTela;

public class ContatoController {

    public void salvar(Contato contato, TipoTela tipoTela) throws Exception {

        String nomeNovo = contato.getNome().trim();
        String email = contato.getEmail().trim();
        String telefone = contato.getTelefone().trim();
        String status = "ativo";

        boolean isEdit = tipoTela == TipoTela.EDIT;
        File arquivo = new File("agenda.txt");

        // --- INÍCIO DA VALIDAÇÃO DE DUPLICIDADE ---
        if (tipoTela == TipoTela.INSERT || !nomeNovo.equalsIgnoreCase(contato.getNome())) {

            if (arquivo.exists()) {
                List<String> todasLinhas = Files.readAllLines(arquivo.toPath());

                for (String linha : todasLinhas) {
                    String[] registro = linha.split(";");
                    String nomeSalvo = registro[0];

                    if (nomeSalvo.equalsIgnoreCase(nomeNovo)) {

                        if (registro[3].equalsIgnoreCase("ativo")) {
                            throw new Exception("Erro: O nome '" + nomeNovo + "' já está cadastrado!");
                        } else {
                            isEdit = true;
                        }
                    }
                }
            }
        }

        // --- FIM DA VALIDAÇÃO ---
        if (!isEdit) {
            FileWriter fw = new FileWriter(arquivo, true);
            fw.write(nomeNovo + ";" + email + ";" + telefone + ";" + status + System.lineSeparator());
            fw.close();
        } else {

            List<String> linhas = Files.readAllLines(arquivo.toPath());

            for (int i = 0; i < linhas.size(); i++) {
                if (linhas.get(i).startsWith(contato.getNome() + ";")) {
                    linhas.set(i, nomeNovo + ";" + email + ";" + telefone + ";" + status);
                    break;
                }
            }

            Files.write(arquivo.toPath(), linhas);
        }
    }
}