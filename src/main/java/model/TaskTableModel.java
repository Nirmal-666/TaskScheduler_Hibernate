package model;

import entity.Task;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class TaskTableModel extends AbstractTableModel {

    private final String[] columns = {"ID", "Title", "Description", "Due Date", "Status"};
    private final List<Task> tasks;

    public TaskTableModel(List<Task> tasks) {
        this.tasks = tasks;
    }

    @Override
    public int getRowCount() {
        return tasks.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int colIndex) {
        Task task = tasks.get(rowIndex);

        switch (colIndex) {
            case 0: return task.getId();
            case 1: return task.getTitle();
            case 2: return task.getDescription();
            case 3: return task.getDueDate();
            case 4: return task.getStatus();
        }

        return null;
    }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }
}
