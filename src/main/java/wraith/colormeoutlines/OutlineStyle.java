package wraith.colormeoutlines;

public final class OutlineStyle {
    public static void apply(IColorMeOutlinesConfig config, java.util.function.BiConsumer<Integer,Float> set) {
        set.accept(6, config.getRed() / 255F);
        set.accept(7, config.getGreen() / 255F);
        set.accept(8, config.getBlue() / 255F);
        set.accept(9, config.getAlpha() / 255F);
    }
}
