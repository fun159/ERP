package de.jonashackt.springbootvuejs.controller;

import de.jonashackt.springbootvuejs.common.R;
import de.jonashackt.springbootvuejs.configuration.ApiConfig;
import de.jonashackt.springbootvuejs.utils.QueryUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.security.DigestException;
import java.util.HashMap;
import java.util.Map;

@RestController()
@RequestMapping("/api/user")
@Api(tags = "用户管理")
public class UserController {
    @Autowired
    private ApiConfig apiConfig;

    @GetMapping(path = "/info")
    @ApiOperation("检查Token")
    public R<Object> info(@RequestParam String token) throws DigestException {
        Map<String, String> params = new HashMap<>();
        params.put("token", token);
        ResponseEntity<String> response = QueryUtils.buildGet(apiConfig.getCheckToken(), apiConfig.getSecretKey(), params, null);
        return QueryUtils.handleRemoteResponse(response);
    }
}
