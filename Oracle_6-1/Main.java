import java.util.Scanner;
import java.util.Random;

// CLASS CARD
class Card {
    String suit, name;
    int points;

    Card(int n1, int n2) {
        suit = getSuit(n1);
        name = getName(n2);
        points = getPoints(name);
    }

    public String getName(int n) {
        switch (n) {
            case 1: return "Ace";
            case 2: return "2";
            case 3: return "3";
            case 4: return "4";
            case 5: return "5";
            case 6: return "6";
            case 7: return "7";
            case 8: return "8";
            case 9: return "9";
            case 10: return "10";
            case 11: return "Jack";
            case 12: return "Queen";
            case 13: return "King";
            default: return "Unknown";
        }
    }

    public int getPoints(String name) {
        if (name.equals("Ace")) {
            return 11;
        } else if (name.equals("Jack") ||
                   name.equals("Queen") ||
                   name.equals("King")) {
            return 10;
        } else {
            return Integer.parseInt(name);
        }
    }

    public String getSuit(int n) {
        switch (n) {
            case 1: return "Hearts";
            case 2: return "Diamonds";
            case 3: return "Clubs";
            case 4: return "Spades";
            default: return "Unknown";
        }
    }

    public String toString() {
        return "The " + name + " of " + suit;
    }
}

// CLASS DECK
class Deck {
    Card[] cardArray = new Card[52];
    int nextCard = 0;

    Deck() {
        int cardCount = 0;

        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 13; j++) {
                cardArray[cardCount] = new Card(i, j);
                cardCount++;
            }
        }
    }

    // Mengacak kartu
    public void shuffle() {
        Random random = new Random();

        for (int i = cardArray.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);

            Card temp = cardArray[i];
            cardArray[i] = cardArray[j];
            cardArray[j] = temp;
        }

        nextCard = 0;
    }

    // Mengambil kartu
    public Card dealCard() {
        if (nextCard < cardArray.length) {
            return cardArray[nextCard++];
        }
        return null;
    }

    public void print() {
        for (Card card : cardArray) {
            System.out.println(card);
        }
    }
}

// CLASS HAND
class Hand {
    Card[] cards = new Card[5];
    int cardCount = 0;

    public boolean addCard(Card card) {
        if (cardCount < 5 && card != null) {
            cards[cardCount] = card;
            cardCount++;
            return true;
        }
        return false;
    }

    // Menghitung poin
    public int getPoints() {
        int total = 0;
        int aceCount = 0;

        for (int i = 0; i < cardCount; i++) {
            total += cards[i].points;

            if (cards[i].name.equals("Ace")) {
                aceCount++;
            }
        }

        // Ace berubah dari 11 menjadi 1
        while (total > 21 && aceCount > 0) {
            total -= 10;
            aceCount--;
        }

        return total;
    }

    public void printHand() {
        for (int i = 0; i < cardCount; i++) {
            System.out.println(cards[i]);
        }

        System.out.println("Total poin: " + getPoints());
    }

    public int getCardCount() {
        return cardCount;
    }
}

// CLASS MAIN
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Deck d = new Deck();
        d.shuffle();

        System.out.println("===== PERMAINAN BLACKJACK =====");

        // Membuat pemain dan dealer
        Hand player = new Hand();
        Hand dealer = new Hand();

        // Membagikan 2 kartu kepada pemain
        player.addCard(d.dealCard());
        player.addCard(d.dealCard());

        // Membagikan 2 kartu kepada dealer
        dealer.addCard(d.dealCard());
        dealer.addCard(d.dealCard());

        System.out.println("\nKartu Anda:");
        player.printHand();

        // Giliran pemain
        while (player.getPoints() < 21 &&
               player.getCardCount() < 5) {

            System.out.print("\nIngin mengambil kartu lagi? (y/n): ");
            String pilihan = input.next();

            if (pilihan.equalsIgnoreCase("y")) {
                player.addCard(d.dealCard());

                System.out.println("\nKartu Anda sekarang:");
                player.printHand();

            } else if (pilihan.equalsIgnoreCase("n")) {
                break;
            } else {
                System.out.println("Pilihan tidak valid!");
            }
        }

        // Giliran dealer
        System.out.println("\n===== GILIRAN DEALER =====");

        System.out.println("Kartu Dealer:");
        dealer.printHand();

        while (dealer.getPoints() < 16 &&
               dealer.getCardCount() < 5) {

            System.out.println("\nDealer mengambil kartu...");
            dealer.addCard(d.dealCard());
            dealer.printHand();
        }

        // Menentukan pemenang
        int playerPoints = player.getPoints();
        int dealerPoints = dealer.getPoints();

        System.out.println("\n===== HASIL PERMAINAN =====");
        System.out.println("Poin Anda   : " + playerPoints);
        System.out.println("Poin Dealer : " + dealerPoints);

        if (playerPoints > 21) {
            System.out.println("Anda kalah!");

        } else if (dealerPoints > 21) {
            System.out.println("Selamat! Anda menang.");

        } else if (playerPoints > dealerPoints) {
            System.out.println("Selamat! Anda menang.");

        } else if (playerPoints < dealerPoints) {
            System.out.println("Anda kalah! Dealer menang.");

        } else {
            System.out.println("Permainan seri!");
        }

        input.close();
    }
}