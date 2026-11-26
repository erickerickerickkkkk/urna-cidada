package br.unijorge.urna.view;

 import br.unijorge.urna.model.*;


import br.unijorge.urna.service.BancoCandidatos;
import br.unijorge.urna.service.RepositorioVotos;
import br.unijorge.urna.util.SomUrna;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class TelaUrnaFrame extends JFrame {
    private final RepositorioVotos repositorio;

   private int etapaAtual = 0;
    private boolean ocupado = false;
   private StringBuilder numeroDigitado = new StringBuilder();
   private boolean votoBranco = false;

   private JLabel lblSeuVotoPara;
   private JLabel lblCargo;
   private JPanel painelDigitos;
   private JLabel lblNomeCandidato;
   private JLabel lblPartido;
   private JLabel lblVice;
   private JLabel lblAvisoGrande;
   private JTextArea txtInstrucoes;
   private JLabel lblStatusNuvem;

   public TelaUrnaFrame(RepositorioVotos repositorio) {
       this.repositorio = repositorio;
       configurarJanela();
       montarInterface();
       atualizarTela();
   }

   private void configurarJanela() {
       setTitle("Urna Cidadã - Simulador Eletrônico Educativo (UNIJORGE)");
       setSize(960, 560);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       setLocationRelativeTo(null);
       setResizable(false);
   }

   private void montarInterface() {
       JPanel containerPrincipal = new JPanel(new BorderLayout(15, 10));
       containerPrincipal.setBackground(new Color(224, 222, 214));
       containerPrincipal.setBorder(new EmptyBorder(15, 15, 15, 15));

       JPanel barraTopo = new JPanel(new BorderLayout());
       barraTopo.setOpaque(false);
       lblStatusNuvem = new JLabel("Status: " + repositorio.getModoOperacao());
       lblStatusNuvem.setFont(new Font("SansSerif", Font.BOLD, 12));
       lblStatusNuvem.setForeground(new Color(25, 95, 55));

       JPanel botoesApoio = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
       botoesApoio.setOpaque(false);

        JButton btnCola = new JButton("Cola Eleitoral");
        btnCola.addActionListener(e -> JOptionPane.showMessageDialog(this,
BancoCandidatos.getColaEleitoralTexto(), "Candidatos Fictícios", JOptionPane.INFORMATION_MESSAGE));

       JButton btnApuracao = new JButton("Boletim de Urna (Apurar)");


        btnApuracao.addActionListener(e -> abrirApuracao());

       botoesApoio.add(btnCola);
       botoesApoio.add(btnApuracao);

       barraTopo.add(lblStatusNuvem, BorderLayout.WEST);
       barraTopo.add(botoesApoio, BorderLayout.EAST);
       containerPrincipal.add(barraTopo, BorderLayout.NORTH);

       JPanel painelVisor = new JPanel(new BorderLayout(10, 10));
       painelVisor.setBackground(new Color(245, 247, 245));
       painelVisor.setBorder(BorderFactory.createCompoundBorder(
               new LineBorder(new Color(140, 140, 140), 3),
               new EmptyBorder(18, 20, 15, 20)
       ));

       JPanel visorTopo = new JPanel();
       visorTopo.setLayout(new BoxLayout(visorTopo, BoxLayout.Y_AXIS));
       visorTopo.setOpaque(false);

       lblSeuVotoPara = new JLabel("SEU VOTO PARA");
       lblSeuVotoPara.setFont(new Font("SansSerif", Font.BOLD, 15));

       lblCargo = new JLabel("DEPUTADO FEDERAL");
       lblCargo.setFont(new Font("SansSerif", Font.BOLD, 24));
       lblCargo.setBorder(new EmptyBorder(8, 25, 12, 0));

       painelDigitos = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
       painelDigitos.setOpaque(false);
       painelDigitos.setBorder(new EmptyBorder(0, 25, 10, 0));

       visorTopo.add(lblSeuVotoPara);
       visorTopo.add(lblCargo);
       visorTopo.add(painelDigitos);

       JPanel visorCentro = new JPanel();
       visorCentro.setLayout(new BoxLayout(visorCentro, BoxLayout.Y_AXIS));
       visorCentro.setOpaque(false);
       visorCentro.setBorder(new EmptyBorder(10, 10, 10, 10));

       lblNomeCandidato = new JLabel(" ");
       lblNomeCandidato.setFont(new Font("SansSerif", Font.BOLD, 18));

       lblPartido = new JLabel(" ");
       lblPartido.setFont(new Font("SansSerif", Font.PLAIN, 16));
       lblPartido.setBorder(new EmptyBorder(6, 0, 6, 0));

       lblVice = new JLabel(" ");
       lblVice.setFont(new Font("SansSerif", Font.PLAIN, 15));

       lblAvisoGrande = new JLabel(" ");
       lblAvisoGrande.setFont(new Font("SansSerif", Font.BOLD, 34));
       lblAvisoGrande.setForeground(new Color(40, 40, 40));
       lblAvisoGrande.setBorder(new EmptyBorder(15, 10, 10, 0));

       visorCentro.add(lblNomeCandidato);
       visorCentro.add(lblPartido);
       visorCentro.add(lblVice);
       visorCentro.add(lblAvisoGrande);


txtInstrucoes = new JTextArea(
        "Aperte a tecla:\n" +
        " CONFIRMA para CONFIRMAR este voto\n" +
        " CORRIGE para REINICIAR este voto"
);
txtInstrucoes.setEditable(false);
txtInstrucoes.setOpaque(false);
txtInstrucoes.setFont(new Font("SansSerif", Font.PLAIN, 13));
txtInstrucoes.setBorder(BorderFactory.createMatteBorder(2, 0, 0, 0, Color.DARK_GRAY));

painelVisor.add(visorTopo, BorderLayout.NORTH);
painelVisor.add(visorCentro, BorderLayout.CENTER);
painelVisor.add(txtInstrucoes, BorderLayout.SOUTH);

JPanel painelDireita = new JPanel(new BorderLayout(0, 10));
painelDireita.setPreferredSize(new Dimension(340, 0));
painelDireita.setOpaque(false);

JPanel painelJustica = new JPanel();
painelJustica.setBackground(Color.WHITE);
painelJustica.setBorder(new LineBorder(Color.GRAY, 2));
JLabel lblJustica = new JLabel("URNA CIDADÃ • SIMULADOR");
lblJustica.setFont(new Font("SansSerif", Font.BOLD, 15));
lblJustica.setBorder(new EmptyBorder(12, 10, 12, 10));
painelJustica.add(lblJustica);

JPanel blocoTeclado = new JPanel(new BorderLayout(10, 15));
blocoTeclado.setBackground(new Color(42, 44, 48));
blocoTeclado.setBorder(new EmptyBorder(20, 20, 20, 20));

JPanel gridNumeros = new JPanel(new GridLayout(4, 3, 12, 12));
gridNumeros.setOpaque(false);

String[] teclas = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "", "0", ""};
for (String t : teclas) {
    if (t.isEmpty()) {
        JLabel vazio = new JLabel();
        gridNumeros.add(vazio);
    } else {
        JButton btnNum = new JButton(t);
        btnNum.setFont(new Font("SansSerif", Font.BOLD, 20));
        btnNum.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        btnNum.setBackground(new Color(22, 23, 26));
        btnNum.setForeground(Color.WHITE);
        btnNum.setOpaque(true);
        btnNum.setContentAreaFilled(true);
        btnNum.setBorderPainted(false);
        btnNum.setFocusPainted(false);
        btnNum.addActionListener(e -> digitarNumero(t));
        gridNumeros.add(btnNum);
    }
}

JPanel painelAcoes = new JPanel(new GridLayout(1, 3, 8, 0));
painelAcoes.setOpaque(false);

       JButton btnBranco = new JButton("BRANCO");
       btnBranco.setUI(new javax.swing.plaf.basic.BasicButtonUI());
       btnBranco.setBackground(Color.WHITE);
       btnBranco.setForeground(Color.BLACK);
       btnBranco.setOpaque(true);
       btnBranco.setContentAreaFilled(true);
       btnBranco.setFont(new Font("SansSerif", Font.BOLD, 11));
       btnBranco.addActionListener(e -> apertarBranco());


       JButton btnCorrige = new JButton("CORRIGE");
       btnCorrige.setUI(new javax.swing.plaf.basic.BasicButtonUI());
       btnCorrige.setBackground(new Color(235, 115, 35));
       btnCorrige.setForeground(Color.BLACK);
       btnCorrige.setOpaque(true);
       btnCorrige.setContentAreaFilled(true);
       btnCorrige.setFont(new Font("SansSerif", Font.BOLD, 11));
       btnCorrige.addActionListener(e -> apertarCorrige());

       JButton btnConfirma = new JButton("CONFIRMA");
       btnConfirma.setUI(new javax.swing.plaf.basic.BasicButtonUI());
       btnConfirma.setBackground(new Color(45, 175, 80));
       btnConfirma.setForeground(Color.BLACK);
       btnConfirma.setOpaque(true);
       btnConfirma.setContentAreaFilled(true);
       btnConfirma.setFont(new Font("SansSerif", Font.BOLD, 11));
       btnConfirma.addActionListener(e -> apertarConfirma());

       painelAcoes.add(btnBranco);
       painelAcoes.add(btnCorrige);
       painelAcoes.add(btnConfirma);

       blocoTeclado.add(gridNumeros, BorderLayout.CENTER);
       blocoTeclado.add(painelAcoes, BorderLayout.SOUTH);

       painelDireita.add(painelJustica, BorderLayout.NORTH);
       painelDireita.add(blocoTeclado, BorderLayout.CENTER);

       containerPrincipal.add(painelVisor, BorderLayout.CENTER);
       containerPrincipal.add(painelDireita, BorderLayout.EAST);

       setContentPane(containerPrincipal);
   }

   private int getDigitosEsperados() {
       return etapaAtual == 0 ? 4 : 2;
   }

   private String getNomeCargoAtual() {
       return etapaAtual == 0 ? "Deputado Federal" : "Presidente";
   }

   private void digitarNumero(String digito) {
       if (ocupado || etapaAtual == 2 || votoBranco) return;
       if (numeroDigitado.length() < getDigitosEsperados()) {
           SomUrna.tocarTecla();
           numeroDigitado.append(digito);
           atualizarTela();
       }
   }

    private void apertarBranco() {
        if (ocupado || etapaAtual == 2) return;
        if (numeroDigitado.length() == 0) {
            SomUrna.tocarTecla();
            votoBranco = true;
            atualizarTela();
        } else {
            JOptionPane.showMessageDialog(this, "Para votar em BRANCO, o campo de números deve estar vazio. Aperte CORRIGE primeiro.");
        }
    }

   private void apertarCorrige() {
       if (ocupado || etapaAtual == 2) return;
       SomUrna.tocarTecla();
       numeroDigitado.setLength(0);
       votoBranco = false;


       atualizarTela();
   }

   private void apertarConfirma() {
       if (ocupado || etapaAtual == 2) return;

        int esperados = getDigitosEsperados();
        if (!votoBranco && numeroDigitado.length() < esperados) {
            JOptionPane.showMessageDialog(this, "Digite todos os " + esperados + " dígitos ou aperte BRANCO.");
            return;
        }

       String cargo = getNomeCargoAtual();
       String numStr = numeroDigitado.toString();
       Voto voto;

       if (votoBranco) {
           voto = new Voto(cargo, "BRANCO", "VOTO EM BRANCO", "-", TipoVoto.BRANCO);
       } else if (etapaAtual == 0) {
           CandidatoProporcional dep = BancoCandidatos.buscarDeputado(numStr);
           if (dep != null) {
               voto = new Voto(cargo, numStr, dep.getNome(), dep.getPartido(), TipoVoto.VALIDO);
           } else {
               voto = new Voto(cargo, numStr, "VOTO NULO", "-", TipoVoto.NULO);
           }
       } else {
           CandidatoMajoritario pres = BancoCandidatos.buscarPresidente(numStr);
           if (pres != null) {
               voto = new Voto(cargo, numStr, pres.getNome(), pres.getPartido(), TipoVoto.VALIDO);
           } else {
               voto = new Voto(cargo, numStr, "VOTO NULO", "-", TipoVoto.NULO);
           }
       }

       ocupado = true;
        lblStatusNuvem.setText("Registrando voto...");
        new SwingWorker<Void, Void>() {
            protected Void doInBackground() {
                repositorio.registrarVoto(voto);
                return null;
            }
            protected void done() {
                ocupado = false;
                try {
                    get();
                    lblStatusNuvem.setText("Status: " + repositorio.getModoOperacao());
                    avancarEtapa();
                } catch (Exception ex) {
                    lblStatusNuvem.setText("Falha no registro");
                    JOptionPane.showMessageDialog(TelaUrnaFrame.this, "Falha no registro do voto.");
                }
            }
        }.execute();
    }

    private void avancarEtapa() {
       SomUrna.tocarTecla();

       numeroDigitado.setLength(0);
       votoBranco = false;
       etapaAtual++;

       if (etapaAtual == 2) {
           SomUrna.tocarConfirmacao();
           atualizarTela();
           Timer timerProximoEleitor = new Timer(3500, e -> {
               etapaAtual = 0;
               atualizarTela();
           });
           timerProximoEleitor.setRepeats(false);
           timerProximoEleitor.start();
       } else {
           atualizarTela();
       }
   }

       private void abrirApuracao() {
        if (ocupado) return;
        ocupado = true;
        lblStatusNuvem.setText("Consultando votos...");
        new SwingWorker<java.util.List<Voto>, Void>() {
            protected java.util.List<Voto> doInBackground() {
                return repositorio.listarTodosVotos();
            }
            protected void done() {
                try {
                    java.util.List<Voto> votos = get();
                    lblStatusNuvem.setText("Status: " + repositorio.getModoOperacao());
                    new TelaApuracaoDialog(TelaUrnaFrame.this, votos,
                            repositorio.getModoOperacao()).setVisible(true);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(TelaUrnaFrame.this, "Falha na apuração.");
                } finally {
                    ocupado = false;
                }
            }
        }.execute();
    }

