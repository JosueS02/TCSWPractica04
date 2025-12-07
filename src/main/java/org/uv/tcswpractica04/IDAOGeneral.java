package org.uv.tcswpractica04;

import java.util.List;

/**
 *
 * @author josue
 */
public interface IDAOGeneral <T, ID>{
    
    public boolean guardar(T pojo);
    
    public T eliminar(ID id);
    
    public T modificar(T pojo, ID id);
    
    public T findById(ID id);
    
    public List<T> findAll();
}
