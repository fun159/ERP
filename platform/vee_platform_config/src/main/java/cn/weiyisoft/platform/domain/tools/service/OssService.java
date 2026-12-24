package cn.weiyisoft.platform.domain.tools.service;

import cn.hutool.core.date.DateUtil;
import cn.weiyisoft.platform.base.exception.BusException;
import com.aliyun.oss.OSSClient;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.Base64Utils;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Date;
import java.util.UUID;

@Slf4j
@Service
public class OssService {


    @Value("${oss.endPoint}")
    private String endpoint ;
    @Value("${oss.accessKeyId}")
    private String accessKeyId ;
    @Value("${oss.accessKeySecret}")
    private String accessKeySecret ;
    @Value("${oss.bucketName}")
    private String bucket;
    @Value("${oss.domain}")
    private String domain;
    @Value("${oss.prefix}")
    private String ossPrefix;




    public String upload(MultipartFile file) throws Exception {
        String fileName = file.getOriginalFilename();
        String prefix = fileName.substring(fileName.lastIndexOf(".") + 1);
        return upload(file.getBytes(), getPath(ossPrefix) + "." + prefix);
    }


    public String uploadQrcode(byte[] bytes) throws Exception {
        return upload(bytes, getPath(ossPrefix) + ".png");
    }

    public String upload(byte[] data, String path) {
        return upload(new ByteArrayInputStream(data), path);
    }

    public String upload(InputStream inputStream, String path) {
        OSSClient client = new OSSClient(endpoint, accessKeyId, accessKeySecret);

        try {
            client.putObject(bucket, path, inputStream);
        } catch (Exception e) {
            throw new BusException("上传文件失败，请检查配置信息", e);
        } finally {
            client.shutdown();
        }

        return domain + "/" + path;
    }

    /**
     * 文件路径
     *
     * @param prefix 前缀
     * @return 返回上传路径
     */
    public String getPath(String prefix) {
        //生成uuid
        String uuid = UUID.randomUUID().toString().replaceAll("-", "");
        //文件路径
        String path = DateUtil.format(new Date(), "yyyyMMdd") + "/" + DateUtil.format(new Date(), "HHmmssS") + uuid.substring(0, 5);

        if (StringUtils.isNotBlank(prefix)) {
            path = prefix + "/" + path;
        }

        return path;
    }

    public String uploadBase64(String base64File) {
        byte[] fileBytes = Base64Utils.decodeFromString(base64File);
        return upload(fileBytes, getPath(ossPrefix));
    }
}
