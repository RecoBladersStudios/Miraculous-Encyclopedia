// Standalone C++ catalogue example. Not linked to the website.
#include <filesystem>
#include <iostream>
#include <string>
#include <vector>

std::string episode_name(int season, int episode) {
    return "S" + std::to_string(season) + "E" + std::to_string(episode) + ".mp4";
}

std::vector<std::string> missing_episodes(const std::filesystem::path& folder,
                                         int season, int total) {
    std::vector<std::string> missing;
    for (int number = 1; number <= total; ++number) {
        const auto name = episode_name(season, number);
        if (!std::filesystem::exists(folder / name)) missing.push_back(name);
    }
    return missing;
}

int main() {
    for (const auto& name : missing_episodes("EPISODES", 6, 26)) {
        std::cout << name << '\n';
    }
    return 0;
}
