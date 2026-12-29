// Standalone C# catalogue example. Not linked to the website.
using System;
using System.IO;
using System.Collections.Generic;
namespace RecoBladers.Archive {
 public static class Program {
  public static string BuildFilename(int season,int episode) {
   if(season<1||episode<1) throw new ArgumentOutOfRangeException();
   return $"S{season}E{episode}.mp4";
  }
  public static IEnumerable<string> FindMissing(string directory,int season,int count) {
   for(int episode=1;episode<=count;episode++) {
    var name=BuildFilename(season,episode);
    if(!File.Exists(Path.Combine(directory,name))) yield return name;
   }
  }
  public static void Main() {
   foreach(var missing in FindMissing("EPISODES",6,26)) Console.WriteLine(missing);
  }
 }
}