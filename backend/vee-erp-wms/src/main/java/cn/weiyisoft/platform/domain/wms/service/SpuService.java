package cn.weiyisoft.platform.domain.wms.service;

import cn.hutool.core.util.PinyinUtil;
import cn.weiyisoft.platform.base.constant.YesOrNo;
import cn.weiyisoft.platform.base.core.AbstractService;
import cn.weiyisoft.platform.base.core.excel.ImportResultDto;
import cn.weiyisoft.platform.base.core.parameter.PageParameter;
import cn.weiyisoft.platform.base.exception.BusException;
import cn.weiyisoft.platform.base.util.MyDateUtil;
import cn.weiyisoft.platform.base.util.ParameterUtil;
import cn.weiyisoft.platform.base.util.StringUtils;
import cn.weiyisoft.platform.domain.cache.service.RedisService;
import cn.weiyisoft.platform.domain.maindata.dto.brand.BrandDto;
import cn.weiyisoft.platform.domain.maindata.dto.brand.BrandQueryDto;
import cn.weiyisoft.platform.domain.maindata.dto.storehouse.StorehouseDto;
import cn.weiyisoft.platform.domain.maindata.dto.storehouse.StorehouseQueryDto;
import cn.weiyisoft.platform.domain.maindata.dto.unit.UnitDto;
import cn.weiyisoft.platform.domain.maindata.dto.unit.UnitQueryDto;
import cn.weiyisoft.platform.domain.maindata.entity.Brand;
import cn.weiyisoft.platform.domain.maindata.entity.Category;
import cn.weiyisoft.platform.domain.maindata.entity.Storehouse;
import cn.weiyisoft.platform.domain.maindata.entity.Unit;
import cn.weiyisoft.platform.domain.maindata.service.BrandService;
import cn.weiyisoft.platform.domain.maindata.service.CategoryService;
import cn.weiyisoft.platform.domain.maindata.service.StorehouseService;
import cn.weiyisoft.platform.domain.maindata.service.UnitService;
import cn.weiyisoft.platform.domain.sys.entity.Tenant;
import cn.weiyisoft.platform.domain.sys.service.TenantService;
import cn.weiyisoft.platform.domain.wms.dao.SpuMapper;
import cn.weiyisoft.platform.domain.wms.dto.sku.SkuDto;
import cn.weiyisoft.platform.domain.wms.dto.spu.SpuDto;
import cn.weiyisoft.platform.domain.wms.dto.spu.SpuEditDto;
import cn.weiyisoft.platform.domain.wms.dto.spu.SpuImportDto;
import cn.weiyisoft.platform.domain.wms.dto.spu.SpuQueryDto;
import cn.weiyisoft.platform.domain.wms.entity.Sku;
import cn.weiyisoft.platform.domain.wms.entity.Spu;
import cn.weiyisoft.platform.domain.wms.entity.SpuAttribute;
import cn.weiyisoft.platform.domain.wms.entity.Stockpile;
import com.github.pagehelper.PageHelper;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
* @author lai
* @date 2020-02-20
*/
@Slf4j
@Service
@Transactional
public class SpuService extends AbstractService<Spu> {
    @Autowired
    private SpuMapper spuMapper;

    @Autowired
    private SpuAttributeService spuAttributeService;


    @Autowired
    private SkuService skuService;


    @Autowired
    private RedisService redisService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private TenantService tenantService;

    @Autowired
    private StorehouseService storehouseService;

    @Autowired
    private StockpileService stockpileService;

    @Autowired
    private UnitService unitService;


    @Autowired
    private BrandService brandService;


    @Transactional(readOnly = true)
    public List<SpuDto> list(SpuQueryDto spuQueryDto, PageParameter pageParameter) {
        PageHelper.startPage(pageParameter.getPage(), pageParameter.getSize()).setOrderBy(ParameterUtil.getSort(pageParameter));
        List<SpuDto> list = this.spuMapper.list(spuQueryDto);
        list.forEach(item->{
            List<SkuDto> skuList = this.skuService.findBySpuId(item.getId());

            item.setSkudtos(skuList);
            item.setMixPrice(skuList.stream().map(SkuDto::getRetailPrice).min(BigDecimal::compareTo).get());
            item.setMaxPrice(skuList.stream().map(SkuDto::getRetailPrice).max(BigDecimal::compareTo).get());
        });


        return list;
    }

    @Transactional(readOnly = true)
    public List<SpuDto> list(SpuQueryDto spuQueryDto) {
        return this.spuMapper.list(spuQueryDto);
    }

