public class Player {
    private final String name;
    private final String position;
    private final int rating;
    private final int price;

    public Player(String name, String position, int rating, int price) {
        this.name = name;
        this.position = position;
        this.rating = rating;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public int getRating() {
        return rating;
    }

    public int getPrice() {
        return price;
    }
}
