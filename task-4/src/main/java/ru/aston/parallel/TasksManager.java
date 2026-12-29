package ru.aston.parallel;

import java.util.LinkedList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class TasksManager implements QueueManager {
	private final LinkedList<Thread> activeTasks = new LinkedList<>();
	private final LinkedList<Condition> activeConditions = new LinkedList<>();
	private final ReentrantLock lock = new ReentrantLock();
	private int position = 0;

	public void addTask(Runnable task) {
		Condition condition = lock.newCondition();
		Thread t = new Thread(new QueueableTaskDecorator(task, this, activeTasks.size()));
		activeTasks.add(t);
		activeConditions.add(condition);
	}

	public void runTasks() {
		activeTasks.forEach(Thread::start);
	}

	public void stopTasks() {
		activeTasks.forEach(Thread::interrupt);
	}

	public void waitForFinished() {
		activeTasks.forEach(thread -> {
			try {
				thread.join();
			}
			catch (InterruptedException ignored) {
			}
		});
	}

	@Override
	public void awaitForMyTurn(int taskId) throws InterruptedException {
		lock.lock();
		try {
			while (taskId != position) {
				activeConditions.get(taskId).await();
			}
		}
		finally {
			lock.unlock();
		}
	}

	@Override
	public void taskFinished(int taskId) {
		lock.lock();
		try {
			if (taskId != position) {
				return;
			}
			position = getNextPos(position);
			activeConditions.get(position).signal();
		}
		finally {
			lock.unlock();
		}
	}

	private int getNextPos(int position) {
		return ((position + 1) > (activeConditions.size() - 1) ? 0 : (position + 1));
	}
}