    public void create(Spu spu, SpuEditDto spuEditDto) {

        setCategory(spu, spuEditDto);


        if (StringUtils.isNotBlank(spu.getGoodsSn())) {
            List<Spu> spuExists = this.findByGoodSn(spu.getGoodsSn(), spu.getTenantId());
            if (CollectionUtils.isNotEmpty(spuExists)) {
                throw new BusException("货号已存在");
            }
        }

        this.save(spu);

        this.handleSkuAndAttribute(spu, spuEditDto, false);
    }

    public SpuDto spuInfo(Long id) {
        Spu spu = this.findById(id);
        if (Objects.isNull(spu)) {
            throw new BusException("商品不存在");
        }
        SpuDto spuDto = SpuDto.convertFrom(spu);
        spuDto.setSkudtos(this.skuService.findBySpuId(id));
        spuDto.setSpuAttributeDtos(this.spuAttributeService.findBySpuId(id));
        spuDto.setCategorys(this.categoryService.getCategoryIds(spu.getCategoryId()));

        return spuDto;
    }

    public void modify(Spu spu, SpuEditDto spuEditDto) {
        setCategory(spu, spuEditDto);

        if (StringUtils.isNotBlank(spu.getGoodsSn())) {
            List<Spu> spus = this.findByGoodSn(spu.getGoodsSn(), spu.getTenantId());

            if (CollectionUtils.isNotEmpty(spus) && spus.size() >= 2) {
                throw new BusException("货号已存在");
            } else if (CollectionUtils.isNotEmpty(spus) && spus.size() == 1) {
                if (!Objects.equals(spu.getId(), spus.get(0).getId())) {
                    throw new BusException("货号已存在");

                }

            }

        }

        this.update(spu);
        handleSkuAndAttribute(spu, spuEditDto, true);


    }

    private void setCategory(Spu spu, SpuEditDto spuEditDto) {
        List<Long> categorys = spuEditDto.getCategorys();
        if (CollectionUtils.isNotEmpty(categorys)) {
            Long categoryId = categorys.get(categorys.size() - 1);
            Category category = this.categoryService.findById(categoryId);
            if (Objects.nonNull(category)) {
                spu.setCategoryId(categoryId);
                spu.setCategoryName(category.getName());
            } else {
                spu.setCategoryId(null);
                spu.setCategoryName(null);
            }

        }
    }

    private void handleSkuAndAttribute(Spu spu, SpuEditDto spuEditDto, boolean isUpdate) {
        // 创建自定义属性列表
        if (isUpdate) {
            this.skuService.deleteBySpuId(spu.getId());
        }

        if (CollectionUtils.isNotEmpty(spuEditDto.getSpuAttributeEditDtos())) {
            List<SpuAttribute> spuAttributes = spuEditDto.getSpuAttributeEditDtos().stream().map(item -> {
                SpuAttribute spuAttribute = item.convertTo();
                spuAttribute.setSpuId(spu.getId());
                spuAttribute.setTenantId(spu.getTenantId());
                return spuAttribute;
            }).collect(Collectors.toList());

            this.spuAttributeService.save(spuAttributes);
        }

        // 创建sku列表
        if (isUpdate) {
            this.spuAttributeService.deleteBySpuId(spu.getId());
        }
        if (CollectionUtils.isNotEmpty(spuEditDto.getSkuEditDtoList())) {
            List<Sku> skus = spuEditDto.getSkuEditDtoList().stream().map(item -> {
                Sku sku = item.convertTo();
                sku.setSpuId(spu.getId());
                // 校验
                sku.setTenantId(spu.getTenantId());
                sku.setGoodsName(spu.getName());
                if (Objects.isNull(item.getSkuSn())) {
                    sku.setSkuSn(this.redisService.genOrderNo(spu.getTenantId(), RedisService.OrderType.SKU_SN));
                }
                return sku;
            }).collect(Collectors.toList());
            this.skuService.save(skus);
            // 更新库存中规格名
            if (CollectionUtils.isNotEmpty(skus)) {
                Set<String> skuSnSet = skus.stream().map(Sku::getSkuSn).collect(Collectors.toSet());
                this.stockpileService.updateSpuInfo(skuSnSet);
            }
        }




    }

