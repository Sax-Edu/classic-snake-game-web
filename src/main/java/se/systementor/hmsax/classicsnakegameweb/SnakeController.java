package se.systementor.hmsax.classicsnakegameweb;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Controller
public class SnakeController {

    private final List<ScoreEntry> highScores = new CopyOnWriteArrayList<>(List.of(
            new ScoreEntry("SNAKE_MASTER", 120),
            new ScoreEntry("JAVA_DEV", 80),
            new ScoreEntry("SPRING_BOT", 50)
    ));

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("scores", getTopScores());
        return "index";
    }

    @PostMapping("/api/scores")
    @ResponseBody
    public List<ScoreEntry> addScore(@RequestBody ScoreEntry newScore) {
        if (newScore.playerName() != null && !newScore.playerName().isBlank() && newScore.score() > 0) {
            String cleanName = newScore.playerName().trim().toUpperCase();
            if (cleanName.length() > 12) {
                cleanName = cleanName.substring(0, 12);
            }
            highScores.add(new ScoreEntry(cleanName, newScore.score()));
        }
        return getTopScores();
    }


    private List<ScoreEntry> getTopScores() {
        return highScores.stream()
                .sorted(Comparator.comparingInt(ScoreEntry::score).reversed())
                .limit(10)
                .toList();
    }
}