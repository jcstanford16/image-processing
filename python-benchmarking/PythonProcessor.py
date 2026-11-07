import gc
import time
from numpy import flip
from skimage import io, util
from skimage.color import rgb2gray
from skimage.filters import gaussian
from skimage.transform import rotate, resize

def apply_grayscale(input_image):
    """
    Converts a color image to grayscale.

    Args:
        input_image: The image to be transformed to grayscale.

    Returns:
        The new grayscale image.
    """
    return rgb2gray(input_image)

def apply_blur(input_image):
    """
    Blurs the image using a gaussian blur with a sigma of 3.0

    Args:
        input_image: The image to be blurred.

    Returns:
        The blurred image    
    """
    return gaussian(input_image, sigma = 3.0, channel_axis = -1)

def apply_rotation(input_image):
    """
    Rotates an image 180 degrees.

    Args:
        input_image: Image to be rotated.

    Returns:
        The rotated image.
    """
    return rotate(input_image, angle = 180)

def apply_resizing(input_image):
    """
    Resizes an image by a factor of 1/2.

    Args:
        input_image: Image to be resized.
    
    Returns:
        The resized image.
    """
    return resize(input_image, output_shape = (input_image.shape[0] // 2, input_image.shape[1] // 2, input_image.shape[2]))

def apply_flip(input_image):
    """
    Flips an image horizontally.
    
    Args:
        input_image: Image to be flipped.
        
    Returns:
        The flipped image.
    """
    return flip(input_image, axis = 1)

def process_image(function, input_image, image_num, num_runs, process_output, output_image_name):
    """
    Processes an image with the specified transformation.

    Args:
        function: The specific transformation to be used on the image.
        input_image: The image to be transformed.
        image_num: The number of the image.
        num_runs: The number of times to run the image transformation.
        process_output: A string that explains what transformation was applied to the image
        output_image_name: Name for output image
    """
    # Do warm up runs
    for _ in range(15):
        output_image = function(input_image)
    
    # Do actual runs, recording time length with GC off to prevent pausing
    gc.disable()
    start_time = time.perf_counter_ns()
    for _ in range(num_runs):
        output_image = function(input_image)
    end_time = time.perf_counter_ns()
    gc.enable()
    
    # Calculate total and unit time
    total_time = end_time - start_time
    unit_time = total_time / num_runs / pow(10, 6)

    # Transform image back to savable format
    output_image = util.img_as_ubyte(output_image)

    # Save image
    io.imsave(output_image_name, output_image)

    print(f"Image number {image_num} has been {process_output}.")
    print(f"Time for process: {unit_time:.2f} milliseconds.")