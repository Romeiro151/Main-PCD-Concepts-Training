package ProducerConsumer.CardGame;

import java.util.concurrent.ThreadLocalRandom;

public class Card {
    private static final String[] VALUES = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King"};
    private static final String[] SYMBOLS = {"\u2660", "\u2665", "\u2666", "\u2663"};

    private final String value;
    private final String symbol;

    public Card(String value, String symbol){
        this.symbol = symbol;
        this.value = value;
    }

    public static Card getRandom(){
        ThreadLocalRandom random = ThreadLocalRandom.current();
        String value = VALUES[random.nextInt(VALUES.length)];
        String symbol = SYMBOLS[random.nextInt(SYMBOLS.length)];
        return new Card(value, symbol);
    }

    public String getSymbol(){
        return symbol;
    }

    public String getValue(){
        return value;
    }

    @Override
    public String toString() { return "[ " + value + " " + symbol + " ]"; }
}
