import java.util.*;

class Card implements Comparable<Card> {
    String symbol;
    int number;

    public Card(String symbol, int number) {
        this.symbol = symbol;
        this.number = number;
    }

    @Override
    public int compareTo(Card other) {
        return this.symbol.compareTo(other.symbol);
    }

    @Override
    public String toString() {
        return symbol + " " + number;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<String> uniqueSymbols = new HashSet<>();
        Set<Card> distinctCards = new TreeSet<>();
        
        int totalCardsInput = 0;

        while (uniqueSymbols.size() < 4) {
            System.out.println("Enter a card :");
            String symbol = sc.next();
            int number = sc.nextInt();
            totalCardsInput++;

            if (!uniqueSymbols.contains(symbol)) {
                uniqueSymbols.add(symbol);
                distinctCards.add(new Card(symbol, number));
            }
        }

        System.out.println("Four symbols gathered in " + totalCardsInput + " cards.");
        System.out.println("Cards in Set are :");
        for (Card c : distinctCards) {
            System.out.println(c);
        }
                
        sc.close();
    }
}