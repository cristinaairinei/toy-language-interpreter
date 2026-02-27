/*package repository;

import exception.MyException;
import model.PrgState;
import model.statements.IStmt;
import model.values.IValue;
import model.values.StringValue;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class Repository implements IRepository {
    private List<PrgState> prgList;
    private String logFilePath; //fisierul log

    public Repository(String logFilePath) {
        this.prgList = new ArrayList<>(); //empty list of prg states
        this.logFilePath = logFilePath; //fisierul pt log
    }

    @Override
    public void addPrg(PrgState state) {
        prgList.add(state);
    }

    @Override
    public PrgState getCrtPrg() {
        return prgList.get(0);
    }

    @Override
    public void logPrgStateExec() throws MyException { // scrie starea completă a programului într-un fișier text
        PrgState prg = prgList.get(0);

        try (PrintWriter logFile = new PrintWriter(new BufferedWriter(new FileWriter(logFilePath, true)))) {

            //toate instr ramase in ord care vor fi executate
            logFile.println("ExeStack:");
            for (IStmt stmt : prg.getStk().getReversed()) {
                logFile.println(stmt.toString());
            }

            //toate var+valori
            logFile.println("SymTable:");
            for (Map.Entry<String, IValue> entry : prg.getSymTable().getContent().entrySet()) {
                logFile.println(entry.getKey() + " -> " + entry.getValue());
            }

            //lista de output uri
            logFile.println("Out:");
            for (IValue val : prg.getOut().getList()) {
                logFile.println(val.toString());
            }

            //lista fișierelor curent deschise în program.
            logFile.println("FileTable:");
            for (Map.Entry<StringValue, BufferedReader> entry : prg.getFileTable().getContent().entrySet()) {
                logFile.println(entry.getKey().getVal());
            }

           //(adr+valori->toata memoria alocata cu new)
            logFile.println("Heap:");
            for (Map.Entry<Integer, IValue> entry : prg.getHeap().getContent().entrySet()) {
                logFile.println(entry.getKey() + " -> " + entry.getValue());
            }


        } catch (IOException e) {
            throw new MyException(e.getMessage());
        }
    }
}
*/
package repository;

import exception.MyException;
import model.PrgState;
import model.statements.IStmt;
import model.values.IValue;
import model.values.StringValue;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class Repository implements IRepository {
    private List<PrgState> prgList; //list of prg states
    private String logFilePath; //fisierul log

    public Repository(String logFilePath) {
        this.prgList = new ArrayList<>(); //empty list of prg states
        this.logFilePath = logFilePath;
    }

    @Override
    public void addPrg(PrgState state) {
        prgList.add(state);
    }

   /* @Override
    public PrgState getCrtPrg() {
        return prgList.get(0);
    }*/

    @Override
    public void logPrgStateExec(PrgState prg) throws MyException { //logarea oricarui progr din lista

        try (PrintWriter logFile = new PrintWriter(new BufferedWriter(new FileWriter(logFilePath, true)))) {

            //id ul progr
            logFile.println("=====================");
            logFile.println("ID = " + prg.getId());

            //toate instr ramase in ord care vor fi executate
            logFile.println("ExeStack:");
            for (IStmt stmt : prg.getExeStack().getReversed()) {
                logFile.println(stmt.toString());
            }

            //toate var+valori
            logFile.println("SymTable:");
            for (Map.Entry<String, IValue> entry : prg.getSymTable().getContent().entrySet()) {
                logFile.println(entry.getKey() + " -> " + entry.getValue());
            }

            //lista de output uri
            logFile.println("Out:");
            for (IValue val : prg.getOut().getList()) {
                logFile.println(val.toString());
            }

            //lista fișierelor curent deschise în program.
            logFile.println("FileTable:");
            for (Map.Entry<StringValue, BufferedReader> entry : prg.getFileTable().getContent().entrySet()) {
                logFile.println(entry.getKey().getVal());
            }

            //(adr+valori->toata memoria alocata cu new)
            logFile.println("Heap:");
            for (Map.Entry<Integer, IValue> entry : prg.getHeap().getContent().entrySet()) {
                logFile.println(entry.getKey() + " -> " + entry.getValue());
            }

        } catch (IOException e) {
            throw new MyException(e.getMessage());
        }
    }

    @Override
    public List<PrgState> getPrgList() {
        return prgList;
    }

    @Override
    public void setPrgList(List<PrgState> list) {
        this.prgList = list;
    }
}
