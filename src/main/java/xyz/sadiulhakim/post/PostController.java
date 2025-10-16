package xyz.sadiulhakim.post;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService service;

    @GetMapping("/all")
    public String homePage(Model model) {
        List<Post> postList = service.findAll();
        model.addAttribute("posts", postList);
        model.addAttribute("post", new Post());
        return "index";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Post post, RedirectAttributes model) {
        service.save(post);
        List<Post> postList = service.findAll();
        model.addFlashAttribute("posts", postList);
        return "redirect:/posts/all";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable long id, RedirectAttributes model) {
        service.delete(id);
        List<Post> postList = service.findAll();
        model.addFlashAttribute("posts", postList);
        return "redirect:/posts/all";
    }
}
