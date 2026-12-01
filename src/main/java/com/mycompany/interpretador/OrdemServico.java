/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.interpretador;

/**
 *
 * @author PICHAU
 */
public class OrdemServico {

    private double custoPecas;
    private double custoMaoDeObra;
    private double desconto;

    public OrdemServico(double custoPecas, double custoMaoDeObra, double desconto) {
        this.custoPecas = custoPecas;
        this.custoMaoDeObra = custoMaoDeObra;
        this.desconto = desconto;
    }

    public double calcularCustoTotal() {

        String expressao = custoPecas + " + "
                + custoMaoDeObra + " - " + desconto;

        InterpretadorExpressoesAritmeticas interpretador =
                new InterpretadorExpressoesAritmeticas(expressao);

        return interpretador.interpretar();
    }
}
