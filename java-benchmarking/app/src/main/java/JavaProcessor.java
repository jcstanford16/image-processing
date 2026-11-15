import boofcv.abst.distort.FDistort;
import boofcv.alg.color.ColorRgb;
import boofcv.alg.filter.blur.GBlurImageOps;
import boofcv.alg.misc.ImageMiscOps;
import boofcv.io.image.ConvertBufferedImage;
import boofcv.io.image.UtilImageIO;
import boofcv.struct.image.GrayU8;
import boofcv.struct.image.ImageType;
import boofcv.struct.image.Planar;
import java.awt.image.BufferedImage;

/**
 * Tests five different image processing transformations, calculating the speed of each one
 * 
 * @author Cole Stanford (jcs0263@auburn.edu)
 */

public class JavaProcessor {
    
    /**
     * Changes image from color to grayscale
     * 
     * @param colorImage Color image to be processed
     * @param numRuns Number of times to process the image
     * @param imageNum  Image number to help format output
     * @param outputImageName Name to save grayscale image as
     */
    public static void colorToGray(Planar<GrayU8> colorImage, int numRuns, int imageNum, String outputImageName) {
        // Initiate variables to store start and end times
        long startTime;
        long endTime;
        double totalTime;
        double unitTime;

        // Declare storage space for grayscale image
        var grayImage = new GrayU8(colorImage.width, colorImage.height);

        // Do warm-up runs
        for (int i = 0; i < 15; i++) {
            // Change image from RGB to grayscale,storing result in grayImage
            ColorRgb.rgbToGray_Weighted(colorImage, grayImage);
        }

        // Record start time, convert image to grayscale, and record end time
        startTime = System.nanoTime();
        // Iterate for numRuns, to get a better average time
        for (int i = 0; i < numRuns; i++) {
            // Change image from RGB to grayscale,storing result in grayImage
            ColorRgb.rgbToGray_Weighted(colorImage, grayImage);
        }
        endTime = System.nanoTime();

        // Determine total time in seconds
        totalTime = (endTime - startTime)*1e-9;
        unitTime = (totalTime / numRuns)*1000;

        // Display total time
        System.out.printf("Image # %d has been transformed to grayscale.\nTime to process: %.2f milliseconds.\n", imageNum, unitTime);

        // Save grayscale image
        UtilImageIO.saveImage(grayImage, outputImageName);
    }

    /**
     * Blurs an image using a Gaussian Filter
     * 
     * @param inputImage Image to be blurred
     * @param numRuns Number of times to run the test
     * @param imageNum Image number
     * @param outputImageName Name of the image produced
     */
    public static void blur(Planar<GrayU8> inputImage, int numRuns, int imageNum, String outputImageName) {
        // Initiate variables to store start and end times
        long startTime;
        long endTime;
        double totalTime;
        double unitTime;

        // Declare storage space for blurred image
        Planar<GrayU8> blurredImage = inputImage.createSameShape();

        // Do warm-up runs
        for (int i = 0; i < 15; i++) {
            // Blur the image using a gaussian filter with sigma = 3.0, storing result in blurredImage
            blurredImage = GBlurImageOps.gaussian(inputImage, blurredImage, 3.0, 0, null);
        }

        // Record start time, blur image, and record end time
        startTime = System.nanoTime();
        // Iterate for numRuns, to get a better average time
        for (int i = 0; i < numRuns; i++) {
            // Blur the image using a gaussian filter with sigma = 3.0, storing result in blurredImage
            blurredImage = GBlurImageOps.gaussian(inputImage, blurredImage, 3.0, 0, null);
        }
        endTime = System.nanoTime();

        // Determine total time in seconds
        totalTime = (endTime - startTime)*1e-9;
        unitTime = (totalTime / numRuns)*1000;

        // Display total time
        System.out.printf("Image # %d has been blurred.\nTime to process: %.2f milliseconds.\n", imageNum, unitTime);

        // Save blurred image
        UtilImageIO.saveImage(blurredImage, outputImageName);
    }