    public ImportResultDto<SpuImportDto> importSpu(List<SpuImportDto> dtos, Long tenantId) {
        ImportResultDto<SpuImportDto> resultDto = new ImportResultDto<>();
        List<SpuImportDto> successList = Lists.newArrayList();
        List<SpuImportDto> errorList = Lists.newArrayList();
        resultDto.setError(errorList);
        resultDto.setSuccess(successList);

        dtos = dtos.stream().filter(Objects::nonNull).collect(Collectors.toList());
        Tenant sysTenantEntity = this.tenantService.findById(tenantId);

        for (SpuImportDto dto : dtos) {
            dto.setTenantId(tenantId);
            if (StringUtils.isBlank(dto.getName())) {
                continue;
            }

            // 校验必填
            if (!verify(dto)) {
                errorList.add(dto);
                continue;
            }


            // 校验并填补全非必填项
            if (!verifyAndReplenish(dto, sysTenantEntity)) {
                continue;
            }

            // 保存spu

            Spu spuEntity = null;

            SpuQueryDto spuQueryDto = SpuQueryDto.builder().fullName(dto.getName()).tenantId(tenantId).build();

            List<SpuDto> spuEntities = this.list(spuQueryDto);
            if (CollectionUtils.isNotEmpty(spuEntities)) {
                // spu已存在
                spuEntity = spuEntities.get(0).convertTo();

            } else {
                // spu不存在,新增
                Spu spu = new Spu();
                BeanUtils.copyProperties(dto, spu);
                spu.setFirstPinyin(PinyinUtil.getAllFirstLetter(spu.getName()));
                spu.setIsDeleted(0);
//                spu.setCreateUserName();
                spu.setCreateTime(MyDateUtil.currentTimestamp());
                spu.setFirstPinyin(PinyinUtil.getAllFirstLetter(spu.getName()));
                spu.setFullPinyin(PinyinUtil.getPinYin(spu.getName()));
                // 保存spu
                this.save(spu);
                spuEntity = spu;
            }
            // 保存sku
            Sku skuEntity = new Sku();
            BeanUtils.copyProperties(dto, skuEntity);
            skuEntity.setSpuId(spuEntity.getId());
            skuEntity.setGoodsName(spuEntity.getName());
            skuEntity.setFirstPinyin(PinyinUtil.getAllFirstLetter(StringUtils.trimToEmpty(skuEntity.getSpecification())));
            skuEntity.setFullPinyin(PinyinUtil.getPinYin(StringUtils.trimToEmpty(skuEntity.getSpecification())));
            this.skuService.save(skuEntity);





            // 库存
            Stockpile stockpileEntity = new Stockpile();
            stockpileEntity.setGoodsUnit(dto.getGoodsUnit());
            stockpileEntity.setStorehouseId(dto.getStorehouseId());
            stockpileEntity.setStorehouseName(dto.getStorehouseName());
            stockpileEntity.setSpuId(spuEntity.getId());
            stockpileEntity.setSpecification(dto.getSpecification());
            stockpileEntity.setStock(dto.getQuantity());
//            stockpileEntity.setAvailableQuantity(dto.getQuantity());
//            stockpileEntity.setLockQuantity(BigDecimal.ZERO);
            stockpileEntity.setGoodsSn(spuEntity.getGoodsSn());
            stockpileEntity.setSkuSn(skuEntity.getSkuSn());
            stockpileEntity.setGoodsName(spuEntity.getName());
            stockpileEntity.setTenantId(tenantId);
            stockpileEntity.setCreateTime(MyDateUtil.currentTimestamp());
//            stockpileEntity.setCreateUserName();
            stockpileEntity.setBarcode(skuEntity.getBarcode());

            // 创建
            this.stockpileService.save(stockpileEntity);

            successList.add(dto);


        }

        return resultDto;
    }

