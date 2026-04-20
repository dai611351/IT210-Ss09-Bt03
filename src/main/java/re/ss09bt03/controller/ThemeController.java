package re.ss09bt03.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.HtmlUtils;
import org.springframework.web.servlet.ModelAndView;

@RestController
public class ThemeController {

    @PostMapping("/change-theme")
    public ResponseEntity<String> changeTheme(@RequestParam String theme,
                                              HttpServletResponse response) {
        Cookie cookie = new Cookie("theme", theme);
        cookie.setMaxAge(30 * 24 * 60 * 60);
        cookie.setHttpOnly(true);
        cookie.setSecure(true);
        cookie.setPath("/");

        response.addCookie(cookie);

        return ResponseEntity.ok("Theme updated to " + theme);
    }

    @GetMapping("/")
    public ModelAndView home(@CookieValue(value = "theme", defaultValue = "light") String theme) {
        ModelAndView mv = new ModelAndView("index");
        mv.addObject("theme", HtmlUtils.htmlEscape(theme));
        return mv;
    }
}