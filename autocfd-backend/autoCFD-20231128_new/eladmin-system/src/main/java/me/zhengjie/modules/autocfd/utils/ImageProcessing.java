package me.zhengjie.modules.autocfd.utils;

import org.apache.commons.math3.analysis.interpolation.SplineInterpolator;
import org.apache.commons.math3.analysis.polynomials.PolynomialSplineFunction;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;

public class ImageProcessing {

    public static void main(String[] args) {
        String inputFilename = "/Users/dingyujie/Library/Containers/com.tencent.xinWeChat/Data/Library/Application Support/com.tencent.xinWeChat/2.0b4.0.9/33579fd7bcf6a7f54e991e6d520ffd4c/Message/MessageTemp/723dc19f423559f1d1c290f397a02360/File/photo2point/example/photo.png";
        String outputFilename = "color.dat";

        try {
            BufferedImage image = ImageIO.read(new File(inputFilename));
            int width = image.getWidth();
            int height = image.getHeight();
            System.out.println("width: " + width + ", height: " + height);

            List<Vertex> vertexList = new ArrayList<>();
            Vertex boxMin = new Vertex(Double.MAX_VALUE, Double.MAX_VALUE);
            Vertex boxMax = new Vertex(-Double.MAX_VALUE, -Double.MAX_VALUE);
            Vertex boxCent = new Vertex(0, 0);

            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    Color color = new Color(image.getRGB(x, y));
                    int r = color.getRed();
                    int g = color.getGreen();
                    int b = color.getBlue();

                    if (r != 255 && g != 255 && b != 255) {
                        boxMin.x = Math.min(x, boxMin.x);
                        boxMin.y = Math.min(-y, boxMin.y);
                        boxMax.x = Math.max(x, boxMax.x);
                        boxMax.y = Math.max(-y, boxMax.y);
                        vertexList.add(new Vertex((double) x, (double) -y));
                    }
                }
            }

            boxCent.x = (boxMax.x + boxMin.x) / 2;
            boxCent.y = (boxMax.y + boxMin.y) / 2;

            Vertex boxMinInput = new Vertex(0.2, 0.2);
            Vertex boxMaxInput = new Vertex(0.8, 0.8);
            Vertex boxCentInput = new Vertex((boxMaxInput.x + boxMinInput.x) / 2,
                    (boxMaxInput.y + boxMinInput.y) / 2);

            double centMoveX = boxCentInput.x - boxCent.x;
            double centMoveY = boxCentInput.y - boxCent.y;

            double scale = Math.sqrt(Math.pow(boxMaxInput.x - boxCentInput.x, 2)
                    + Math.pow(boxMaxInput.y - boxCentInput.y, 2))
                    / Math.sqrt(Math.pow(boxMax.x - boxCent.x, 2) + Math.pow(boxMax.y - boxCent.y, 2));

            FileWriter writer = new FileWriter(outputFilename);
            for (Vertex vertex : vertexList) {
                vertex.x = scale * (vertex.x - boxCent.x) + boxCent.x;
                vertex.y = scale * (vertex.y - boxCent.y) + boxCent.y;
                vertex.x += centMoveX;
                vertex.y += centMoveY;
                writer.write(vertex.x + " " + vertex.y + "\n");
            }
            writer.close();

            System.out.println("Output file generated successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static class Vertex {
        double x;
        double y;

        Vertex(double x, double y) {
            this.x = x;
            this.y = y;
        }
    }
}