private void atualizarTela() {
       painelDigitos.removeAll();
       lblNomeCandidato.setText(" ");
       lblPartido.setText(" ");
       lblVice.setText(" ");


lblAvisoGrande.setText(" ");

if (etapaAtual == 2) {
    lblSeuVotoPara.setText(" ");
    lblCargo.setText(" ");
    lblAvisoGrande.setFont(new Font("SansSerif", Font.BOLD, 64));
    lblAvisoGrande.setText("       FIM");
    txtInstrucoes.setText("Simulação concluída. Consulte o status de armazenamento.");
    painelDigitos.revalidate();
    painelDigitos.repaint();
    return;
}

lblAvisoGrande.setFont(new Font("SansSerif", Font.BOLD, 30));
lblSeuVotoPara.setText("SEU VOTO PARA");
lblCargo.setText(getNomeCargoAtual().toUpperCase());
txtInstrucoes.setText(
        "Aperte a tecla:\n" +
        " CONFIRMA para CONFIRMAR este voto\n" +
        " CORRIGE para REINICIAR este voto"
);

if (votoBranco) {
    lblAvisoGrande.setText("VOTO EM BRANCO");
    painelDigitos.revalidate();
    painelDigitos.repaint();
    return;
}

int esperados = getDigitosEsperados();
for (int i = 0; i < esperados; i++) {
    JLabel box = new JLabel("", SwingConstants.CENTER);
    box.setPreferredSize(new Dimension(42, 52));
    box.setFont(new Font("SansSerif", Font.BOLD, 28));
    box.setForeground(Color.BLACK);
    box.setBackground(Color.WHITE);
    box.setOpaque(true);
    box.setBorder(new LineBorder(Color.BLACK, 2));
    if (i < numeroDigitado.length()) {
        box.setText(String.valueOf(numeroDigitado.charAt(i)));
    }
    painelDigitos.add(box);
}

if (numeroDigitado.length() == esperados) {
    String num = numeroDigitado.toString();
    if (etapaAtual == 0) {
        CandidatoProporcional dep = BancoCandidatos.buscarDeputado(num);
        if (dep != null) {
             lblNomeCandidato.setText("Nome: " + dep.getNome());
             lblPartido.setText("Partido: " + dep.getPartido());
        } else {
             lblAvisoGrande.setText("NÚMERO ERRADO • VOTO NULO");
        }
    } else {
        CandidatoMajoritario pres = BancoCandidatos.buscarPresidente(num);
        if (pres != null) {
             lblNomeCandidato.setText("Nome: " + pres.getNome());
             lblPartido.setText("Partido: " + pres.getPartido());
             lblVice.setText("Vice-Presidente: " + pres.getNomeVice());
        } else {
             lblAvisoGrande.setText("NÚMERO ERRADO • VOTO NULO");
        }
    }


             }

             painelDigitos.revalidate();
             painelDigitos.repaint();
         }
    }
