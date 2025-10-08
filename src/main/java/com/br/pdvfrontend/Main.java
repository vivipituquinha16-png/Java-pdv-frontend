package com.br.pdvfrontend;

import javax.swing.*;
import com.formdev.flatlaf.FlatLightLaf;
import com.br.pdvfrontend.view.PessoaList;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(PessoaList::new);
    }
}
