package videogames.dao;

import java.util.List;
import videogames.model.Videojoc;

public interface VideojocDAO {
    List<Videojoc> listAll();
    Videojoc findById(String id);
    void addVideojoc(Videojoc videojoc);
    void addPlataforma(String id, String plataforma);
    void updatePreu(String id, double preu);
    void updateEstat(String id, String estat);
    void deleteVideojoc(String id);
}
