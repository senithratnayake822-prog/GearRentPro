package gear_rent_pro.layred.ijse.edu.dao;

import gear_rent_pro.layred.ijse.edu.dao.SuperDao;
import java.util.ArrayList;


public interface CurdDao<T, ID> extends SuperDao {
    public boolean save(T t) throws Exception;
    public boolean update(T t) throws Exception;
    public boolean delete(ID id) throws Exception;
    public T search(ID id) throws Exception;
    public ArrayList<T> getAll() throws Exception;
}
