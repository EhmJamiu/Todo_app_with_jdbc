import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TaskDAO {

    Connection con;

    public void connect() {
        try {
            Class.forName("org.postgresql.Driver");
            con = DriverManager.getConnection("jdbc:postgresql://localhost/postgres", "postgres", "Ehm$2020");

        } catch (ClassNotFoundException e) {
            System.out.println("Error occur while loading the driver... ");
        } catch (SQLException e) {
            System.out.println("Error occur while trying to connect to database...");
        } catch (Exception e) {
            System.out.println("There is error... " + e.getMessage());
        }
    }

    // add task dao
    public Task addTask(Task task) {

        String query = "insert into todos (id, title, status) values (?, ?, ?)";
        PreparedStatement ps;
        try {
            ps = con.prepareStatement(query);
            ps.setInt(1, task.id);
            ps.setString(2, task.title);

            TaskStatus currentStatus = TaskStatus.NOT_COMPLETED;
            ps.setString(3, currentStatus.name());
            int count = ps.executeUpdate();
            System.out.println(count + " task added successfully");
            // con.close();
            // ps.close();

        } catch (SQLException e) {
            System.out.println("SQL Error occur... " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Error occur... " + e.getMessage());
        }
        return task;

    }

    // view Tasks

    public Task viewTask(Task task) {

        String query = "select * from todos";
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                String taskList = "TaskID: " + rs.getString(1) + " Task Title: " + rs.getString(2) + " Task Status: "
                        + rs.getString(3);
                System.out.println(taskList);
            }

        } catch (Exception e) {
            System.out.println("Something went wrong. " + e.getMessage());
        }
        return task;

    }

    // change task status
    // public Task changeStatus(Task task) {
    // String query = "update todos set status = ? where id = ?";
    // PreparedStatement ps;

    // try {
    // ps = con.prepareStatement(query);

    // if (task.status == TaskStatus.COMPLETED) {
    // task.status = TaskStatus.NOT_COMPLETED;
    // } else if (task.status == TaskStatus.NOT_COMPLETED) {
    // task.status = TaskStatus.COMPLETED;
    // }
    // ps.setString(1, task.status.name());
    // ps.setInt(2, task.id);
    // int count = ps.executeUpdate();
    // if (count == 0) {
    // System.out.println("Task ID you entered does not exist...");
    // } else
    // System.out.println(count + " task status updated successfully.");

    // } catch (Exception e) {
    // System.out.println("Error occur while changing task status " +
    // e.getMessage());
    // }

    // return task;

    // }
    public Task changeStatus(Task task) {
        PreparedStatement selectPs;
        PreparedStatement updatePs;

        String selectQuery = "SELECT status FROM todos WHERE id = ?";
        String updateQuery = "UPDATE todos SET status = ? WHERE id = ?";

        try {
            selectPs = con.prepareStatement(selectQuery);
            updatePs = con.prepareStatement(updateQuery);
            selectPs.setInt(1, task.id);

            ResultSet rs = selectPs.executeQuery();

            if (!rs.next()) {
                System.out.println("Task ID you entered does not exist...");
                return task;
            }

            String currentStatus = rs.getString("status");

            TaskStatus newStatus;

            if (TaskStatus.COMPLETED.name().equals(currentStatus)) {
                newStatus = TaskStatus.NOT_COMPLETED;
            } else {
                newStatus = TaskStatus.COMPLETED;
            }
            updatePs.setString(1, newStatus.name());
            updatePs.setInt(2, task.id);

            int count = updatePs.executeUpdate();

            if (count > 0) {
                task.status = newStatus;
                System.out.println("Task status updated successfully to " + newStatus);
            }

        } catch (Exception e) {
            System.out.println("Error occurred while changing task status: " + e.getMessage());
        }

        return task;
    }

    // delete task
    public Task deleteTask(Task task) {
        String query = "delete from todos where id = ?";
        PreparedStatement ps;
        try {
            ps = con.prepareStatement(query);
            ps.setInt(1, task.id);
            int count = ps.executeUpdate();
            if (count == 0) {
                System.out.println("Task ID you entered does not exist...");
            } else
                System.out.println(count + " task deleted successfully");

        } catch (Exception e) {
            System.out.println("Error occur while deleting task..." + e.getMessage());
        }
        return task;
    }

    // delete all task
    public Task deleteAllTask(Task task) {
        String query = "delete from todos";
        PreparedStatement ps;
        try {
            ps = con.prepareStatement(query);
            int count = ps.executeUpdate();
            System.out.println(count + " tasks deleted successfully...");

        } catch (Exception e) {
            System.out.println("Error occur while deleting all the tasks..." + e.getMessage());
        }
        return task;
    }
}