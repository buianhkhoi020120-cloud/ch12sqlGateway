package murach.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class SqlResult implements Serializable {
    private boolean success;
    private boolean select;
    private List<String> columns = new ArrayList<>();
    private List<List<String>> rows = new ArrayList<>();
    private int rowAffected;
    private String errorMessage;
    public SqlResult() {}
    // Getter & Setter

    public boolean isSuccess() {
        return success;
    }
    public void setSuccess(boolean success) {
        this.success = success;
    }
    public boolean isSelect() {
        return select;
    }
    public void setSelect(boolean select) {
        this.select = select;
    }
    public List<String> getColumns() {
        return columns;
    }
    public void setColumns(List<String> columns) {
        this.columns = columns;
    }
    public List<List<String>> getRows() {
        return rows;
    }
    public void setRows(List<List<String>> rows) {
        this.rows = rows;
    }
    public int getRowAffected() {
        return rowAffected;
    }
    public void setRowAffected(int rowAffected) {
        this.rowAffected = rowAffected;
    }
    public String getErrorMessage() {
        return errorMessage;
    }
    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}
