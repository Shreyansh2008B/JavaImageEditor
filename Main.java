
import java.util.*;

import java.awt.image.BufferedImage;
import java.io.File;


import javax.imageio.IIOException;
import javax.imageio.ImageIO;

public class Main {

  
  

  public static void main(String[] args) throws Exception {

    
    StringBuilder Menu = new StringBuilder();
    Menu.append("1. Grayscale\n2. Rotate 90 ClockWise\n3. Rotate 90 AntiClockWise\n4. Roatate 180\n5. Adjust Brightness\n6. FlipX\n7. FlipY\n8. Blur\n9. InvertColor\n10. Info\n11. RedFilter\n12.WarmFilter\n13. CoolFilter\n14. Exit ");
    // Info(image);
    Scanner sc = new Scanner(System.in);
    System.out.println("---------Java Image Editor---------");
    int input =-1;
    while (input !=14)
    {
        try {
        System.out.print("Enter File/Image name :");
        String name =sc.next();
        File path = new File("Images/"+name);
       
        String savename ="";
        BufferedImage image = ImageIO.read(path);
        System.out.println(Menu.toString());
        System.out.print("Enter : ");
        input = sc.nextInt();
        if(input !=14 && input !=10){
          System.out.print("Save Image as: ");
          savename =sc.next();
        }

      switch (input) {
        case 1:
            ImageEditor.GrayScale(image,savename);
          break;
        case 2:
          ImageEditor.Rotate90Cw(image,savename);
          break;
        case 3:
          ImageEditor.Rotate90awc(image,savename);
          break;
        case 4:
          ImageEditor.Rotate180(image,savename);
          break;
        case 5:
          ImageEditor.AdjustBrightness(image,savename);
          break;
        case 6:
          ImageEditor.FlipX(image,savename);
          break;
        case 7:
          ImageEditor.FlipY(image,savename);
          break;
        case 8:
          ImageEditor.Blur(image,savename);
          break;
        case 9:  
        ImageEditor.InvertColor(image,savename);
        break;
        
        case 10:
          ImageEditor.Info(image);
          break;
        case 11:
          ImageEditor.RedFilter(image,savename);
          break;
        case 12:
          ImageEditor.WarmFilter(image,savename);
          break;
        case 13:
          ImageEditor.CoolFilter(image,savename);
          break;
        case 14:
          input =14;
           break;
        default:
          System.out.println("Enter A Valid Number !!");
         
          break;
      }
      
      } catch (IIOException e) {
                System.out.println("Invalid characters in file name ");
      }catch(Exception e){System.out.println("Something went Wrong try again");}
      
      

    }
    System.out.println("---------Programe Ended---------");
    
    sc.close();
  }
}
