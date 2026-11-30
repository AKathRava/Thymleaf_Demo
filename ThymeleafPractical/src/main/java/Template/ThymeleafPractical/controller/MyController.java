package Template.ThymeleafPractical.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Controller
public class MyController {

    //http://localhost:8080/about

    @RequestMapping(value = "/about",method = RequestMethod.GET)
    public String about(Model model) {
        System.out.println("Inside about handler ...");

        //TemplateInputException: Error resolving template [about], template might not exist or might not be accessible by any of the configured Template Resolvers
        //we have to create the template in template folder

        //putting data in model
        model.addAttribute("name", "Athrava Katkar");

        model.addAttribute("currentDate", new Date().toString());


        return "about";
        //about.html

    }

    @GetMapping("/example-loop")
    public String iterateHandler(Model m)
    {
        //send

        //create a list , set collection

        List<String> names = List.of("Ram","Shyam","Athrava","jayRam");

        m.addAttribute("names",names);



        return "iterate";
        //iterate.html
    }

    //handler for conditional statements
    @GetMapping("/condition")
    public String conditionHandler(Model m)
    {
        System.out.println("Inside condition handler ...");

        m.addAttribute("isActive",false);

        m.addAttribute("gender","M");

        List<Integer> list = List.of(1,2,3,4,5);

        m.addAttribute("mylist",list);

        return "condition";
    }

    @GetMapping("/service")
    public String servicesHandler(Model m)
    {

        m.addAttribute("title","Atharva");
        m.addAttribute("subtitle", LocalDateTime.now().toString());
       return "service";
    }

    @GetMapping("/aboutnew")
    public String About(Model m)
    {
        return "aboutnew";
    }
}
