/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package test;

import com.mycompany.interpretador.OrdemServico;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrdemServicoTest {

    @Test
    void deveCalcularCustoTotalDaOrdemServico() {
        OrdemServico ordem = new OrdemServico(250.0, 80.0, 30.0);

        assertEquals(300.0, ordem.calcularCustoTotal());
    }

    @Test
    void deveCalcularCustoTotalSemDesconto() {
        OrdemServico ordem = new OrdemServico(400.0, 150.0, 0.0);

        assertEquals(550.0, ordem.calcularCustoTotal());
    }

    @Test
    void deveCalcularCustoTotalComValoresDecimais() {
        OrdemServico ordem = new OrdemServico(125.50, 74.50, 20.0);

        assertEquals(180.0, ordem.calcularCustoTotal());
    }

}
