import boofcv.alg.color.ColorRgb;
import boofcv.io.image.ConvertBufferedImage;
import boofcv.io.image.UtilImageIO;
import boofcv.struct.image.GrayU8;
import boofcv.struct.image.ImageType;
import boofcv.struct.image.Planar;
import java.awt.image.BufferedImage;

/**
 * 
 * 
 * @author Cole Stanford (jcs0263@auburn.edu)
 */

public class JavaProcessor {
    
    /**
     * Changes image from color to grayscale
     * 
     * @param inputImage Color image to be processed
     * @param outputImage Storage space for processed image
     * @param numRuns Number of times to process the image
     * @return The output image
     */
    public static GrayU8 colorToGray(Planar<GrayU8> inputImage, GrayU8 outputImage, int numRuns) {
        
        // Iterate for numRuns, to get a better average time
        for (int i = 0; i < numRuns; i++) {
            // Change image from RGB to grayscale,storing result in outputImage
            ColorRgb.rgbToGray_Weighted(inputImage, outputImage);
        }

        // Return the grayscale image
        return outputImage;
    }

    public static void main(String[] args) {
        // Take in images
        BufferedImage buffered = UtilImageIO.loadImageNotNull("image1");
        var inputImage1 = ConvertBufferedImage.convertFrom(buffered, true, ImageType.pl(3 ,GrayU8.class));

        buffered = UtilImageIO.loadImageNotNull("image2");
        var inputImage2 = ConvertBufferedImage.convertFrom(buffered, true, ImageType.pl(3 ,GrayU8.class));

        buffered = UtilImageIO.loadImageNotNull("image3");
        var inputImage3 = ConvertBufferedImage.convertFrom(buffered, true, ImageType.pl(3 ,GrayU8.class));
    }
    
}