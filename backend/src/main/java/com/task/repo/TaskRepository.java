
package com.task.repo;
import org.springframework.data.jpa.repository.*;
import com.task.model.Task;
public interface TaskRepository extends JpaRepository<Task,Integer>,JpaSpecificationExecutor<Task>{}
