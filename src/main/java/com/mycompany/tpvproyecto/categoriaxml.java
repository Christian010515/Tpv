package com.mycompany.tpvproyecto;

import com.mycompany.tpvproyecto.Componentes.Categoria;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class categoriaxml {

    private static final String FILE_PATH = "categorias.xml";

    // Sobrescribe el archivo para que sea una copia exacta de lo que ves en pantalla
    public static void guardarCategorias(List<Categoria> categorias) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            // Creamos un documento NUEVO siempre (para evitar duplicados)
            Document doc = builder.newDocument();
            Element root = doc.createElement("categorias");
            doc.appendChild(root);

            for (Categoria cat : categorias) {
                Element categoriaElement = doc.createElement("categoria");
                // Guardamos el nombre como atributo
                categoriaElement.setAttribute("nombre", cat.getNombre());
                root.appendChild(categoriaElement);
            }

            // Escribimos el archivo
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File(FILE_PATH));
            transformer.transform(source, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Categoria> cargarCategorias() {
        List<Categoria> lista = new ArrayList<>();
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) {
                return lista; // Si no hay archivo, devolvemos lista vacía
            }
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(file);
            doc.getDocumentElement().normalize();

            NodeList nodos = doc.getElementsByTagName("categoria");

            for (int i = 0; i < nodos.getLength(); i++) {
                Node node = nodos.item(i);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element elemento = (Element) node;
                    String nombre = elemento.getAttribute("nombre");

                    // Creamos el objeto Categoria visual
                    lista.add(new Categoria(nombre));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}
