# Playlist

## 1. What it does

This Java program stores artists, songs and playlists. Each song tracks its plays and likes. A playlist keeps songs in order, and the same song can appear in different playlists. The class diagram is in [docs/classes.png](docs/classes.png).

## 2. How to run

Use Java 17 or newer from the project folder.

```sh
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

The images below show the captured console output from the two runs.

![Main output](docs/screenshots/Main.png)

![Passing tests](docs/screenshots/LabTests.png)

## 3. Design and testing

`getArtist()` returns the artist reference because the artist's fields are fixed at construction. `getSongs()` returns a new array so changing a position in the returned array cannot change the playlist. The song objects inside the copy are still shared.

The link between `Playlist` and `Song` is aggregation because a song can exist independently and can be shared by several playlists. Each song has one artist.

During test review, the duplicate-song check was placed after the playlist had become full. That could make the check pass for the wrong reason. Moving it immediately after the first addition tests the duplicate rule while space is still available.
