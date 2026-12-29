// Standalone Java example. This file is not used by the website.
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class EpisodeFile {
    private final int season;
    private final int episode;

    public EpisodeFile(int season, int episode) {
        if (season < 1 || episode < 1) {
            throw new IllegalArgumentException("Season and episode must be positive.");
        }
        this.season = season;
        this.episode = episode;
    }

    public String filename() {
        return "S" + season + "E" + episode + ".mp4";
    }

    public boolean existsIn(Path directory) {
        return Files.isRegularFile(directory.resolve(filename()));
    }

    public static List<String> findMissing(Path directory, int season, int count) {
        List<String> missing = new ArrayList<>();
        for (int number = 1; number <= count; number++) {
            EpisodeFile item = new EpisodeFile(season, number);
            if (!item.existsIn(directory)) missing.add(item.filename());
        }
        return missing;
    }

    public static void main(String[] args) {
        Path folder = Path.of("EPISODES");
        findMissing(folder, 6, 26).forEach(System.out::println);
    }
}
