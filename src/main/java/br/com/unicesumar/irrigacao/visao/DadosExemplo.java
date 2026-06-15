package br.com.unicesumar.irrigacao.visao;

import br.com.unicesumar.irrigacao.dao.CelulaDAO;
import br.com.unicesumar.irrigacao.modelo.AguaSubterranea;
import br.com.unicesumar.irrigacao.modelo.CamadaSolo;
import br.com.unicesumar.irrigacao.modelo.Celula;
import br.com.unicesumar.irrigacao.modelo.Clima;
import br.com.unicesumar.irrigacao.modelo.PerfilSolo;
import br.com.unicesumar.irrigacao.modelo.Planta;

/**
 * Carrega dados de exemplo no primeiro uso (banco vazio), para que a
 * interface ja abra com celulas cadastradas. Demonstra a persistencia:
 * ao reabrir o programa, os dados continuam la.
 */
public class DadosExemplo {

    private final CelulaDAO celulaDAO = new CelulaDAO();

    public void carregarSeVazio() {
        if (celulaDAO.contar() > 0) {
            return;
        }

        // Exemplo 1 - modelo de Ritchie (milho)
        Celula c1 = new Celula("Talhao A - Milho", 10.0, 75.0, 0.23);
        c1.setClima(new Clima("Estacao Maringa", 5.0, 22.0, 18.0, 30.0));
        c1.setPlanta(new Planta("Milho", 3.5, 1.10));
        PerfilSolo p1 = new PerfilSolo(0.55);
        p1.adicionarCamada(new CamadaSolo(0.45, 0.32, 0.12, 300.0, 0.25));
        p1.adicionarCamada(new CamadaSolo(0.43, 0.30, 0.11, 400.0, 0.22));
        p1.setAguaSubterranea(new AguaSubterranea(2.5));
        c1.setPerfilSolo(p1);
        celulaDAO.salvar(c1);

        // Exemplo 2 - ISM (soja)
        Celula c2 = new Celula("Talhao B - Soja", 0.0, 80.0, 0.20);
        c2.setClima(new Clima("Estacao Londrina", 0.5, 25.0, 19.0, 33.0));
        c2.setPlanta(new Planta("Soja", 4.0, 1.15));
        PerfilSolo p2 = new PerfilSolo(0.50);
        p2.adicionarCamada(new CamadaSolo(0.42, 0.31, 0.13, 600.0, 0.18));
        c2.setPerfilSolo(p2);
        celulaDAO.salvar(c2);
    }
}
