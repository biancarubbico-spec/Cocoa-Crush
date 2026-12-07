public class Player {
	private int score;
	private int lives;

	public Player() {
		score = 0;
		lives = 5;
	}

	public int getScore() {
		return score;
	}

	public int getLives() {
		return lives;
	}

	public void addPoints (int points) {
		score += points;
	}

	public void loseLife() {
		if(lives > 0) {
			lives -= 1;
		}
	}

}