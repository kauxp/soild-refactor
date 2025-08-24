public class Rectangle implements IShape, Resizable {
    protected int w, h;

    @Override
    public void setWidth(int w) {
        this.w = w;
    }

    @Override
    public void setHeight(int h) {
        this.h = h;
    }

    @Override
    public int calculateArea() {
        return w * h;
    }
}