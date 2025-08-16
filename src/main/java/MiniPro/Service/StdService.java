package MiniPro.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import MiniPro.Entity.stdEntity;
import MiniPro.binding.SearchCriteria;
import jakarta.servlet.http.HttpServletResponse;

@Service
public interface StdService {
	public List<String> getPlanNames();

	public List<String> getPlanStatus();

	public List<stdEntity> getEntityInfo(SearchCriteria criteria);

	public void generateExcel(HttpServletResponse response);

	public void generatePdf(HttpServletResponse response);

	
	
	
	
}
