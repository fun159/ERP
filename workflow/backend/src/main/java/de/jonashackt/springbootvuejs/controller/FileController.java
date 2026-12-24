package de.jonashackt.springbootvuejs.controller;

import com.alibaba.fastjson.JSONObject;
import de.jonashackt.springbootvuejs.common.R;
import de.jonashackt.springbootvuejs.configuration.ApiConfig;
import de.jonashackt.springbootvuejs.utils.QueryUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import java.security.DigestException;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/api/file")
public class FileController {
    @Autowired
    private ApiConfig apiConfig;

    private static final Logger log = LoggerFactory.getLogger(FileController.class);

    /**
     * 保存文件
     *
     * @param file 文件
     * @return 结果
     */
    @PostMapping("/upload")
    @ResponseBody
    public R<Object> upload(@RequestParam("file") MultipartFile file, @RequestParam String token) throws DigestException {
        ResponseEntity<String> response = QueryUtils.buildPostFile(apiConfig.getFileUpload(), apiConfig.getSecretKey(), token, new HashMap<>(), file);
        boolean success = false;
        String msg = "";
        Map<String, Object> returnResult = new HashMap<>();
        if (response.getStatusCode() == HttpStatus.OK) {
            JSONObject json = JSONObject.parseObject(response.getBody());
            Integer statusCode = json.getInteger("code");
            if (statusCode == HttpStatus.OK.value()) {
                success = true;
                returnResult.put("url", json.getString("data"));
                returnResult.put("name", file.getOriginalFilename());
            } else {
                msg = json.getString("msg");
            }
        } else {
            msg = "error";
        }
        if (success) {
            return R.success(returnResult);
        } else {
            return R.fail(msg);
        }
    }
}
