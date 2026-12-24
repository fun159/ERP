package cn.weiyisoft.platform.rest.wms;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.util.PinyinUtil;
import cn.weiyisoft.platform.aop.log.AdminLog;
import cn.weiyisoft.platform.aop.security.AdminSessionHolder;
import cn.weiyisoft.platform.base.core.excel.ImportResultDto;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.base.util.StringUtils;
import cn.weiyisoft.platform.domain.sys.service.RoleService;
import cn.weiyisoft.platform.domain.wms.dto.spu.SpuEditDto;
import cn.weiyisoft.platform.domain.wms.dto.spu.SpuImportDto;
import cn.weiyisoft.platform.domain.wms.dto.spu.SpuQueryDto;
import com.google.gson.Gson;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.exception.BusException;
import lombok.extern.slf4j.Slf4j;
import cn.weiyisoft.platform.base.core.result.Result;
import com.github.pagehelper.PageInfo;
import cn.weiyisoft.platform.domain.wms.dto.spu.SpuDto;
import cn.weiyisoft.platform.domain.wms.entity.Spu;
import org.apache.shiro.authz.annotation.Logical;
import cn.weiyisoft.platform.domain.wms.service.SpuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Objects;

/**
* @author lai
* @date 2020-02-20
*/
@Slf4j
@Validated
@RestController
@RequestMapping("adminapi/spu")
@Api(value = "SpuController", tags = "SpuController", description = "spu模块")
public class SpuController {

    @Autowired
    private SpuService spuService;

    @Autowired
    private RoleService roleService;


    @AdminLog("查询spu")
    @GetMapping(value = "/spuList")
    @ApiOperation("查询spu")
    @RequiresPermissions(value = {"ADMIN", "SPU_SELECT", "SALESORDER_SELECT", "PURCHASEORDER_SELECT", "PRODUCTPLAN_SELECT"}, logical = Logical.OR)
    public Result<PageInfo<SpuDto>> spuList(
        @Validated PageParameter pageParameter,
        @Validated SpuQueryDto spuQueryDto
    ) {
        if (!AdminSessionHolder.isSuperTenant()) {
            spuQueryDto.setTenantId(AdminSessionHolder.getTenantId());
        }


        // 是否老板层级的角色
        boolean isBoss = this.roleService.isBoss(AdminSessionHolder.getUserId());
        if (!isBoss) {
            // 不是boss级别的人员，只能看到自己的客户以及公共的客户
            spuQueryDto.setIsBoss(0);
            spuQueryDto.setCurrentUserId(AdminSessionHolder.getUserId());
        }

        PageInfo<SpuDto> spuPageInfo = new PageInfo<>(this.spuService.list(spuQueryDto, pageParameter));
        return R.success(spuPageInfo);
    }

    @AdminLog("新增spu")
    @PostMapping(value = "/add")
    @ApiOperation("新增spu")
    @RequiresPermissions(value = {"ADMIN", "SPU_ADD"}, logical = Logical.OR)
    public Result<SpuDto> create(@Validated @RequestBody SpuEditDto spuEditDto){
        if (Objects.nonNull(spuEditDto.getId())) {
            throw new BusException("该记录已存在");
        }
        Spu spu = spuEditDto.convertTo();
        spu.setCreateTime(MyDateUtil.currentTimestamp());
        spu.setCreateUserName(AdminSessionHolder.getUserName());
        spu.setFirstPinyin(PinyinUtil.getAllFirstLetter(spu.getName()));
        spu.setFullPinyin(PinyinUtil.getPinYin(spu.getName()));
        spu.setTenantId(AdminSessionHolder.getTenantId());
        if (StringUtils.isBlank(spu.getGoodsSn())) {
            spu.setGoodsSn(null);
        }
        // spu.setDeptId();

        this.spuService.create(spu, spuEditDto);

        return R.success(this.spuService.spuInfo(spu.getId()));
    }

    @AdminLog("修改spu")
    @PutMapping(value = "/edit")
    @ApiOperation("修改spu")
    @RequiresPermissions(value = {"ADMIN", "SPU_EDIT"}, logical = Logical.OR)
    public Result<String> update(@Validated @RequestBody SpuEditDto spuEditDto){
        if (Objects.isNull(spuEditDto.getId())) {
            throw new BusException("id不允许为空");
        }
        Spu spu = spuEditDto.convertTo();
        spu.setUpdateTime(MyDateUtil.currentTimestamp());
        spu.setUpdateUserName(AdminSessionHolder.getUserName());
        spu.setFirstPinyin(PinyinUtil.getAllFirstLetter(spu.getName()));
        spu.setFullPinyin(PinyinUtil.getPinYin(spu.getName()));
        spu.setTenantId(AdminSessionHolder.getTenantId());
        if (StringUtils.isBlank(spu.getGoodsSn())) {
            spu.setGoodsSn(null);
        }
        spuService.modify(spu, spuEditDto);
        return R.success();
    }


    @AdminLog("商品详情")
    @GetMapping(value = "/spuInfo")
    @ApiOperation("商品详情")
    @RequiresPermissions(value = {"ADMIN", "SPU_SELECT"}, logical = Logical.OR)
    public Result<SpuDto> spuInfo(@ApiParam(name="id", value = "spuid", required = true, example = "1") @NotNull(message = "spuid不允许为空") @RequestParam Long id){

        SpuDto spuDto = this.spuService.spuInfo(id);
        return R.success(spuDto);
    }

    @AdminLog("批量删除spu")
    @PostMapping(value = "/batchDelete")
    @ApiOperation("批量删除spu")
    @RequiresPermissions(value = {"ADMIN", "SPU_DELETE"}, logical = Logical.OR)
    public Result<String> batchDelete(@Validated @RequestBody List<Long> ids){
        spuService.logicalDeleteByIds(ids);
        return R.success();
    }

    @AdminLog("删除spu")
    @DeleteMapping(value = "/delete")
    @ApiOperation("删除spu")
    @RequiresPermissions(value = {"ADMIN", "SPU_DELETE"}, logical = Logical.OR)
    public Result<String> delete(@ApiParam(name="id", value = "spuid", required = true, example = "1") @NotNull(message = "spuid不允许为空") @RequestParam Long id){
        spuService.logicalDeleteById(id);
        return R.success();
    }


    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    @ApiOperation("导入Excel")
    @RequiresPermissions(value = {"ADMIN", "CUSTOMER_ALL", "SPU_ADD"}, logical = Logical.OR)
    public Result<ImportResultDto<SpuImportDto>> importExcel(@ApiParam(name="file", value = "file", required = true) @NotNull(message = "请上传文件") @RequestParam MultipartFile file,
                                                             HttpServletRequest request) throws Exception {


        StringBuffer requestURL = request.getRequestURL();

        String[] split = requestURL.toString().split("//");
        String domainPath = String.format("%s//%s", split[0], split[1].split("/")[0]);

        log.error(">>>>{}", String.format("%s//%s", split[0], split[1].split("/")[0]));


        ImportParams params = new ImportParams();
        params.setTitleRows(1);

        List<SpuImportDto> list = ExcelImportUtil.importExcel(file.getInputStream(), SpuImportDto.class, params);

        log.debug(">>>>?{}", new Gson().toJson(list));


        ImportResultDto<SpuImportDto> resultDto = this.spuService.importSpu(list, AdminSessionHolder.getTenantId());

        return R.success(resultDto);
    }


}