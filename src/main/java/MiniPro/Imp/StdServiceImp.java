package MiniPro.Imp;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import MiniPro.Entity.stdEntity;
import MiniPro.Repo.StdRepo;
import MiniPro.Service.StdService;
import MiniPro.binding.SearchCriteria;
import jakarta.servlet.http.HttpServletResponse;
@Service
public class StdServiceImp implements StdService {
@Autowired
	private StdRepo repo;
	@Override
	public List<String> getPlanNames() {
		
		repo.getPlanNames();
		return null;
	}

	@Override
	public List<String> getPlanStatus() {
	repo.getPlanStatus();
		return null;
	}

	@Override
	public List<stdEntity> getEntityInfo(SearchCriteria criteria) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void generateExcel(HttpServletResponse response) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void generatePdf(HttpServletResponse response) {
		// TODO Auto-generated method stub
		
	}

}
