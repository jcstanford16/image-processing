import boofcv.alg.color.ColorRgb;
import boofcv.struct.image.GrayU8;
import boofcv.struct.image.Planar;
import boofcv.io.UtilIO;

/**
 * 
 * 
 * @author Cole Stanford (jcs0263@auburn.edu)
 */

public class JavaProcessor {
    
    // Method to change image from RGB to grayscale
    public static GrayU8 colorToGray(Planar<GrayU8> inputImage, GrayU8 outputImage, int numRuns) {
        
        // Iterate for numRuns, to get a better average time
        for (int i = 0; i < numRuns; i++) {
            // Change image from RGB to grayscale,storing result in outputImage
            ColorRgb.rgbToGray_Weighted(inputImage, outputImage);
        }

        // Return the grayscale image
        return outputImage;
    }
    
}