    private boolean verifyAndReplenish(SpuImportDto dto, Tenant sysTenantEntity) {
        // 货号
        if (StringUtils.isNotBlank(dto.getGoodsSn())) {
            // 校验货号是否唯一
            List<Spu> spuEntities = this.findByGoodSn(dto.getGoodsSn(), sysTenantEntity.getId());
            if (CollectionUtils.isNotEmpty(spuEntities)) {
                dto.setErrorMsg("货号已存在，请重新输入");
                return false;
            }
        } else {
            dto.setGoodsSn(this.redisService.genOrderNo(sysTenantEntity.getId(), RedisService.OrderType.SPU_SN));

        }
        dto.setSpuSn(this.redisService.genOrderNo(sysTenantEntity.getId(), RedisService.OrderType.SPU_SN));
        dto.setSkuSn(this.redisService.genOrderNo(sysTenantEntity.getId(), RedisService.OrderType.SKU_SN));

        // 条码
        if (StringUtils.isNotBlank(dto.getBarcode())) {
            // 校验条码是否唯一
//            Map<String, Object> condition = Maps.newHashMap();
//            condition.put("barcode", dto.getBarcode());
//            List<SkuEntity> skuEntities = this.skuService.queryList(condition);

            List<Sku> skus = this.skuService.findByBarcode(dto.getBarcode(), sysTenantEntity.getId());

            if (CollectionUtils.isNotEmpty(skus)) {
                dto.setErrorMsg("条码已存在，请重新输入");
                return false;
            }
        } else {
            dto.setBarcode(this.redisService.genOrderNo(sysTenantEntity.getId(), RedisService.OrderType.SKU_SN));
        }

        // 分类
        if (StringUtils.isNotBlank(dto.getCategoryName())) {
            List<Category> categories = this.categoryService.findByName(dto.getCategoryName());


        }




        // 单位
        if (StringUtils.isNotBlank(dto.getGoodsUnit())) {
            // 校验是否存在

            List<UnitDto> unitdtos = this.unitService.list(UnitQueryDto.builder().name(dto.getGoodsUnit()).tenantId(sysTenantEntity.getId()).build());


            if (CollectionUtils.isEmpty(unitdtos)) {
                // 不存在就创建
                Unit unit = new Unit();
                unit.setCreateTime(MyDateUtil.currentTimestamp());
//                unit.setCreateUserName();
//                unit.setDeptId();
//                unit.setFirstPinyin();
//                unit.setFullPinyin();
                unit.setIsDeleted(0);
                unit.setName(dto.getGoodsUnit());
                unit.setSortBy(99);
                unit.setTenantId(sysTenantEntity.getId());

                this.unitService.save(unit);
            }
        }




        // 品牌
        if (StringUtils.isNotBlank(dto.getBrandName())) {
            List<BrandDto> brandEntities = this.brandService.list(BrandQueryDto.builder().name(dto.getBrandName()).build());
            if (CollectionUtils.isEmpty(brandEntities)) {
                Brand brandEntity = new Brand();
                brandEntity.setName(dto.getBrandName());
                this.brandService.save(brandEntity);
                dto.setBrandId(brandEntity.getId());

            } else {
                BrandDto brandDto = brandEntities.get(0);
                dto.setBrandId(brandDto.getId());
                dto.setBrandName(brandDto.getName());
            }
        }


        // 规格

        if (StringUtils.isBlank(dto.getSpecification())) {
            dto.setSpecification("常规");
        }


        /*List<Sku> skus = this.skuService.findByGoodsNameAndSpecification(dto.getName(), dto.getSpecification());

        if (CollectionUtils.isNotEmpty(skus)) {
            dto.setErrorMsg("规格已存在，请重新输入");
            return false;

        }*/

        // 仓库

        if (StringUtils.isBlank(dto.getStorehouseName())) {
            dto.setStorehouseName("总仓");
        }

        if (StringUtils.isNotBlank(dto.getStorehouseName())) {
            // 校验仓库是否存在

            StorehouseQueryDto storehouseQueryDto = StorehouseQueryDto.builder().fullName(dto.getStorehouseName()).tenantId(sysTenantEntity.getId()).build();

            List<StorehouseDto> storehouseDtos = this.storehouseService.list(storehouseQueryDto);


            if (CollectionUtils.isEmpty(storehouseDtos)) {
                Storehouse storehouse = new Storehouse();
                storehouse.setCreateTime(MyDateUtil.currentTimestamp());
                //  storehouse.setCreateUserName();
                storehouse.setName(dto.getStorehouseName());
                storehouse.setSortBy(99);
                storehouse.setStatus(YesOrNo.YES.getYesOrNoInt());
                storehouse.setIsDeleted(YesOrNo.NO.getYesOrNoInt());
                storehouse.setTenantId(sysTenantEntity.getId());
                storehouse.setFirstPinyin(PinyinUtil.getAllFirstLetter(storehouse.getName()));
                storehouse.setFullPinyin(PinyinUtil.getPinYin(storehouse.getName()));
                this.storehouseService.save(storehouse);
                dto.setStorehouseId(storehouse.getId());
            } else {
                // 存在
                dto.setStorehouseId(storehouseDtos.get(0).getId());
            }

        }



        return true;
    }

    private List<Spu> findByGoodSn(String goodsSn, Long tenantId) {
        return this.spuMapper.findByGoodSn(goodsSn, tenantId);
    }

    private boolean verify(SpuImportDto dto) {
        if (org.apache.commons.lang.StringUtils.isBlank(dto.getName())) {
            dto.setErrorMsg("商品名称不允许为空");
            return false;
        }
        if (org.apache.commons.lang.StringUtils.isBlank(dto.getCategoryName())) {
            dto.setErrorMsg("分类不允许为空");
            return false;
        }

        if (org.apache.commons.lang.StringUtils.isBlank(dto.getGoodsUnit())) {
            dto.setErrorMsg("单位不允许为空");
            return false;
        }

//        if (Objects.isNull(dto.getRetailPrice())) {
//            dto.setErrorMsg("售价不允许为空");
//            return false;
//        }
//        if (Objects.isNull(dto.getBuyAvgPrice())) {
//            dto.setErrorMsg("进货价不允许为空");
//            return false;
//        }
//        if (Objects.isNull(dto.getBatchPrice())) {
//            dto.setErrorMsg("批发价不允许为空");
//            return false;
//        }
//        if (Objects.isNull(dto.getQuantity())) {
//            dto.setErrorMsg("库存不允许为空");
//            return false;
//        }


        return true;
    }
}