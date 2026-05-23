public class Task {

    int id = (int) (Math.random() * 8889) + 1111;
    String title;
    TaskStatus status = TaskStatus.NOT_COMPLETED;

    @Override
    public String toString() {
        return "Task [id=" + id + ", title=" + title + ", status=" + status + "]";
    }

}
