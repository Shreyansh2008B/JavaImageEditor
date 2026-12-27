import java.awt.Color;
import java.awt.image.BufferedImage;

import java.io.File;
import java.util.Scanner;

import javax.imageio.ImageIO;

public class ImageEditor {

  
    private static BufferedImage Transpose(BufferedImage image) throws Exception {
        int height = image.getHeight();
        int width = image.getWidth();
        BufferedImage reversed = new BufferedImage(height, width, BufferedImage.TYPE_INT_RGB);

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                reversed.setRGB(i, j, image.getRGB(j, i));
            }
        }
        return reversed;
    }

    private static BufferedImage RowSwapper(BufferedImage transpose) {
        int height = transpose.getHeight();
        int width = transpose.getWidth();

        for (int i = 0; i < height; i++) {
            int left = 0;
            int right = width - 1;
            while (left < right) {

                int pixel1 = transpose.getRGB(left, i);
                int pixel2 = transpose.getRGB(right, i);

                transpose.setRGB(left, i, pixel2);
                transpose.setRGB(right, i, pixel1);

                left++;
                right--;
            }
        }
        return transpose;
    }

    private static BufferedImage ColSwapper(BufferedImage transpose) {
        int height = transpose.getHeight();
        int width = transpose.getWidth();

        int left = 0;
        int right = height - 1;

        while (left < right) {

            for (int i = 0; i < width; i++) {
                int pixel1 = transpose.getRGB(i, left);
                int pixel2 = transpose.getRGB(i, right);

                transpose.setRGB(i, left, pixel2);
                transpose.setRGB(i, right, pixel1);
            }
            left++;
            right--;
        }
        return transpose;
    }

    private  static  final String PATH ="Images/";    
    private static Scanner sc = new Scanner(System.in);

    public static void Info(BufferedImage image) throws Exception {

        int width = image.getWidth();
        int height = image.getHeight();
        long totalpixels = width * height;
        System.out.println(String.format("Height : %d \nWidth : %d \nTotalPixels : %d", height, width, totalpixels));
    }

    public static void GrayScale(BufferedImage image,String savename) throws Exception {
        long height = image.getHeight();
        long width = image.getWidth();
        
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {

                Color pixel = new Color(image.getRGB(j, i));
                int red = pixel.getRed();
                int green = pixel.getGreen();
                int blue = pixel.getBlue();
                int grey = (red + blue + green) / 3;
                pixel = new Color(grey, grey, grey);
                image.setRGB(j, i, pixel.getRGB());

            }
        }
        String name = savename+".jpg";
        ImageIO.write(image, "jpg", new File(PATH+name));
        System.out.println("Image saved as " + name);

    }

    public static void AdjustBrightness(BufferedImage image,String savename) throws Exception {
        long height = image.getHeight();
        long width = image.getWidth();
        System.out.print("Enter  a value to Set Brightness : ");
        int value = sc.nextInt();

        for (int i = 0; i < height; i++) {

            for (int j = 0; j < width; j++) {

                Color pixel = new Color(image.getRGB(j, i));
                int red = Math.min(255, Math.max(0, pixel.getRed() + value));
                int green = Math.min(255, Math.max(0, pixel.getGreen() + value));
                int blue = Math.min(255, Math.max(0, pixel.getBlue() + value));
                pixel = new Color(red, green, blue);
                image.setRGB(j, i, pixel.getRGB());

            }
        }

        String name = savename +"-"+  Math.min(255, Math.max(0, value))  + ".jpg";
        ImageIO.write(image, "jpg", new File(PATH+name));
        System.out.println("Image saved as " + name);
    }

    public static void InvertColor(BufferedImage image,String savename) throws Exception {
        long height = image.getHeight();
        long width = image.getWidth();

        for (int i = 0; i < height; i++) {

            for (int j = 0; j < width; j++) {

                Color pixel = new Color(image.getRGB(j, i));
                int red = 255 - pixel.getRed();
                int green = 255 - pixel.getGreen();
                int blue = 255 - pixel.getBlue();
                pixel = new Color(red, green, blue);
                image.setRGB(j, i, pixel.getRGB());

            }
        }

        String name = savename+".jpg";
        ImageIO.write(image, "jpg", new File(PATH+name));
        System.out.println("Image saved as " + name);
    }

    public static void Rotate90Cw(BufferedImage image,String savename) throws Exception {

        BufferedImage transpose = RowSwapper(Transpose(image));
        String name = savename+".jpg";
        ImageIO.write(transpose, "jpg", new File(PATH+name));
        System.out.println("Image saved as " + name);

    }

    public static void Rotate90awc(BufferedImage image,String savename) throws Exception {
        BufferedImage transpose = Transpose(RowSwapper(image));
        String name = savename+".jpg";
        ImageIO.write(transpose, "jpg", new File(PATH+name));
        System.out.println("Image saved as " + name);
    }

    public static void Rotate180(BufferedImage image,String savename) throws Exception {
        BufferedImage transpose = RowSwapper(ColSwapper(image));
        String name = savename+".jpg";
        ImageIO.write(transpose, "jpg", new File(PATH+name));
        System.out.println("Image saved as " + name);

    }

    
    public static void FlipY(BufferedImage image,String savename) throws Exception {

        int height = image.getHeight();
        int width = image.getWidth();
        int left = 0;
        int right = height - 1;
        while (left < right) {
            for (int i = 0; i < width; i++) {
                
                Color pixColor1 = new Color(image.getRGB(i, left));
                Color pixColor2 = new Color(image.getRGB(i, right));
                image.setRGB(i, left, pixColor2.getRGB());
                image.setRGB(i, right, pixColor1.getRGB());

            }
            left++;
            right--;
        }
        String name = savename+".jpg";
        ImageIO.write(image, "jpg",new File(PATH+name));
        System.out.println("Image saved as " + name);
    }

    public static void FlipX(BufferedImage image,String savename) throws Exception {

        int height = image.getHeight();
        int width = image.getWidth();
        int left = 0;
        int right = width - 1;
        while (left < right) {
            for (int i = 0; i < height; i++) {

                Color pixColor1 = new Color(image.getRGB(left, i));
                Color pixColor2 = new Color(image.getRGB(right, i));
                image.setRGB(left, i, pixColor2.getRGB());
                image.setRGB(right, i, pixColor1.getRGB());

            }
            left++;
            right--;
        }
        String name = savename+".jpg";
        ImageIO.write(image, "jpg",new File(PATH+name));
        System.out.println("Image saved as " + name);
    }

    public static void Blur(BufferedImage image,String savename) throws Exception {

    int height = image.getHeight();
    int width = image.getWidth();
    BufferedImage blurred = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);


    for (int y = 0; y < height; y++) {
        for (int x = 0; x < width; x++) {

            int sumR = 0;
            int sumG = 0;
            int sumB = 0;
            int count = 0;

            
            for (int dy = -1; dy <= 1; dy++) {
                for (int dx = -1; dx <= 1; dx++) {
                    int nx = x + dx;
                    int ny = y + dy;

                    // Stay within image borders
                    if (nx >= 0 && nx < width && ny >= 0 && ny < height) {
                        Color pixColor = new Color(image.getRGB(nx, ny));
                        sumR += pixColor.getRed();
                        sumG += pixColor.getGreen();
                        sumB += pixColor.getBlue();
                        count++;
                    }
                }
            }

            Color avgColor = new Color(sumR / count, sumG / count, sumB / count);
            blurred.setRGB(x, y, avgColor.getRGB());
        }
    }

    String name = savename +".jpg";
    ImageIO.write(blurred, "jpg", new File(PATH+name));
    System.out.println("Image saved as " + name);
    }



    //-----------------Custom Filters -------------------

    public static  void RedFilter(BufferedImage image,String savename) throws Exception
    {
        int height = image.getHeight();
        int width = image.getWidth();

        for(int i=0;i<height;i++)
            {
                for (int j = 0; j < width; j++) {
                    Color pixel =new Color(image.getRGB(j, i));
                    image.setRGB(j,i,new Color(pixel.getRed(),0,0).getRGB()); 
                }
            }
        String name = savename+".jpg";
        ImageIO.write(image, "jpg", new File(PATH+name));
        System.out.println("Image saved as " + name);
    }
    public static  void WarmFilter(BufferedImage image,String savename) throws Exception
    {
        int height = image.getHeight();
        int width = image.getWidth();

        for(int i=0;i<height;i++)
            {
                for (int j = 0; j < width; j++) {
                    Color pixel =new Color(image.getRGB(j, i));
                    int red = Math.min(255,pixel.getRed() +40);
                   
                    int blue =  Math.min(255,pixel.getBlue() +10);
                    int green =  Math.max(0,pixel.getGreen()-20);
                    pixel = new Color(red,blue,green);
                    image.setRGB(j,i,pixel.getRGB());
                }
            }
        String name = savename +".jpg";
        ImageIO.write(image, "jpg", new File(PATH+name));
        System.out.println("Image saved as " + name);
    }

    public static  void CoolFilter(BufferedImage image,String savename) throws Exception
    {
        int height = image.getHeight();
        int width = image.getWidth();

        for(int i=0;i<height;i++)
            {
                for (int j = 0; j < width; j++) {
                    Color pixel =new Color(image.getRGB(j, i));
                    int red = Math.max(0,pixel.getRed() -20);
                   
                    int blue =  Math.min(255,pixel.getBlue() +10);
                    int green =  Math.min(255,pixel.getGreen()+40);
                    pixel = new Color(red,blue,green);
                    image.setRGB(j,i,pixel.getRGB());
                }
            }
        String name = savename +".jpg";
        ImageIO.write(image, "jpg", new File(PATH+name));
        System.out.println("Image saved as " + name);
    }


}