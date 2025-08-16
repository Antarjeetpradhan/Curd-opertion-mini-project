package MiniPro.Runner;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import MiniPro.Entity.stdEntity;
import MiniPro.Repo.StdRepo;

@Component
public class DataLodder implements ApplicationRunner {

    @Autowired
    private StdRepo stdRepo;

    @Override
    public void run(ApplicationArguments args) throws Exception {
stdRepo.deleteAll();
        stdEntity p1 = new stdEntity(
                "antu",
                "ap@gmail.com",
                123,
                "Male",
                3432,
                "Cash Plan",
                "Approved",
                LocalDate.now(),
                LocalDate.now().plusMonths(6),
                LocalDate.now(),
                LocalDate.now()
        );

        stdEntity p2 = new stdEntity(
                "bikash",
                "bk@gmail.com",
                456,
                "Male",
                9876,
                "Loan Plan",
                "Pending",
                LocalDate.now(),
                LocalDate.now().plusMonths(3),
                null,
                null
        );

        List<stdEntity> records = Arrays.asList(p1, p2); // ✅ Correct type
        stdRepo.saveAll(records); // ✅ Save multiple records
    }
}
