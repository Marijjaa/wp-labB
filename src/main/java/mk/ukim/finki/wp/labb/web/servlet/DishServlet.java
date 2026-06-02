package mk.ukim.finki.wp.labb.web.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import mk.ukim.finki.wp.labb.model.Chef;
import mk.ukim.finki.wp.labb.model.Dish;
import mk.ukim.finki.wp.labb.service.ChefService;
import mk.ukim.finki.wp.labb.service.DishService;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.web.IWebExchange;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.io.IOException;
import java.util.List;

@RequiredArgsConstructor
@WebServlet(name = "DishServlet", urlPatterns = "/servlet/dish")
public class DishServlet extends HttpServlet {
    private final SpringTemplateEngine springTemplateEngine;
    private final ChefService chefService;
    private final DishService dishService;


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        IWebExchange webExchange = JakartaServletWebApplication
                .buildApplication(getServletContext())
                .buildExchange(req, resp);

        WebContext context = new WebContext(webExchange);

        Long chefId = Long.valueOf(req.getParameter("chefId"));
        //vrati gi site jadenja i detali za gotvacot
        //zemi go cel objekt

        List<Dish> dishes = dishService.listDishes(null);
        Chef chef = chefService.findById(chefId);

        context.setVariable("dishes", dishes);
        context.setVariable("chef", chef);

        resp.setContentType("text/html;charset=UTF-8");
        springTemplateEngine.process("dishesList.html", context, resp.getWriter());
    }

}
