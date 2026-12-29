<?php
// Standalone PHP catalogue example. Not linked to the website.
declare(strict_types=1);
function episodeFilename(int $season,int $episode): string {
 if($season<1||$episode<1) throw new InvalidArgumentException('Positive values required');
 return sprintf('S%dE%d.mp4',$season,$episode);
}
function missingEpisodes(string $directory,int $season,int $total): array {
 $missing=[];
 for($i=1;$i<=$total;$i++) {
  $name=episodeFilename($season,$i);
  if(!is_file(rtrim($directory,DIRECTORY_SEPARATOR).DIRECTORY_SEPARATOR.$name)) $missing[]=$name;
 }
 return $missing;
}
foreach(missingEpisodes('EPISODES',6,26) as $name) echo $name.PHP_EOL;
