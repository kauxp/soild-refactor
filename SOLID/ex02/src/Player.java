public class Player {
    private Frame last;
    private DrawUI ui;
    private Cache cache;
    Player(DrawUI ui, Cache cache) {
        this.ui = ui;
        this.cache = cache;
    }
    void play(byte[] fileBytes){
        // decode
        Frame f = new Frame(fileBytes); // pretend decoding
        last = f;
        // draw UI
        ui.draw(fileBytes);
        
        // cache
        cache.store(last);System.out.println("Cached last frame? " + (last!=null));
    }
}