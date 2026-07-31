package me.zhengjie.modules.autocfd.utils;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.stream.ImageOutputStream;
import javax.imageio.stream.FileImageOutputStream;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.ImageIO;
import javax.imageio.stream.ImageOutputStream;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class GifUtils{
    public static File convertGif(List<String> imageUrls) throws IOException {
        ImageWriter gifWriter = ImageIO.getImageWritersByFormatName("gif").next();

        // 创建临时文件
        File tempFile = File.createTempFile("image", ".gif");
        ImageOutputStream ios = new FileImageOutputStream(tempFile);
        gifWriter.setOutput(ios);
        gifWriter.prepareWriteSequence(null);

        for (String imageUrl : imageUrls) {
            BufferedImage image = covertToBufferedImage(imageUrl);
            ImageWriteParam iwp = gifWriter.getDefaultWriteParam();
            gifWriter.writeToSequence(new IIOImage(image, null, null), iwp);
        }

        gifWriter.endWriteSequence();
        return tempFile;
    }

    public static BufferedImage covertToBufferedImage(String imageUrl) throws IOException{
        URL url = new URL(imageUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(5 * 1000);
        InputStream inStream = conn.getInputStream();
        BufferedImage image = ImageIO.read(inStream);
        return image;
    }


}