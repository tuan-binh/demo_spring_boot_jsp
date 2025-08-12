package ra.demo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @PersistenceContext
    private EntityManager em;

    @GetMapping
    public String index(Model model) {
        model.addAttribute("title", "World!");
        return "home";
    }

}


