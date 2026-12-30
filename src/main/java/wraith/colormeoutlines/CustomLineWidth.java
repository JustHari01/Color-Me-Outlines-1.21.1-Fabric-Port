package wraith.colormeoutlines;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderPhase;

import java.util.OptionalDouble;

@Environment(EnvType.CLIENT)
public class CustomLineWidth extends RenderPhase.LineWidth {

    public CustomLineWidth() {
        super(OptionalDouble.empty());
    }

    public static float pixels(IColorMeOutlinesConfig settings) {
        return settings.getWidth() * 0.5F;
    }

    @Override
    public void startDrawing() {
        super.startDrawing();
        RenderSystem.lineWidth(pixels(ColorMeOutlinesClient.getConfig()));
    }

    @Override
    public void endDrawing() {
        super.endDrawing();
        RenderSystem.lineWidth(1.0F);
    }
}