    /**
     * Rotates an image upside down (180 degrees)
     * 
     * @param inputImage Image to be rotated
     * @param numRuns Number of runs for rotation to run
     * @param imageNum Number of the image
     * @param outputImageName Name of rotated image
     */
    public static void rotate(Planar<GrayU8> inputImage, int numRuns, int imageNum, String outputImageName) {
        // Initiate variables to store start and end times
        long startTime;
        long endTime;
        double totalTime;
        double unitTime;

        // Declare storage space for rotated image
        Planar<GrayU8> rotatedImage = inputImage.createSameShape();

        // Do warm up runs
        for (int i = 0; i < 15; i++) {
            // Rotate image 180 degrees, storing result in rotatedImage
            new FDistort(inputImage, rotatedImage).rotate(Math.PI).apply();
        }

        // Record start time, rotate image, and record end time
        startTime = System.nanoTime();
        // Iterate for numRuns, to get a better average time
        for (int i = 0; i < numRuns; i++) {
            // Rotate image 180 degrees, storing result in rotatedImage
            new FDistort(inputImage, rotatedImage).rotate(Math.PI).apply();
        }
        endTime = System.nanoTime();

        // Determine total time in seconds
        totalTime = (endTime - startTime)*1e-9;
        unitTime = (totalTime / numRuns)*1000;

        // Display total time
        System.out.printf("Image # %d has been rotated.\nTime to process: %.2f milliseconds.\n", imageNum, unitTime);

        // Save blurred image
        UtilImageIO.saveImage(rotatedImage, outputImageName);
    }
    
    /**
     * Resizes an image by a factor of 1/2
     * 
     * @param inputImage Image to be resized
     * @param numRuns Number of times each image is resized
     * @param imageNum Number of the image
     * @param outputImageName Name of the resized image
     */
    public static void resize(Planar<GrayU8> inputImage, int numRuns, int imageNum, String outputImageName) {
        // Initiate variables to store start and end times
        long startTime;
        long endTime;
        double totalTime;
        double unitTime;

        // Declare storage space for shrunk image
        Planar<GrayU8> resizedImage = inputImage.createNew(inputImage.width / 2, inputImage.height / 2);

        // Do warm up runs
        for (int i = 0; i < 15; i++) {
            // Resize the image, storing result in resizedImage
            new FDistort(inputImage, resizedImage).scaleExt().apply();
        }

        // Record start time, shrink image, and record end time
        startTime = System.nanoTime();
        // Iterate for numRuns, to get a better average time
        for (int i = 0; i < numRuns; i++) {
            // Resize the image, storing result in resizedImage
            new FDistort(inputImage, resizedImage).scaleExt().apply();
        }
        endTime = System.nanoTime();

        // Determine total time in seconds
        totalTime = (endTime - startTime)*1e-9;
        unitTime = (totalTime / numRuns)*1000;

        // Display total time
        System.out.printf("Image # %d has been resized.\nTime to process: %.2f milliseconds.\n", imageNum, unitTime);

        // Save blurred image
        UtilImageIO.saveImage(resizedImage, outputImageName);  
    }

    /**
     * Horizontally flips an image
     * 
     * @param inputImage Image to be flipped
     * @param numRuns Number of times for transformation to run. numRuns + number of test runs (15) must be odd
     * @param imageNum Image number
     * @param outputImageName Name for output image
     */
    public static void flip(Planar<GrayU8> inputImage, int numRuns, int imageNum, String outputImageName) {
        // Initiate variables to store start and end times
        long startTime;
        long endTime;
        double totalTime;
        double unitTime;

        // Declare storage space for flipped image
        Planar<GrayU8> flippedImage = inputImage.clone();

        // Do warm up runs
        for (int i = 0; i < 15; i++) {
            // Flip the image band by band, storing result in flippedImage
            for (int band = 0; band < flippedImage.getNumBands(); band++) {
                ImageMiscOps.flipHorizontal(flippedImage.getBand(band));
            }
        }

        // Record start time, flip image, and record end time
        startTime = System.nanoTime();
        // Iterate for numRuns, to get a better average time
        for (int i = 0; i < numRuns; i++) {
            // Flip the image band by band, storing result in flippedImage
            for (int band = 0; band < flippedImage.getNumBands(); band++) {
                ImageMiscOps.flipHorizontal(flippedImage.getBand(band));
            }
        }
        endTime = System.nanoTime();

        // Determine total time in seconds
        totalTime = (endTime - startTime)*1e-9;
        unitTime = (totalTime / numRuns)*1000;

        // Display total time
        System.out.printf("Image # %d has been flipped.\nTime to process: %.2f milliseconds.\n", imageNum, unitTime);

        // Save blurred image
        UtilImageIO.saveImage(flippedImage, outputImageName);
    }

