package MiniPro.Repo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import MiniPro.Entity.stdEntity;

public interface StdRepo extends JpaRepository<stdEntity, Integer> {

    @Query("SELECT DISTINCT s.planStatus FROM stdEntity s")
    List<String> getPlanStatus();

    @Query("SELECT DISTINCT s.planName FROM stdEntity s")
    List<String> getPlanNames();
}
