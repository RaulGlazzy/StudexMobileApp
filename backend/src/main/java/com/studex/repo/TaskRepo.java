package com.studex.repo; import com.studex.model.TaskItem; import org.springframework.data.jpa.repository.JpaRepository; public interface TaskRepo extends JpaRepository<TaskItem,Long>{}