    public static void main(String[] args) {
        // Take in images & convert into BoofCV usable format
        BufferedImage buffered = UtilImageIO.loadImageNotNull("image1.jpg");
        var inputImage1 = ConvertBufferedImage.convertFrom(buffered, true, ImageType.pl(3 ,GrayU8.class));

        buffered = UtilImageIO.loadImageNotNull("image2.png");
        var inputImage2 = ConvertBufferedImage.convertFrom(buffered, true, ImageType.pl(3 ,GrayU8.class));

        buffered = UtilImageIO.loadImageNotNull("image3.jpg");
        var inputImage3 = ConvertBufferedImage.convertFrom(buffered, true, ImageType.pl(3 ,GrayU8.class));

        // Decide the number of runs for each test to get a better average time
        int numRuns = 50;

        // Determine device program's running on to format outputs
        String device = System.getProperty("os.arch");
        String label;
        if (device.equals("amd64")) {
            label = "-laptop";
        }
        else {
            label = "-pi";
        }

        // Color to Grayscale for all images, cleaning up after each one
        System.out.println("--------------------------------------------");
        JavaProcessor.colorToGray(inputImage1, numRuns, 1, "image1_grayscale" + label + ".png");
        System.gc();
        System.out.println();
        JavaProcessor.colorToGray(inputImage2, numRuns, 2, "image2_grayscale" + label + ".png");
        System.gc();
        System.out.println();
        JavaProcessor.colorToGray(inputImage3, numRuns, 3, "image3_grayscale" + label + ".png");
        System.gc();
        System.out.println("--------------------------------------------");

        // Blur the images, cleaning up after each one
        JavaProcessor.blur(inputImage1, numRuns, 1, "image1_blurred" + label + ".png");
        System.gc();
        System.out.println();
        JavaProcessor.blur(inputImage2, numRuns, 2, "image2_blurred" + label + ".png");
        System.gc();
        System.out.println();
        JavaProcessor.blur(inputImage3, numRuns, 3, "image3_blurred" + label + ".png");
        System.gc();
        System.out.println("--------------------------------------------");

        // Rotate images 180 degrees
        JavaProcessor.rotate(inputImage1, numRuns, 1, "image1_rotated" + label + ".png");
        System.gc();
        System.out.println();
        JavaProcessor.rotate(inputImage2, numRuns, 2, "image2_rotated" + label + ".png");
        System.gc();
        System.out.println();
        JavaProcessor.rotate(inputImage3, numRuns, 3, "image3_rotated" + label + ".png");
        System.gc();
        System.out.println("--------------------------------------------");

        // Scale images by a factor of 1/2
        JavaProcessor.resize(inputImage1, numRuns, 1, "image1_resized" + label + ".png");
        System.gc();
        System.out.println();
        JavaProcessor.resize(inputImage2, numRuns, 2, "image2_resized" + label + ".png");
        System.gc();
        System.out.println();
        JavaProcessor.resize(inputImage3, numRuns, 3, "image3_resized" + label + ".png");
        System.gc();
        System.out.println("--------------------------------------------");

        // Flip images horizontally
        JavaProcessor.flip(inputImage1, numRuns, 1, "image1_flipped" + label + ".png");
        System.gc();
        System.out.println();
        JavaProcessor.flip(inputImage2, numRuns, 2, "image2_flipped" + label + ".png");
        System.gc();
        System.out.println();
        JavaProcessor.flip(inputImage3, numRuns, 3, "image3_flipped" + label + ".png");
        System.gc();
        System.out.print("--------------------------------------------");
    }
    
}