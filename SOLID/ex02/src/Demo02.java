public class Demo02 {
    public static void main(String[] args) {
        byte [] bytes = new byte[]{1, 2, 3, 4};
        DrawUI drawUI = new DrawUI();
        Cache cache = new Cache();
        Player player = new Player(drawUI, cache);
        player.play(bytes);
    }
}
