package controller;

import exception.MyException;
import model.PrgState;
import model.statements.IStmt;
import model.values.IValue;
import model.values.RefValue;
import repository.IRepository;

import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

//exec of the program
public class Controller {
    private IRepository repo;
    private ExecutorService executor; //permite rularea in paralel

    public IRepository getRepo() {
        return repo;
    }

    public Controller(IRepository r) { //contructor->a repo obj
        repo = r;
    }


    //adresele din SymTable ale tuturor variabilelor care sunt RefValue
    private List<Integer> getAddrFromSymTable(Collection<IValue> symTableValues) {
        return symTableValues.stream()
                .filter(v -> v instanceof RefValue)
                .map(v -> ((RefValue) v).getAddress())
                .collect(Collectors.toList());
    }

    //adresele accesibile prin referințe
    private List<Integer> getIndirectAddresses(Map<Integer, IValue> heap, List<Integer> roots) {
        List<Integer> visited = new ArrayList<>(roots);
        boolean changed = true;

        while (changed) {
            changed = false;

            List<Integer> newAddresses = heap.entrySet().stream()
                    .filter(e -> visited.contains(e.getKey())) //pastr doar adresele vizitate
                    .filter(e -> e.getValue() instanceof RefValue) //pastr doar refvalues
                    .map(e -> ((RefValue) e.getValue()).getAddress()) //extr adr la care pointeaza ref
                    .filter(addr -> !visited.contains(addr))
                    .collect(Collectors.toList()); //pune adr noi in lista

            if (!newAddresses.isEmpty()) {
                visited.addAll(newAddresses);
                changed = true;
            }
        }
        return visited;
    }

    //curata heapul
    private Map<Integer, IValue> safeGarbageCollector(List<Integer> aliveAddresses,
                                                      Map<Integer, IValue> heap) {

        return heap.entrySet().stream()
                .filter(e -> aliveAddresses.contains(e.getKey()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    // doar programele care mai au in stiva instr
    public List<PrgState> removeCompletedPrg(List<PrgState> inPrgList) {
        return inPrgList.stream()
                .filter(PrgState::isNotCompleted)
                .collect(Collectors.toList());
    }

    public void oneStepForAllPrg(List<PrgState> prgList) throws MyException {
        if (executor == null) {
            executor = Executors.newFixedThreadPool(2); //ruleaza max 2 progr simultan
        }
        // starea programelor inainte de executie pentru fiecare
        prgList.forEach(prg -> {
            try {
                repo.logPrgStateExec(prg);
            } catch (MyException e) {
                throw new RuntimeException(e);
            }
        });

        //callables->pt fiec progr creez un callable de exec in paralel(task pe thread care face face un pas)
        List<Callable<PrgState>> callList = prgList.stream()
                .map((PrgState p) -> (Callable<PrgState>) (() -> p.oneStep()))
                .collect(Collectors.toList());//lista de task-uri

        List<PrgState> newPrgList = new ArrayList<>(); //thread uri noi (copiii)

        try {
            List<Future<PrgState>> futureList = executor.invokeAll(callList);
//executorul ruleaza toate task-urile in paralel folosind threadpool-ul
            for (Future<PrgState> future : futureList) { //future->rez executiei
                PrgState result = null; //null daca nu e fork, daca nu e copil
                try {
                    result = future.get();
                } catch (Exception e) {
                    throw new MyException("Exception: " + e.getMessage());
                }
                if (result != null)
                    newPrgList.add(result); // copilul creat de fork
            }

        } catch (InterruptedException e) {
            throw new MyException("Executor intrerupt: " + e.getMessage());
        }

        prgList.addAll(newPrgList);
        repo.setPrgList(prgList); //adaugam copiii

        prgList.forEach(prg -> {
            try {
                repo.logPrgStateExec(prg);
            } catch (MyException e) {
                throw new RuntimeException(e);
            }
        });
    }//starea dupa

//exec toate thread-urile
    public void allStepA5() throws MyException {

        executor = Executors.newFixedThreadPool(2);//ruleaza max 2 progr simultan

        // luam doar programele neterminate
        List<PrgState> prgList = removeCompletedPrg(repo.getPrgList());
        repo.setPrgList(prgList);

        while (prgList.size() > 0) {

            oneStepForAllPrg(prgList);  // executa un pas pentru toate thread-urile

            // garbage collector
            List<Integer> addresses = prgList.stream()//direct
                    .flatMap(p -> getAddrFromSymTable(
                            p.getSymTable().getContent().values()
                    ).stream())
                    .collect(Collectors.toList());

            List<Integer> indirect = prgList.stream() //prin referinta
                    .flatMap(p -> getIndirectAddresses( //le pune intr o lista unica
                            p.getHeap().getContent(),
                            addresses
                    ).stream())
                    .collect(Collectors.toList());

            // curatam heap ul
            prgList.get(0).getHeap().setContent(
                    safeGarbageCollector(indirect, prgList.get(0).getHeap().getContent())
            );

            //eliminam programele terminate
            prgList = removeCompletedPrg(repo.getPrgList());
            if (prgList.size() == 0)
                break;

            repo.setPrgList(prgList);
        }

        executor.shutdownNow();
        repo.setPrgList(prgList); //lista devine goala
    }
}


