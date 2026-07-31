package me.zhengjie.modules.autocfd.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.zhengjie.modules.autocfd.domain.CfdResource;
import me.zhengjie.modules.autocfd.domain.CfdTaskImage;
import me.zhengjie.modules.autocfd.repository.CfdResourceRepository;
import me.zhengjie.modules.autocfd.repository.CfdTaskImageRepository;
import me.zhengjie.modules.autocfd.service.CfdImageService;
import me.zhengjie.modules.autocfd.service.vo.CfdImageVo;
import me.zhengjie.modules.autocfd.utils.GifUtils;
import me.zhengjie.modules.autocfd.utils.MinioUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
@Slf4j
@Service
@RequiredArgsConstructor
public class CfdImageServiceImpl implements CfdImageService {
    @Autowired
    private MinioUtils minioUtils;

    @Autowired
    private CfdResourceRepository cfdResourceRepository;

    @Value("${minio.endpoint}")
    private String endpoint;

    @Value("${minio.bucket-name}")
    private String bucketName;

    @Autowired
    private CfdTaskImageRepository cfdTaskImageRepository;

    /**
     * 上传图片
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void uploadImage(CfdImageVo cfdImageVo, MultipartFile file) {
        // 检查是否是该任务使用该资源
//        CfdResource cfdResource = cfdResourceRepository.findCfdResourceByCfdNameAndStatus(cfdImageVo.getCfdName(),"1");
        log.info("cfdImageVo:{}",cfdImageVo);
        CfdResource cfdResource = cfdResourceRepository.findCfdResourceByCfdResourcePath(cfdImageVo.getCfdResourcePath());
        log.info("cfdResource:{}",cfdResource);
        if(cfdResource==null||cfdResource.getRunningTaskId()==null){
            throw new RuntimeException("该资源未使用或不可用");
        }else{
            log.info("任务{}使用资源{}",cfdResource.getRunningTaskId(),cfdResource.getCfdResourcePath());
            // 上传图片
            String imageName =  minioUtils.upload(file);
            // 将图片信息存入数据库
            CfdTaskImage cfdTaskImage = new CfdTaskImage();
            cfdTaskImage.setTaskId(Integer.valueOf(cfdResource.getRunningTaskId()));
            cfdTaskImage.setImageName(imageName);
            cfdTaskImage.setImageType(imageName.split("_")[0]);
            log.info("任务{}图片类型为：{}",cfdResource.getRunningTaskId(),cfdTaskImage.getImageType());
            cfdTaskImage.setImageUrl(endpoint+"/"+bucketName+"/"+imageName);
            cfdTaskImageRepository.save(cfdTaskImage);
        }

    }

    @Override
    public String genGif(String taskId) {
        // 根据taskId查询所有图片

        return null;
    }


}
