<template>
  <div class="container">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <!--新增商品数据-->
      <div style="background-color: #fff;">
        <el-row>
          <el-col :span="8">
            <el-form-item label="商品名称" prop="name">
              <el-input :readonly="readOnly" v-model="form.name" placeholder="商品名称" maxlength="20" style="width: 200px"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="单位" prop="goodsUnit">
              <el-input :readonly="readOnly" v-model="form.goodsUnit" placeholder="单位" maxlength="20" clearable @focus="chooseUnit" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="类目" prop="categoryId">
              <el-cascader :disabled="readOnly" v-model="form.categorys" :options="categoryTreeData" :props="setProps" clearable filterable style="width: 250px;"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="8">
            <el-form-item label="品牌" prop="brandId">
              <el-input :readonly="readOnly" v-model="form.brandName" placeholder="品牌" maxlength="20" clearable @focus="chooseBrand" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="货号" prop="goodsSn">
              <el-input :readonly="readOnly" v-model="form.goodsSn" placeholder="货号" maxlength="20" style="width: 200px"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="型号" prop="model">
              <el-input :readonly="readOnly" v-model="form.model" placeholder="型号" maxlength="20" style="width: 250px"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <!--自定义属性-->
          <el-col v-for="(item, index) in form.spuAttributeEditDtos" :span="8" :key="index">
            <el-form-item :label="item.attributeName">
              <el-input v-if="item.attributeType === 0" :readonly="readOnly" v-model="item.textValue" clearable maxlength="50" />
              <el-input v-else-if="item.attributeType === 1" :readonly="readOnly" v-model="item.textValue" :rows="1" type="textarea" maxlength="50"/>
              <el-date-picker v-else-if="item.attributeType === 2" v-model="item.datetimeValue" placeholder="选择日期" format="yyyy 年 MM 月 dd 日" value-format="yyyy-MM-dd HH:mm:ss" style="width: 198px"/>
              <el-input v-else-if="item.attributeType === 3" :readonly="readOnly" v-model="item.amountValue" maxlength="50" />
              <el-input-number v-else-if="item.attributeType === 4" v-model="item.numberValue" size="large"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="备注" prop="remark">
              <el-input :readonly="readOnly" v-model="form.remark" type="textarea" placeholder="备注" maxlength="50" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="商品图片" prop="imgUrl">
              <MediaUpload
                :file.sync="form.imgUrl"
                upload-type="img"
                class="logoUpload"
                tips="上传图片"
              />

            </el-form-item>
          </el-col>
        </el-row>
      </div>
      <!--商品规格，售价-->
      <div style="background-color: #fff;">
        <el-table :header-cell-style="tableHeaderColor" :data="form.skuEditDtoList" size="small" border style="width: 100%;">
          <el-table-column label="规格">
            <template slot-scope="scope">
              <el-form-item :prop="`skuEditDtoList.${scope.$index}.specification`" :rules="rules.specification">
                <el-input :readonly="readOnly" v-model="scope.row.specification" placeholder="规格" maxlength="20" />
              </el-form-item>
            </template>
          </el-table-column>
          <el-table-column prop="barcode" label="条码">
            <template slot-scope="scope">
              <el-form-item>
                <el-input :readonly="readOnly" v-model="scope.row.barcode" placeholder="条码" maxlength="20" />
              </el-form-item>
            </template>
          </el-table-column>
          <el-table-column label="售价(必填)">
            <template slot-scope="scope">
              <el-form-item :prop="`skuEditDtoList.${scope.$index}.retailPrice`" :rules="rules.retailPrice">
                <el-input :readonly="readOnly" v-model="scope.row.retailPrice" oninput ="value=value.replace(/[^0-9.]/g,'')" placeholder="售价" maxlength="20" />
              </el-form-item>
            </template>
          </el-table-column>
          <el-table-column label="进价">
            <template slot-scope="scope">
              <el-form-item :prop="`skuEditDtoList.${scope.$index}.buyPrice`" :rules="rules.numPot2">
                <el-input :readonly="readOnly" v-model="scope.row.buyPrice" oninput ="value=value.replace(/[^0-9.]/g,'')" placeholder="进价" maxlength="20" />
              </el-form-item>
            </template>>
          </el-table-column>
          <el-table-column label="批发价">
            <template slot-scope="scope">
              <el-form-item :prop="`skuEditDtoList.${scope.$index}.batchPrice`" :rules="rules.numPot2">
                <el-input :readonly="readOnly" v-model="scope.row.batchPrice" oninput ="value=value.replace(/[^0-9.]/g,'')" placeholder="批发价" maxlength="20" />
              </el-form-item>
            </template>>
          </el-table-column>
          <el-table-column prop="alertStockThreshold" label="库存预警阈值">
            <template slot-scope="scope">
              <el-form-item>
                <el-input :readonly="readOnly" v-model="scope.row.alertStockThreshold" placeholder="库存预警" maxlength="20" oninput ="value=value.replace(/[^0-9]/g,'')"/>
              </el-form-item>
            </template>>
          </el-table-column>
          <el-table-column v-if="weight" prop="weight" label="重量">
            <template slot-scope="scope">
              <el-form-item>
                <el-input :readonly="readOnly" v-model="scope.row.weight" placeholder="重量" maxlength="20" />
              </el-form-item>
            </template>>
          </el-table-column>
          <el-table-column v-if="specifications" prop="price" label="操作" width="120">
            <template slot-scope="scope" style="border: 1px solid red">
              <el-button
                v-if="!readOnly"
                size="mini"
                type="primary"
                icon="el-icon-plus"
                circle
                @click.native.prevent="addSku(scope.$index, scope.row)"/>
              <el-button
                v-if="form.skuEditDtoList.length != 1 && !readOnly"
                size="mini"
                type="info"
                style="margin-left: 0;"
                icon="el-icon-minus"
                circle
                @click.native.prevent="deleteSku(scope.$index)"/>
              <el-button v-if="readOnly" size="mini" type="primary" @click="goCodeDialog(scope.$index)">打印条码</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </el-form>
    <!--选择单位-->
    <slectUnit ref="slectUnit" :sup_this="this"/>
    <!--选择品牌-->
    <slectBrand ref="slectBrand" :sup_this="this"/>
    <div class="footer-btn">
      <el-button v-if="!readOnly" type="success" size="mini" @click="submit">提交</el-button>
      <el-button type="info" size="mini" @click="goBack">返回</el-button>
    </div>

    <!--打印条码弹框-->
    <el-dialog :append-to-body="true" :visible.sync="codeDialog" :close-on-click-modal="false" title="打印条形码" width="600px">
      <div style="font-size: 18px">
        <el-row>
          <el-col :span="12">
            <span>商品名：{{ form.name }}</span>
          </el-col>
          <el-col :span="12">
            <span>规格：{{ form.skuEditDtoList[codeIndex].specification }}</span>
          </el-col>
        </el-row>
        <el-row style="margin-top: 20px;">
          <el-col :span="12">
            <span>条码：{{ form.skuEditDtoList[codeIndex].barcode }}</span>
          </el-col>
          <el-col :span="12">
            <span>单位：{{ form.goodsUnit }}</span>
          </el-col>
        </el-row>
        <!--        <el-row style="margin-top: 20px;">-->
        <!--          <el-col :span="24">-->
        <!--            <span>换算：12个1箱</span>-->
        <!--          </el-col>-->
        <!--        </el-row>-->
        <div class="footer-btn">
          <el-button size="mini" type="success" @click="goPrint(printTotal, form.name, form.skuEditDtoList[codeIndex].barcode)">打印条码</el-button>
          <span>默认打印数量：</span><el-input v-model="printTotal" type="text" size="mini" maxlength="1" style="width: 60px"/>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import MediaUpload from '@/components/Upload/MediaUpload'
