package model.finders;

import model.abstractions.EntityFinder;
import model.comparators.DefaultComporator;
import shared.entites.abstractions.Entity;
import shared.entites.abstractions.EntityCollection;
import shared.logging.abstractions.Level;
import shared.logging.abstractions.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class DefaultEntityFinder implements EntityFinder {

    private final DefaultComporator comparator;
    private final Logger logger;
    private final int threadCount;

    public DefaultEntityFinder(Logger logger) {
        this(logger, Runtime.getRuntime().availableProcessors());
    }

    public DefaultEntityFinder(Logger logger, int threadCount) {
        this.comparator = new DefaultComporator();
        this.logger = logger;
        this.threadCount = Math.max(1, threadCount);
    }

    @Override
    public int findEntity(EntityCollection collection, Entity target) {

        logger.log(Level.INFO, "Начат поиск вхождений");

        List<Entity> list = collection.getEntityList();
        int size = list.size();

        int actualThreads = Math.min(threadCount, size);
        ExecutorService executor = Executors.newFixedThreadPool(actualThreads);
        List<Callable<Integer>> tasks = new ArrayList<>();

        int chunkSize = (size + actualThreads - 1) / actualThreads;
        for (int i = 0; i < size; i += chunkSize) {
            int start = i;
            int end = Math.min(i + chunkSize, size);
            tasks.add(() -> countInRange(list, target, start, end));
            logger.log(Level.INFO, "Инициализирован поток для поиска среди элементов от %d до %d".formatted(start, end));
        }

        int totalMatches = 0;
        try {
            List<Future<Integer>> results = executor.invokeAll(tasks);
            for (Future<Integer> future : results) {
                totalMatches += future.get();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.log(Level.FATAL, "Поиск вхождений был прерван: " + e.getMessage());
        } catch (ExecutionException e) {
            logger.log(Level.FATAL, "Ошибка при выполнении потока поиска вхождений: " + e.getMessage());
        } finally {
            executor.shutdown();
        }

        logger.log(Level.INFO, "Количество вхождений элемента: " + totalMatches);
        return totalMatches;
    }

    private int countInRange(List<Entity> list, Entity target, int start, int end) {
        int count = 0;
        for (int i = start; i < end; i++) {
            if (comparator.compare(list.get(i), target) == 0) {
                count++;
            }
        }
        return count;
    }
}