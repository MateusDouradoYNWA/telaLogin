package com.example.demo;
import javafx.fxml.FXML;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import java.awt.image.ImagingOpException;
import java.io.IOException;
import java.util.List;

public class HelloController {
    @FXML
    private TextField usuario;
    @FXML
    private PasswordField senha;
    @FXML
    private Hyperlink linkCadastro;

    @FXML
    protected void onIrParaCadastroClick() throws IOException {
        // Chama o metodo da Application para trocar a cena
        HelloApplication.switchScene("cadastro.fxml");
    }

    @FXML
    protected void onLoginButtonClick() throws IOException {
        String nomeDigitado = usuario.getText();
        String senhaDigitada = senha.getText();

        LoginDAO usuarioDao = new LoginDAO();
        boolean logado = usuarioDao.autenticarUsuario(nomeDigitado, senhaDigitada);
        if (logado == true) {
            IO.println("Login realizado com sucesso!");
        } else {
            IO.println("Usuário ou senha inválido");
        }
    }
}