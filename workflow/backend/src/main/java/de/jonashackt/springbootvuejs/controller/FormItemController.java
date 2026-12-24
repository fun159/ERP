package de.jonashackt.springbootvuejs.controller;

import de.jonashackt.springbootvuejs.common.R;
import de.jonashackt.springbootvuejs.configuration.ApiConfig;
import de.jonashackt.springbootvuejs.utils.QueryInfo;
import de.jonashackt.springbootvuejs.utils.QueryUtils;
import io.micrometer.core.instrument.util.StringUtils;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.DigestException;
import java.util.HashMap;
import java.util.Map;

@RestController()
@RequestMapping("/api/forms")
public class FormItemController {
    @Autowired
    private ApiConfig apiConfig;

    private R<Object> tokenQuery(String api, long tenantId, String token, String searchText, boolean pageable) throws DigestException {
        Map<String, String> params = new HashMap<>();
        params.put("tenantId", tenantId + "");
        params.put("token", token);
        if (StringUtils.isNotEmpty(searchText)) {
            params.put("searchText", searchText);
            api = api + "&searchText=" + searchText;
        }
        if (pageable) {
            params.put("sort", "t.id desc");
            params.put("page", "1");
            params.put("size", "10");
        }
        ResponseEntity<String> response = QueryUtils.buildGet(api, apiConfig.getSecretKey(), params, token);
        return QueryUtils.handleRemoteResponse(response);
    }

    @PostMapping(path = "/{tenantId}/user/list")
    @ApiOperation("查询用户列表")
    public R<Object> queryUserList(@PathVariable long tenantId, @RequestHeader String token, @RequestBody QueryInfo queryInfo) throws DigestException {
        return tokenQuery(apiConfig.getUserQueryApi(), tenantId, token, queryInfo.getStringValue("searchText"), true);
    }

    @PostMapping(path = "/{tenantId}/role/list")
    @ApiOperation("查询角色列表")
    public R<Object> queryRoleList(@PathVariable long tenantId, @RequestHeader String token, @RequestBody QueryInfo queryInfo) throws DigestException {
        return tokenQuery(apiConfig.getRoleQueryApi(), tenantId, token, queryInfo.getStringValue("searchText"), true);
    }

    @PostMapping(path = "/{tenantId}/organization/list")
    @ApiOperation("查询组织列表")
    public R<Object> queryOrganizationList(@PathVariable long tenantId, @RequestHeader String token) throws DigestException {
        return tokenQuery(apiConfig.getOrganizationQueryApi(), tenantId, token, null, false);
    }

    @PostMapping(path = "/{tenantId}/organization/user/list")
    @ApiOperation("查询组织下人员")
    public R<Object> queryOrganizationUserList(@PathVariable long tenantId, @RequestHeader String token, @RequestBody QueryInfo queryInfo) throws DigestException {
        Map<String, String> params = new HashMap<>();
        params.put("tenantId", tenantId + "");
        params.put("token", token);
        params.put("isCascade", "false");
        params.put("deptCode", queryInfo.getStringValue("deptCode"));
        ResponseEntity<String> response = QueryUtils.buildGet(apiConfig.getOrganizationUserQueryApi(), apiConfig.getSecretKey(), params, token);
        return QueryUtils.handleRemoteResponse(response);
    }
}
