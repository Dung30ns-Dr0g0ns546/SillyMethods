package SillyMethodsPackage;

public class SillyMethods {
    public boolean didGuess42(int numberGuessed) {
        return numberGuessed == 42;
    }

    public String countTo(int numberToCount) {
        String currentNumbersCounted = "0";
        for (int numberToAdd = 1; numberToAdd <= numberToCount; numberToAdd++) {
            currentNumbersCounted = String.format("%s %s",currentNumbersCounted,numberToAdd);
        }
        return currentNumbersCounted;
    }
}
