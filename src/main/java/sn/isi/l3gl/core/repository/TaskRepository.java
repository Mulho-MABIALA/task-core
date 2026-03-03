package sn.isi.l3gl.core.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import sn.isi.l3gl.core.entity.Task;
import sn.isi.l3gl.core.entity.TaskStatus;

public interface TaskRepository extends JpaRepository<Task, Long> {

        List<Task> findByStatus(TaskStatus status);

}