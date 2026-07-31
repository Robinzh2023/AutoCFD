import base64
import io

from PIL import Image

def base64_to_image(base64_string):
    # print(base64_string)
    base64_string = base64_string.split(",")[1]
    img_data = base64.b64decode(base64_string)
    img = Image.open(io.BytesIO(img_data))
    return img


def generateDat(base64_string, outfilename):
    print("Generating dat file...")
    img = base64_to_image(base64_string)
    width, height = img.size
    print("width:", width, ", height:", height)

    color_data = []
    box_min = [float('inf'), float('inf')]
    box_max = [float('-inf'), float('-inf')]
    print("Image mode:", img.mode)

    if img.mode != "RGB":
        img = img.convert("RGB")
        print("Image mode converted to RGB.")
    for y in range(height):
        for x in range(width):
            r, g, b = img.getpixel((x, y))
            if (r != 255) and (g != 255) and (b != 255):
                box_min[0] = min(x, box_min[0])
                box_min[1] = min(-y, box_min[1])
                box_max[0] = max(x, box_max[0])
                box_max[1] = max(-y, box_max[1])
                color_data.append((float(x), float(-y)))

    box_cent = [(box_max[0] + box_min[0]) / 2, (box_max[1] + box_min[1]) / 2]
    box_min_input = [0.2, 0.2]
    box_max_input = [0.8, 0.8]
    box_cent_input = [(box_max_input[0] + box_min_input[0]) / 2, (box_max_input[1] + box_min_input[1]) / 2]

    cent_move_x = box_cent_input[0] - box_cent[0]
    cent_move_y = box_cent_input[1] - box_cent[1]

    scale = ((box_max_input[0] - box_cent_input[0])**2 + (box_max_input[1] - box_cent_input[1])**2) ** 0.5 / \
            ((box_max[0] - box_cent[0])**2 + (box_max[1] - box_cent[1])**2) ** 0.5

    with open(outfilename, 'w') as outfile:
        for vertex in color_data:
            vertex = [(scale * (vertex[0] - box_cent[0]) + box_cent[0] + cent_move_x),
                      (scale * (vertex[1] - box_cent[1]) + box_cent[1] + cent_move_y)]
            outfile.write(f"{vertex[0]} {vertex[1]}\n")
