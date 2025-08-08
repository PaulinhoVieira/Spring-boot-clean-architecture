package code.clean.exemplo.domain.service;

public class TaskLimitValidator {
    private static final int MAX_PENDING_TASKS = 10;

    public boolean hasReachedLimit(int currentPendingTasks) {
        return currentPendingTasks >= MAX_PENDING_TASKS;
    }
}
