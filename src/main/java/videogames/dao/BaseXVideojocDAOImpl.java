package videogames.dao;

import org.basex.core.Context;
import org.basex.query.QueryException;
import org.basex.query.QueryProcessor;
import videogames.model.Videojoc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class BaseXVideojocDAOImpl implements VideojocDAO {
    private static final String FIELD_SEPARATOR = "|";
    private static final String PLATFORM_SEPARATOR = ";";
    private final Context context;

    public BaseXVideojocDAOImpl(Context context) {
        this.context = context;
    }

    @Override
    public List<Videojoc> listAll() {
        String xquery = "for $j in /cataleg/joc\n" +
                "return string-join((\n" +
                "  $j/@id/string(),\n" +
                "  $j/@estat/string(),\n" +
                "  normalize-space($j/titol),\n" +
                "  normalize-space($j/desenvolupador),\n" +
                "  normalize-space($j/preu),\n" +
                "  string-join($j/plataformes/plataforma/data(), '" + PLATFORM_SEPARATOR + "'),\n" +
                "  normalize-space($j/any_llancament)\n" +
                "), '" + FIELD_SEPARATOR + "')";
        return executeListQuery(xquery);
    }

    @Override
    public Videojoc findById(String id) {
        String xquery = "for $j in /cataleg/joc[@id = '" + escape(id) + "']\n" +
                "return string-join((\n" +
                "  $j/@id/string(),\n" +
                "  $j/@estat/string(),\n" +
                "  normalize-space($j/titol),\n" +
                "  normalize-space($j/desenvolupador),\n" +
                "  normalize-space($j/preu),\n" +
                "  string-join($j/plataformes/plataforma/data(), '" + PLATFORM_SEPARATOR + "'),\n" +
                "  normalize-space($j/any_llancament)\n" +
                "), '" + FIELD_SEPARATOR + "')";
        List<Videojoc> result = executeListQuery(xquery);
        return result.isEmpty() ? null : result.get(0);
    }

    @Override
    public void addVideojoc(Videojoc videojoc) {
        String xml = buildVideojocXml(videojoc);
        String xquery = "let $new := " + xml + "\n" +
                "return insert node $new into /cataleg";
        executeUpdate(xquery);
    }

    @Override
    public void addPlataforma(String id, String plataforma) {
        String xquery = "let $node := <plataforma>" + escapeXml(plataforma) + "</plataforma>\n" +
                "return insert node $node into /cataleg/joc[@id = '" + escape(id) + "']/plataformes";
        executeUpdate(xquery);
    }

    @Override
    public void updatePreu(String id, double preu) {
        String xquery = "replace value of node /cataleg/joc[@id = '" + escape(id) + "']/preu\n" +
                "with '" + preu + "'";
        executeUpdate(xquery);
    }

    @Override
    public void updateEstat(String id, String estat) {
        String xquery = "replace value of node /cataleg/joc[@id = '" + escape(id) + "']/@estat\n" +
                "with '" + escape(estat) + "'";
        executeUpdate(xquery);
    }

    @Override
    public void deleteVideojoc(String id) {
        String xquery = "delete node /cataleg/joc[@id = '" + escape(id) + "']";
        executeUpdate(xquery);
    }

    private List<Videojoc> executeListQuery(String xquery) {
        List<Videojoc> videojocs = new ArrayList<>();
        try {
            QueryProcessor qp = new QueryProcessor(xquery, context);
            Iterable<?> result = qp.value();
            for (Object item : result) {
                String line = item.toString();
                if (!line.isBlank()) {
                    Videojoc videojoc = parseRow(line);
                    if (videojoc != null) {
                        videojocs.add(videojoc);
                    }
                }
            }
        } catch (QueryException e) {
            throw new RuntimeException("Error executing read query: " + e.getMessage(), e);
        }
        return videojocs;
    }

    private void executeUpdate(String xquery) {
        try {
            QueryProcessor qp = new QueryProcessor(xquery, context);
            qp.value();
        } catch (QueryException e) {
            throw new RuntimeException("Error executing update: " + e.getMessage(), e);
        }
    }

    private Videojoc parseRow(String row) {
        if (row == null || row.isBlank()) {
            return null;
        }
        
        // Limpiar caracteres especiales que BaseX pueda agregar
        row = row.replace("\u200b", "").replace("\u200c", "").replace("\u200d", "");
        
        // Split usando el separador de campos
        String[] parts = row.split("\\" + FIELD_SEPARATOR, -1);
        if (parts.length != 7) {
            return null;
        }
        
        // Procesar plataformas
        List<String> plataformes = Arrays.stream(parts[5].split(PLATFORM_SEPARATOR, -1))
                .filter(s -> !s.isBlank())
                .map(String::trim)
                .collect(Collectors.toList());
        
        // Procesar números
        double preu = 0.0;
        int any = 0;
        try {
            preu = Double.parseDouble(parts[4].trim());
        } catch (NumberFormatException ignored) {
        }
        try {
            any = Integer.parseInt(parts[6].trim());
        } catch (NumberFormatException ignored) {
        }
        
        // Limpiar IDs y estat de comillas extras
        String id = parts[0].trim().replaceAll("['\"]", "");
        String estat = parts[1].trim().replaceAll("['\"]", "");
        
        // Crear videojoc con campos trimmed
        return new Videojoc(
            id, 
            estat, 
            parts[2].trim(), 
            parts[3].trim(), 
            preu, 
            plataformes, 
            any
        );
    }

    private String buildVideojocXml(Videojoc videojoc) {
        String platformsXml = videojoc.getPlataformes().stream()
                .map(this::escapeXml)
                .map(platform -> "<plataforma>" + platform + "</plataforma>")
                .collect(Collectors.joining());
        return "<joc id='" + escape(videojoc.getId()) + "' estat='" + escape(videojoc.getEstat()) + "'>" +
                "<titol>" + escapeXml(videojoc.getTitol()) + "</titol>" +
                "<desenvolupador>" + escapeXml(videojoc.getDesenvolupador()) + "</desenvolupador>" +
                "<preu>" + videojoc.getPreu() + "</preu>" +
                "<plataformes>" + platformsXml + "</plataformes>" +
                "<any_llancament>" + videojoc.getAnyLlançament() + "</any_llancament>" +
                "</joc>";
    }

    private String escape(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("'", "&apos;").replace("\"", "&quot;");
    }

    private String escapeXml(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }
}
