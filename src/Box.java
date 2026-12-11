public class Box<a, b, c> {

    private a first;
    private b second;
    private c third;

    public Box(a first, b second, c third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }

    public a getFirst() {
        return first;
    }

    public b getSecond() {
        return second;
    }

    public c getThird() {
        return third;
    }
}