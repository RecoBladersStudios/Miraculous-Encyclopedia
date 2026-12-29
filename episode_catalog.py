"""Offline catalogue validator for the Miraculous Encyclopedia project.
This utility is not loaded by the website. It can be run locally by maintainers.
"""
from dataclasses import dataclass
from pathlib import Path
from typing import Iterable

@dataclass(frozen=True)
class Episode:
    season: int
    number: int
    title: str

    @property
    def filename(self) -> str:
        return f"S{self.season}E{self.number}.mp4"

def expected_files(episodes: Iterable[Episode]) -> list[str]:
    return [episode.filename for episode in episodes]

def missing_files(episodes: Iterable[Episode], folder: Path) -> list[str]:
    return [name for name in expected_files(episodes) if not (folder / name).is_file()]

def main() -> None:
    sample = [Episode(6, 1, "The Illustrhater"), Episode(6, 2, "Sublimation")]
    folder = Path("EPISODES")
    missing = missing_files(sample, folder)
    if missing:
        print("Files not present:")
        for filename in missing:
            print(f" - {filename}")
    else:
        print("All sample episode files are present.")

if __name__ == "__main__":
    main()
