package br.com.unicesumar.irrigacao.servico;

import br.com.unicesumar.irrigacao.modelo.Celula;
import br.com.unicesumar.irrigacao.modelo.Clima;
import br.com.unicesumar.irrigacao.modelo.PerfilSolo;
import br.com.unicesumar.irrigacao.modelo.Planta;

/**
 * Servico que implementa o calculo de balanco hidrico de uma celula.
 *
 * Representa o papel da classe SoilPlantAtmosphere do artigo: combina dados de
 * clima (Clima), planta (Planta) e solo (PerfilSolo) para estimar a
 * evapotranspiracao real e o saldo de agua no sistema.
 */
public class BalancoHidricoServico {

    /**
     * Calcula o balanco hidrico e devolve um relatorio em texto.
     *
     * Saldo = chuva + irrigacao - evapotranspiracao real (ETc)
     * ETc   = ET0 (do clima) x Kc (coeficiente da cultura)
     */
    public String calcular(Celula celula) {
        Clima clima = celula.getClima();
        Planta planta = celula.getPlanta();
        PerfilSolo perfil = celula.getPerfilSolo();

        double et0 = clima != null ? clima.calcularEtReferencia() : 0.0;
        double kc = (planta != null && planta.getCoeficienteCultura() != null)
                ? planta.getCoeficienteCultura() : 1.0;
        double etc = et0 * kc;

        double chuva = (clima != null && clima.getChuva() != null)
                ? clima.getChuva() : 0.0;
        double irrigacao = celula.getIrrigacao() != null ? celula.getIrrigacao() : 0.0;
        double aguaDisponivel = perfil != null ? perfil.calcularAguaDisponivelTotal() : 0.0;

        double saldo = chuva + irrigacao - etc;

        StringBuilder sb = new StringBuilder();
        sb.append("\n===== BALANCO HIDRICO (celula '").append(celula.getNome()).append("') =====\n");
        sb.append(String.format("ET de referencia (ET0).......: %.2f mm/dia%n", et0));
        sb.append(String.format("Coeficiente da cultura (Kc)..: %.2f%n", kc));
        sb.append(String.format("ET real (ETc = ET0 x Kc).....: %.2f mm/dia%n", etc));
        sb.append(String.format("Chuva........................: %.2f mm%n", chuva));
        sb.append(String.format("Irrigacao....................: %.2f mm%n", irrigacao));
        sb.append(String.format("Agua disponivel no solo......: %.2f mm%n", aguaDisponivel));
        sb.append(String.format("SALDO (entradas - ETc).......: %.2f mm%n", saldo));
        if (saldo < 0) {
            sb.append(">> Deficit hidrico: recomenda-se irrigacao adicional.\n");
        } else {
            sb.append(">> Sem deficit hidrico no periodo.\n");
        }
        sb.append("==================================================");
        return sb.toString();
    }
}
