package de.jonashackt.springbootvuejs.utils;


import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

public class FileUploadUtils {
    /**
     * 文件上传
     *
     * @param baseDir 相对应用的基目录
     * @param file    上传的文件
     * @throws IOException 比如读写文件出错时
     */
    public static void upload(String baseDir, MultipartFile file, String id) throws IOException {
        File desc = getAbsoluteFile(baseDir, baseDir + "/" + id);
        file.transferTo(desc);
    }

    private static File getAbsoluteFile(String uploadDir, String filename) throws IOException {
        File desc = new File(File.separator + filename);

        if (!desc.getParentFile().exists()) {
            desc.getParentFile().mkdirs();
        }
        if (!desc.exists()) {
            desc.createNewFile();
        }
        return desc;
    }

    public static File getStoreFile(String uploadDir, String fileId) {
        return new File(uploadDir + "/" + fileId);
    }
}