import { info, add, edit } from '@/api/wms/spu'
import { tree as categoryTree } from '@/api/maindata/category'
import { getSpecialConfigDto, getspuAttributeConfigDto } from '@/api/sys/config'

import globalRules from '@/utils/rules'
import slectUnit from '../../spu/slectUnit/index'
import slectBrand from '../../spu/slectBrand/index'
export default {
  name: 'Index',
  components: { MediaUpload, slectUnit, slectBrand },
  data() {
    return {
      data: [], categoryTreeData: [], readOnly: false, weight: '', attributeName: '', attributeType: '', attributeData: [], specifications: true,
      codeDialog: false, printTotal: 1, codeIndex: 0,
      setProps: {// 类目子选择
        value: 'id',
        label: 'name',
        children: 'children'
      },
      form: {// 商品详情表单
        id: '',
        name: '',
        goodsUnit: '',
        categoryId: '',
        categoryName: '',
        categorys: [],
        brandId: '',
        brandName: '',
        goodsSn: '',
        model: '',
        channel: '',
        imgUrl: '',
        remark: '',
        skuEditDtoList: [{
          barcode: '',
          batchPrice: '',
          buyPrice: '',
          retailPrice: '',
          specification: '',
          weight: '',
          alertStockThreshold: null
        }],
        spuAttributeEditDtos: [{
          amountValue: '',
          attributeDefId: '',
          attributeName: '',
          datetimeValue: '',
          id: '',
          numberValue: 0,
          textValue: ''
        }]
      },
      rules: {
        ...globalRules,
        name: [
          { required: true, message: '请输入商品名称', trigger: 'blur' }
        ],
        retailPrice: [
          { required: true, message: '请输入售价', trigger: 'blur' }
        ],
        specification: [
          { required: true, message: '请输入规格名', trigger: 'blur' }
        ]
      }
    }
  },
  created() {
    if (this.$route.query.readOnly) {
      this.readOnly = true
    }
    this.form.id = this.$route.query.id
    if (this.form.id) {
      this.getInfo()
    } else {
      this.getSpuAttributeConfigData()
    }
    this.getSpecialConfigData()
    this.getCategoryTree()
  },
  methods: {
    // 商品详情
    getInfo() {
      info({ page: 1, size: 10, id: this.form.id }).then(res => {
        this.form.name = res.name
        this.form.goodsUnit = res.goodsUnit
        this.form.categorys = res.categorys
        this.form.brandName = res.brandName
        this.form.goodsSn = res.goodsSn
        this.form.model = res.model
        this.form.remark = res.remark
        this.form.imgUrl = res.imgUrl
        this.form.skuEditDtoList = res.skudtos
        this.form.spuAttributeEditDtos = res.spuAttributeDtos
      })
    },
    // 请求商品自定义属性配置
    getSpuAttributeConfigData() {
      getspuAttributeConfigDto({}).then(res => {
        this.form.spuAttributeEditDtos = res.map(item => ({ ...item, textValue: '', datetimeValue: null, amountValue: 0.00, numberValue: null }))
        console.log(this.form.spuAttributeEditDtos)
      })
    },
    // 请求个性化配置
    getSpecialConfigData() {
      getSpecialConfigDto({ page: 1, size: 10 }).then(res => {
        this.weight = res.enableWeight
        this.specifications = res.isMultiSku
        console.log(this.weight)
      })
    },
    // 请求类目树
    getCategoryTree() {
      console.log(this.id)
      categoryTree({ page: 1, size: 10 }).then(res => {
        this.categoryTreeData = res.list
      })
    },
    // 判断是否有id进行新增或者编辑
    submit() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          if (this.form.id) {
            // 修改
            this.goEdit()
          } else {
            // 新增
            this.goAdd()
          }
        } else {
          this.$notify({
            title: '请校验数据是否埴写完整',
            type: 'error',
            duration: 2500
          })
          return false
        }
      })
    },
    // 新增
    goAdd() {
      add(this.form).then(res => {
        this.$message({
          message: '新增成功',
          type: 'success'
        })
        this.resetFrom()
      }).catch(err => {
        this.$message.error('新增失败')
        console.log(err)
      })
    },
    // 编辑
    goEdit() {
      edit(this.form).then(res => {
        this.$message({
          message: '编辑成功',
          type: 'success'
        })
      }).catch(err => {
        this.$message.error('编辑失败')
        console.log(err)
      })
    },
    goBack() {
      this.$myUtils.closeCurrentTabAndGoTo(this)
    },
    // 插入一行规格row
    addSku(index, row) {
      this.form.skuEditDtoList.splice(index + 1, 0, { barcode: '', batchPrice: '', buyPrice: '', retailPrice: '', specification: '', weight: '' })
      console.log(this.form.skuEditDtoList)
    },
    // 删除一行规格row
    deleteSku(index) {
      if (this.form.skuEditDtoList.length === 1 && !this.form.skuEditDtoList[0]) {
        alert('不允许移除')
        return
      }
      this.form.skuEditDtoList.splice(index, 1)
    },
    // 选择单位方法
    chooseUnit() {
      if (this.readOnly) {
        this.$refs.slectUnit.dialog = false
      } else {
        this.$refs.slectUnit.dialog = true
      }
    },
    // 选择品牌方法
    chooseBrand() {
      if (this.readOnly) {
        this.$refs.slectBrand.dialog = false
      } else {
        this.$refs.slectBrand.dialog = true
      }
    },
    // table售价单元格样式
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (columnIndex === 2) {
        return 'color:red'
      }
    },
    // 打印条形码明细
    goCodeDialog(index) {
      if (this.form.skuEditDtoList[index].barcode) {
        this.codeDialog = true
        this.codeIndex = index
      } else {
        this.$myErrorNotify('请在编辑填写条码')
      }
    },
    // 去打印
    goPrint(printTotal, goodsName, barcode) {
      this.$router.push(`/printBarCode?goodsName=${goodsName}&barcode=${barcode}&printTotal=${printTotal}`)
    },
    // 清除表单
    resetFrom() {
      this.form.id = ''
      this.form.name = ''
      this.form.goodsUnit = ''
      this.form.categoryId = ''
      this.form.categoryName = ''
      this.form.categorys = []
      this.form.brandId = ''
      this.form.brandName = ''
      this.form.goodsSn = ''
      this.form.model = ''
      this.form.channel = ''
      this.form.imgUrl = ''
      this.form.remark = ''
      this.form.isDeleted = ''
      this.form.firstPinyin = ''
      this.form.fullPinyin = ''
      this.form.updateTime = ''
      this.form.createUserName = ''
      this.form.updateUserName = ''
      this.form.deptId = ''
      this.form.skuEditDtoList = [{
        barcode: '',
        batchPrice: '',
        buyPrice: '',
        retailPrice: '',
        specification: '',
        weight: ''
      }]
      for (var item of this.form.spuAttributeEditDtos) {
        item.id = ''
        item.amountValue = ''
        item.attributeDefId = ''
        item.datetimeValue = ''
        item.id = ''
        item.numberValue = 0
        item.textValue = ''
      }
    }
  }
}
</script>

<style scoped>
 .container {
   padding: 20px 10px 0 20px;
   background-color: #fff;
 }
  .footer-btn {
    margin-top: 20px;
    text-align: center;
  }
</style>
