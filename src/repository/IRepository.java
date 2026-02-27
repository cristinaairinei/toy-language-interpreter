/*package repository;

import exception.MyException;
import model.PrgState;

public interface IRepository {
    void addPrg(PrgState state);
     PrgState getCrtPrg();
    void logPrgStateExec() throws MyException;

}
*/
package repository;
import exception.MyException;
import model.PrgState;
import java.util.List;

public interface IRepository {
    void addPrg(PrgState state);
    //PrgState getCrtPrg();
    void logPrgStateExec(PrgState state) throws MyException;
    List<PrgState> getPrgList();
    void setPrgList(List<PrgState> list);
}
