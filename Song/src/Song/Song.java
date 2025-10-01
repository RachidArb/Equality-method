package Song;

public class Song {

	private String artist;
	private String name;
	private int durationInSeconds;

	public Song(String artist, String name, int durationInSeconds) {
		this.artist = artist;
		this.name = name;
		this.durationInSeconds = durationInSeconds;
	}

	public boolean equals(Object compared) {
		if (this == compared) {
			return true;
		}
		if (!(compared instanceof Song)) {
			return false;
		}

		Song Comparedsong = (Song) compared;
		if (this.artist.equals(Comparedsong.artist) && this.name.equals(Comparedsong.name)
				&& this.durationInSeconds == Comparedsong.durationInSeconds) {
			return true;
		}
		return false;
	}
}
