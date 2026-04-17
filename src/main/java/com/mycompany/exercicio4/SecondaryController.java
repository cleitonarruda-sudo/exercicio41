package com.mycompany.exercicio4;

import java.io.IOException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class SecondaryController {
    @FXML
    private TextField nome;
    @FXML
    private TextField preco;
    @FXML
    private TextField quantidade;
    
    @FXML
    private TableView<Produto> tabelaProdutos;
    @FXML
    private TableColumn<Produto, String> produtosNome;
    @FXML
    private TableColumn<Produto, Double> produtosPreco;
    @FXML
    private TableColumn<Produto, Integer> produtosQuantidade;
    
    private final ObservableList<Produto> listaProdutos =
            FXCollections.observableArrayList();
    
    
    @FXML
    public void initialize(){
        produtosNome.setCellValueFactory
        (new PropertyValueFactory<>("nome"));
        
        produtosQuantidade.setCellValueFactory
        (new PropertyValueFactory<>("quantidade"));
        
        produtosPreco.setCellValueFactory
        (new PropertyValueFactory<>("preco"));
        
        
        tabelaProdutos.setItems(listaProdutos);
    }
    
    
    @FXML
    private void adicionar(){
        String nomeAdicionado = nome.getText();
        double precoAdicionado = 
                Double.parseDouble(preco.getText());
        int quantidadeAdicionado = 
                Integer.parseInt(quantidade.getText());       
        
        
        Produto produto = new Produto(nomeAdicionado, 
                precoAdicionado, quantidadeAdicionado);
        
        listaProdutos.add(produto);
        
        
    }
    
    @FXML
    private void limpar(){
    }
    
    
}