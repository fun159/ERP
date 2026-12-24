package de.jonashackt.springbootvuejs.utils;

import java.security.DigestException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;
import java.util.stream.Collectors;

public class ShaUtil {

    public static String SHA1(Map<String, String> maps, String secret) throws DigestException {
        List<String> keys = new ArrayList<>(maps.keySet());
        Collections.sort(keys);
        String uri = keys.stream().map(k -> k + "=" + Optional.ofNullable(maps.get(k)).orElse(""))
                .collect(Collectors.joining("&")) + secret;
        return SHA1Algo(uri);
    }

    public static String SHA1Algo(String content) throws DigestException {
        try {
            //指定sha1算法
            MessageDigest digest = MessageDigest.getInstance("SHA-1");
            digest.update(content.getBytes());
            //获取字节数组
            byte[] messageDigest = digest.digest();
            // Create Hex String
            StringBuilder hexString = new StringBuilder();
            // 字节数组转换为 十六进制 数
            for (byte b : messageDigest) {
                String shaHex = Integer.toHexString(b & 0xFF);
                if (shaHex.length() < 2) {
                    hexString.append(0);
                }
                hexString.append(shaHex);
            }
            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            throw new DigestException("签名错误！");
        }
    }
}
