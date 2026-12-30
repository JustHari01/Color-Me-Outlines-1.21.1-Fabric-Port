package wraith.colormeoutlines;

import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.shape.*;
import java.lang.reflect.*;

public class Check implements net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint {
 public void onPreLaunch(){
  try {
   net.minecraft.SharedConstants.createGameVersion();
   net.minecraft.Bootstrap.initialize();
   var draw=WorldRenderer.class.getDeclaredMethod("drawCuboidShapeOutline",MatrixStack.class,VertexConsumer.class,VoxelShape.class,double.class,double.class,double.class,float.class,float.class,float.class,float.class);
   draw.setAccessible(true);
   if(CustomRenderLayer.OUTLINE.getVertexFormat()!=VertexFormats.LINES)throw new AssertionError("layer");
   var c=ModConfig.getInstance();
   c.read("{\"red\":999,\"blue\":-4,\"width\":23}");
   if(c.getRed()!=255 || c.getBlue()!=0 || c.getWidth()!=20)throw new AssertionError();
   int[] count={0};
   int[] expected=new int[4];
   var vc=(VertexConsumer)Proxy.newProxyInstance(getClass().getClassLoader(),new Class[]{VertexConsumer.class},(obj,method,args)->{
    if(method.isDefault())return InvocationHandler.invokeDefault(obj,method,args);
    if(method.getName().equals("color")){
     for(int i=0;i<4;i++)if(!args[i].equals(expected[i]))throw new AssertionError(java.util.Arrays.toString(args));
     count[0]++;
    }
    return obj;
   });
   for(int i=0;i<256;i++){
    expected[0]=i;expected[1]=255-i;expected[2]=i/2;expected[3]=i;
    c.read("{\"red\":"+i+",\"green\":"+(255-i)+",\"blue\":"+i/2+",\"alpha\":"+i+",\"width\":"+(i%20+1)+"}");
    if(CustomLineWidth.pixels(c)!=(i%20+1)*0.5f)throw new AssertionError("width");
    float[] a=new float[10];
    OutlineStyle.apply(c,(index,value)->a[index]=value);
    draw.invoke(null,new MatrixStack(),vc,VoxelShapes.fullCube(),0d,0d,0d,a[6],a[7],a[8],a[9]);
   }
   if(count[0]!=256*24)throw new AssertionError(count[0]);
   System.out.println("PASS outline RGBA vertices="+count[0]+" width levels=20");
   Runtime.getRuntime().halt(0);
  }catch(Throwable t){t.printStackTrace();Runtime.getRuntime().halt(3);}
 }
}

