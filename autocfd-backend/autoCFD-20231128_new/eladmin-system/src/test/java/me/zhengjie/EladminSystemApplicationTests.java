package me.zhengjie;

import me.zhengjie.modules.autocfd.utils.MinioUtils;
import org.apache.hc.core5.http.ContentType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class EladminSystemApplicationTests {

    @Autowired
    private MinioUtils minioUtils;
    @Test
    public void contextLoads() throws IOException {

        minioUtils.existBucket("cfdimages");
        File file = new File("/Users/dingyujie/Desktop/autoCFD/testpic.xls");
        FileInputStream fileInputStream = new FileInputStream(file);
        MultipartFile multipartFile = new MockMultipartFile(file.getName(), file.getName(), ContentType.APPLICATION_OCTET_STREAM.toString(), fileInputStream);
        System.out.println(minioUtils.upload(multipartFile));
    }

}

