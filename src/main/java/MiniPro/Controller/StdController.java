package MiniPro.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import MiniPro.Service.StdService;
import MiniPro.binding.SearchCriteria;

@Controller
public class StdController {

    @Autowired
    private StdService stdService;

   
    @GetMapping("/")
    public String saveData(Model model) {

        List<String> planName = stdService.getPlanNames();
        List<String> planStatus = stdService.getPlanStatus();

        model.addAttribute("planNames", planName);
        model.addAttribute("planstatus", planStatus);
        model.addAttribute("search", new SearchCriteria());

        return "index";
    }
    @PostMapping("/filter-data")
    public String handleSearch( @ModelAttribute("search") SearchCriteria criteria) {
    	System.out.println(criteria);
    	return "index";
    }

}
