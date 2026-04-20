package J061.model;

public class Word {
    String english, korean;
    int level;

    public Word(String english, String korean, int level) {
        this.english = english;
        this.korean = korean;
        this.level = level;
    }

    public String getEnglish() {
        return english;
    }

    public String getKorean() {
        return korean;
    }
    public int getLevel() {
        return level;
    }
    public void setEnglish(String english) {
        this.english = english;
    }

    public void setKorean(String korean) {
        this.korean = korean;
    }

    public void setLevel(int level) {
        this.level = level;
    }
    public String toString() {
        return String.format("Level %d : %s  %s", level, english, korean);
    }


}
