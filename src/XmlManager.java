import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class XmlManager {

    private final String ARQUIVO = "jogos.xml";

    public void criarXML() {

        try {

            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder builder =
                    factory.newDocumentBuilder();

            Document doc = builder.newDocument();

            Element raiz = doc.createElement("torneio");
            doc.appendChild(raiz);

            salvar(doc);

            System.out.println("XML criado com sucesso!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean idExiste(String id) {

        try {

            Document doc = abrirXML();

            NodeList lista = doc.getElementsByTagName("jogo");

            for (int i = 0; i < lista.getLength(); i++) {

                Element jogo = (Element) lista.item(i);

                if (jogo.getAttribute("id").equals(id)) {
                    return true;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public void adicionarJogo(String id,
                              String jogador1,
                              String jogador2,
                              String placar,
                              String quadra) {

        if (idExiste(id)) {

            System.out.println(
                    "ERRO: Ja existe um jogo com este ID."
            );

            return;
        }

        try {

            Document doc = abrirXML();

            Element jogo = doc.createElement("jogo");
            jogo.setAttribute("id", id);

            Element j1 = doc.createElement("jogador1");
            j1.setTextContent(jogador1);

            Element j2 = doc.createElement("jogador2");
            j2.setTextContent(jogador2);

            Element placarNo = doc.createElement("placar");
            placarNo.setTextContent(placar);

            Element quadraNo = doc.createElement("quadra");
            quadraNo.setTextContent(quadra);

            jogo.appendChild(j1);
            jogo.appendChild(j2);
            jogo.appendChild(placarNo);
            jogo.appendChild(quadraNo);

            doc.getDocumentElement().appendChild(jogo);

            salvar(doc);

            System.out.println("Jogo adicionado!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void listarJogos() {

        try {

            Document doc = abrirXML();

            NodeList lista = doc.getElementsByTagName("jogo");

            if (lista.getLength() == 0) {

                System.out.println("Nenhum jogo cadastrado.");
                return;
            }

            for (int i = 0; i < lista.getLength(); i++) {

                Element jogo = (Element) lista.item(i);

                System.out.println("\n================");

                System.out.println(
                        "ID: "
                        + jogo.getAttribute("id")
                );

                System.out.println(
                        "Jogador 1: "
                        + jogo.getElementsByTagName("jogador1")
                        .item(0)
                        .getTextContent()
                );

                System.out.println(
                        "Jogador 2: "
                        + jogo.getElementsByTagName("jogador2")
                        .item(0)
                        .getTextContent()
                );

                System.out.println(
                        "Placar: "
                        + jogo.getElementsByTagName("placar")
                        .item(0)
                        .getTextContent()
                );

                System.out.println(
                        "Quadra: "
                        + jogo.getElementsByTagName("quadra")
                        .item(0)
                        .getTextContent()
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void alterarPlacar(String id,
                              String novoPlacar) {

        try {

            Document doc = abrirXML();

            NodeList lista =
                    doc.getElementsByTagName("jogo");

            for (int i = 0; i < lista.getLength(); i++) {

                Element jogo =
                        (Element) lista.item(i);

                if (jogo.getAttribute("id")
                        .equals(id)) {

                    jogo.getElementsByTagName("placar")
                            .item(0)
                            .setTextContent(novoPlacar);

                    salvar(doc);

                    System.out.println(
                            "Placar alterado!"
                    );

                    return;
                }
            }

            System.out.println("ID nao encontrado.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void alterarQuadra(String id,
                              String novaQuadra) {

        try {

            Document doc = abrirXML();

            NodeList lista =
                    doc.getElementsByTagName("jogo");

            for (int i = 0; i < lista.getLength(); i++) {

                Element jogo =
                        (Element) lista.item(i);

                if (jogo.getAttribute("id")
                        .equals(id)) {

                    jogo.getElementsByTagName("quadra")
                            .item(0)
                            .setTextContent(novaQuadra);

                    salvar(doc);

                    System.out.println(
                            "Quadra alterada!"
                    );

                    return;
                }
            }

            System.out.println("ID nao encontrado.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void removerJogo(String id) {

        try {

            Document doc = abrirXML();

            NodeList lista =
                    doc.getElementsByTagName("jogo");

            for (int i = 0; i < lista.getLength(); i++) {

                Element jogo =
                        (Element) lista.item(i);

                if (jogo.getAttribute("id")
                        .equals(id)) {

                    jogo.getParentNode()
                            .removeChild(jogo);

                    salvar(doc);

                    System.out.println(
                            "Jogo removido!"
                    );

                    return;
                }
            }

            System.out.println("ID nao encontrado.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void buscarJogoPorId(String id) {

        try {

            Document doc = abrirXML();

            NodeList lista =
                    doc.getElementsByTagName("jogo");

            for (int i = 0; i < lista.getLength(); i++) {

                Element jogo =
                        (Element) lista.item(i);

                if (jogo.getAttribute("id")
                        .equals(id)) {

                    System.out.println("\nJOGO ENCONTRADO");

                    System.out.println(
                            "ID: "
                            + jogo.getAttribute("id")
                    );

                    System.out.println(
                            "Jogador 1: "
                            + jogo.getElementsByTagName("jogador1")
                            .item(0)
                            .getTextContent()
                    );

                    System.out.println(
                            "Jogador 2: "
                            + jogo.getElementsByTagName("jogador2")
                            .item(0)
                            .getTextContent()
                    );

                    System.out.println(
                            "Placar: "
                            + jogo.getElementsByTagName("placar")
                            .item(0)
                            .getTextContent()
                    );

                    System.out.println(
                            "Quadra: "
                            + jogo.getElementsByTagName("quadra")
                            .item(0)
                            .getTextContent()
                    );

                    return;
                }
            }

            System.out.println("Jogo nao encontrado.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void contarJogos() {

        try {

            Document doc = abrirXML();

            NodeList lista =
                    doc.getElementsByTagName("jogo");

            System.out.println(
                    "Quantidade de jogos: "
                    + lista.getLength()
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void filtrarPorQuadra(String quadra) {

        try {

            Document doc = abrirXML();

            NodeList lista =
                    doc.getElementsByTagName("jogo");

            boolean encontrou = false;

            for (int i = 0; i < lista.getLength(); i++) {

                Element jogo =
                        (Element) lista.item(i);

                String quadraXml =
                        jogo.getElementsByTagName("quadra")
                                .item(0)
                                .getTextContent();

                if (quadraXml.equalsIgnoreCase(quadra)) {

                    String jogador1 =
                            jogo.getElementsByTagName("jogador1")
                                    .item(0)
                                    .getTextContent();

                    String jogador2 =
                            jogo.getElementsByTagName("jogador2")
                                    .item(0)
                                    .getTextContent();

                    System.out.println(
                            jogador1 + " x " + jogador2
                    );

                    encontrou = true;
                }
            }

            if (!encontrou) {
                System.out.println(
                        "Nenhum jogo encontrado."
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void criarBackup() {

        try {

            Files.copy(
                    Paths.get("jogos.xml"),
                    Paths.get("jogos_backup.xml"),
                    StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println(
                    "Backup criado com sucesso!"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void ordenarPorId() {

        try {

            Document doc = abrirXML();

            NodeList lista =
                    doc.getElementsByTagName("jogo");

            List<Element> jogos =
                    new ArrayList<>();

            for (int i = 0; i < lista.getLength(); i++) {

                jogos.add(
                        (Element) lista.item(i)
                );
            }

            jogos.sort(
                    Comparator.comparingInt(
                            jogo ->
                                    Integer.parseInt(
                                            jogo.getAttribute("id")
                                    )
                    )
            );

            System.out.println("\nORDENADO POR ID");

            for (Element jogo : jogos) {

                System.out.println(
                        "ID: "
                        + jogo.getAttribute("id")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void ordenarPorJogador() {

        try {

            Document doc = abrirXML();

            NodeList lista =
                    doc.getElementsByTagName("jogo");

            List<Element> jogos =
                    new ArrayList<>();

            for (int i = 0; i < lista.getLength(); i++) {

                jogos.add(
                        (Element) lista.item(i)
                );
            }

            jogos.sort(
                    Comparator.comparing(
                            jogo ->
                                    jogo.getElementsByTagName("jogador1")
                                            .item(0)
                                            .getTextContent()
                    )
            );

            System.out.println(
                    "\nORDENADO POR JOGADOR"
            );

            for (Element jogo : jogos) {

                System.out.println(
                        jogo.getElementsByTagName("jogador1")
                                .item(0)
                                .getTextContent()
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Document abrirXML() throws Exception {

        DocumentBuilderFactory factory =
                DocumentBuilderFactory.newInstance();

        DocumentBuilder builder =
                factory.newDocumentBuilder();

        return builder.parse(
                new File(ARQUIVO)
        );
    }

    private void salvar(Document doc)
            throws Exception {

        TransformerFactory tf =
                TransformerFactory.newInstance();

        Transformer transformer =
                tf.newTransformer();

        DOMSource source =
                new DOMSource(doc);

        StreamResult result =
                new StreamResult(
                        new File(ARQUIVO)
                );

        transformer.transform(
                source,
                result
        );
    }
}