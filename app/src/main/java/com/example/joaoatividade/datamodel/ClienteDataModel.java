package com.example.joaoatividade.datamodel;

public class ClienteDataModel {
    public static final String TABELA = "cliente";

    public static final String ID = "id";

    public static final String NOME = "nome";

    public static final String EMAIL = "email";

    public static final String ENDERECO = "endereço";

    public static final String CIDADE = "cidade";

    public static final String ESTADO = "estado";

    public static final String TELEFONE = "telefone";

    public static final String CEP = "cep";

    public static String queryCriarTabela = "";

    public static String criarTabela() {
        queryCriarTabela += "CREATE TABLE IF NOT EXISTS " + TABELA + "(";
        queryCriarTabela += ID + " INTEGER PRIMARY KEY AUTOINCREMENT, ";
        queryCriarTabela += NOME + " Text, ";
        queryCriarTabela += EMAIL + " Text, ";
        queryCriarTabela += ENDERECO + " Text, ";
        queryCriarTabela += CIDADE + " Text, ";
        queryCriarTabela += ESTADO + " Text, ";
        queryCriarTabela += TELEFONE + " Text,   ";
        queryCriarTabela += CEP + " Text";
        queryCriarTabela += ");";

        return queryCriarTabela;
    }
}
