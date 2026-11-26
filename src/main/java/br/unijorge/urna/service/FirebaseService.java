package br.unijorge.urna.service;

import br.unijorge.urna.model.TipoVoto;
import br.unijorge.urna.model.Voto;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import java.util.*;
import java.util.concurrent.TimeUnit;

public class FirebaseService implements RepositorioVotos {
    private static final String COLECAO = "votos_urna_cidada";
    private static final int LIMITE_SEGUNDOS = 5;
    private static final int LIMITE_LEITURA_SEGUNDOS = 15;
    private final RepositorioLocalFallback fallback = new RepositorioLocalFallback();
    private final Map<String, Voto> cacheNuvem = new LinkedHashMap<>();
    private final Map<String, Voto> pendentes = new LinkedHashMap<>();
    private Firestore db;
    private volatile String status = "Nuvem não verificada";

    public FirebaseService() {
        try {
            if (FirebaseApp.getApps().isEmpty()) {
                FirebaseOptions options = FirebaseOptions.builder()
                        .setCredentials(GoogleCredentials.getApplicationDefault()).build();
                FirebaseApp.initializeApp(options);
            }
            db = FirestoreClient.getFirestore();
        } catch (Exception e) {
            status = "Local: Firebase indisponível";
            System.err.println("Inicialização do Firebase indisponível: " + e.getClass().getSimpleName());
        }
    }

    public synchronized void registrarVoto(Voto voto) {
        fallback.registrarVoto(voto);
        pendentes.put(voto.getId(), voto);
        if (db == null) { status = "Local: Firebase indisponível"; return; }
        enviarPendente(voto);
    }

    private void enviarPendente(Voto voto) {
        try {
            db.collection(COLECAO).document(voto.getId()).set(voto.toMap())
                    .get(LIMITE_SEGUNDOS, TimeUnit.SECONDS);
            cacheNuvem.put(voto.getId(), voto);
            pendentes.remove(voto.getId());
            status = "Nuvem: gravação confirmada";
        } catch (Exception e) {
            if (e instanceof InterruptedException) Thread.currentThread().interrupt();
            status = "Local: envio não confirmado";
            System.err.println("Envio não confirmado: " + e.getClass().getSimpleName());
        }
    }

    public synchronized List<Voto> listarTodosVotos() {
        if (db != null) {
            try {
                Map<String, Voto> leitura = new LinkedHashMap<>();
                for (QueryDocumentSnapshot doc : db.collection(COLECAO).get()
                        .get(LIMITE_LEITURA_SEGUNDOS, TimeUnit.SECONDS).getDocuments()) {
                    Voto voto = new Voto(doc.getId(), doc.getString("cargo"),
                            doc.getString("numeroDigitado"), doc.getString("nomeCandidato"),
                            doc.getString("partido"), TipoVoto.valueOf(doc.getString("tipoVoto")),
                            doc.getString("dataHora"));
                    leitura.put(voto.getId(), voto);
                }
                cacheNuvem.clear();
                cacheNuvem.putAll(leitura);
                pendentes.keySet().removeAll(leitura.keySet());
                status = "Nuvem: leitura confirmada";
            } catch (Exception e) {
                if (e instanceof InterruptedException) Thread.currentThread().interrupt();
                status = "Apuração parcial: cache + local";
                System.err.println("Leitura indisponível: " + e.getClass().getSimpleName());
            }
        }
        Map<String, Voto> todos = new LinkedHashMap<>(cacheNuvem);
        for (Voto voto : fallback.listarTodosVotos()) todos.putIfAbsent(voto.getId(), voto);
        return List.copyOf(todos.values());
    }

    public synchronized String getModoOperacao() {
        return status + (pendentes.isEmpty() ? "" : " | " + pendentes.size() + " não confirmados");
    }
}
