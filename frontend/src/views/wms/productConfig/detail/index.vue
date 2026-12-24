<template>
  <div class="container">
    <!--选择商品spu-->
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <div class="head-container">
        <el-form-item label="商品" prop="spuId">
          <el-input v-model="form.goodsName" :readonly="readOnly" placeholder="商品名称" maxlength="20" style="width: 200px" clearable @focus="chooseStore"/>
        </el-form-item>
        <el-form-item label="规格" prop="specification">
          <el-select v-model="form.specification" placeholder="请选择" @change="getStoreSkuSn">
            <el-option v-for="item in storeSpecData" :key="item.skuSn" :label="item.specification" :value="item.specification"/>
          </el-select>
        </el-form-item>
        <el-form-item label="单位" prop="goodsUnit">
          <el-input v-model="form.goodsUnit" :readonly="readOnly" placeholder="商品名称" maxlength="20" style="width: 200px"/>
        </el-form-item>
      </div>
      <!--配方选择sku-->
      <el-table :data="form.productConfigItemEditDtoList" size="small" border style="width: 100%;margin-top: 20px">
        <el-table-column type="selection" align="center" />
        <el-table-column type="index" label="序号" align="center" />
        <el-table-column label="原材料名称">
          <template slot-scope="scope">
            <el-form-item>
              <el-input :readonly="readOnly" v-model="scope.row.goodsName" placeholder="原材料名称" maxlength="20" @focus="chooseSku(scope.$index)"/>
            </el-form-item>
          </template>
        </el-table-column>
        <el-table-column prop="barcode" label="标准数量">
          <template slot-scope="scope">
            <el-form-item>
              <el-input :readonly="readOnly" v-model="scope.row.quantity" onkeyup="this.value = this.value.replace(/[^\d.]/g,'');" placeholder="标准数量" maxlength="20" />
            </el-form-item>
          </template>
        </el-table-column>
        <el-table-column label="生产工艺">
          <template slot-scope="scope">
            <el-form-item>
              <el-input :readonly="readOnly" v-model="scope.row.technology	" placeholder="生产工艺" maxlength="20" />
            </el-form-item>
          </template>
        </el-table-column>
        <el-table-column label="单位">
          <template slot-scope="scope">
            <el-form-item>
              <el-input :readonly="readOnly" v-model="scope.row.goodsUnit	" placeholder="单位" maxlength="20" />
            </el-form-item>
          </template>
        </el-table-column>
        <el-table-column label="规格">
          <template slot-scope="scope">
            <el-form-item>
              <el-select v-model="scope.row.specification" placeholder="请选择" @change="getRawSkuSn" @focus="chooseSkusn(scope.$index)">
                <el-option v-for="item in rawSpecsData" :key="item.skuSn" :label="item.specification" :value="item.specification"/>
              </el-select>
            </el-form-item>
          </template>
        </el-table-column>
        <el-table-column prop="price" label="操作" width="120">
          <template slot-scope="scope" style="border: 1px solid red">
            <el-button
              size="mini"
              type="primary"
              icon="el-icon-plus"
              circle
              @click.native.prevent="addSku(scope.$index, scope.row)"/>
            <el-button
              v-if="form.productConfigItemEditDtoList.length != 1"
              size="mini"
              type="info"
              style="margin-left: 0;"
              icon="el-icon-minus"
              circle
              @click.native.prevent="deleteSku(scope.$index)"/>
          </template>
        </el-table-column>
      </el-table>
      <div class="footer-btn">
        <el-button v-if="!readOnly" type="success" @click="submit">提交</el-button>
        <el-button type="info" @click="goBack">返回</el-button>
        <el-button v-if="!readOnly" type="info" @click="resetting">重置</el-button>
      </div>
    </el-form>
    <!--选择商品-->
    <slectStore ref="slectStore" :sup_this="this"/>
    <!--选择原材料-->
    <selectSkudtos ref="selectSkudtos" :sup_this="this"/>
  </div>
</template>

<script>
import { add, edit, info } from '@/api/wms/productConfig'

import slectStore from '../../productConfig/selectStore/index'
import selectSkudtos from '../../productConfig/selectSkudtos/index'
export default {
  name: 'Index',
  components: { slectStore, selectSkudtos },
  data() {
    return {
      readOnly: false, rawSpecsData: [], storeSpecData: [], skuIndex: '',
      form: {
        id: '',
        goodsName: '',
        goodsUnit: '',
        spuId: '',
        skuSn: '',
        specification: '',
        productConfigItemEditDtoList: [{
          goodsUnit: '',
          quantity: '',
          specification: '',
          spuId: '',
          technology: '',
          goodsName: '',
          skuSn: ''
        }]
      },
      rules: {}
    }
  },
  created() {
    this.form.id = this.$route.query.id
    if (this.$route.query.productReadOnly) {
      this.readOnly = true
    }
    if (this.form.id) {
      this.getInfo()
    }
  },
  methods: {
    // 商品规格选择
    getStoreSkuSn(data) {
      const selectStoreSku = this.storeSpecData.find(item => item.specification === data)
      if (selectStoreSku) {
        this.form.skuSn = selectStoreSku.skuSn
      }
    },
    chooseSkusn(index) {
      this.skuIndex = index
    },
    // 原材料规格选择
    getRawSkuSn(data) {
      const selectSpesSku = this.rawSpecsData.find(item => item.specification === data)
      if (selectSpesSku) {
        this.form.productConfigItemEditDtoList[this.skuIndex].skuSn = selectSpesSku.skuSn
      }
    },
    // 商品详情
    getInfo() {
      info({ page: 1, size: 10, id: this.form.id }).then(res => {
        this.form.goodsName = res.goodsName
        this.form.goodsUnit = res.goodsUnit
        this.form.spuId = res.spuId
        this.form.skuSn = res.skuSn
        this.form.specification = res.specification
        this.form.productConfigItemEditDtoList = res.productConfigItemDtos
      })
    },
    // 判断是否有id进行新增或者编辑
    submit() {
      if (this.form.id) {
        this.goEdit()
      } else {
        this.goAdd()
      }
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
    // 新增
    goAdd() {
      add(this.form).then(res => {
        this.$message({
          message: '新增成功',
          type: 'success'
        })
        this.resetting()
      }).catch(err => {
        this.$message.error('新增失败')
        console.log(err)
      })
    },
    // 选择品牌方法
    chooseStore() {
      this.$refs.slectStore.dialog = true
    },
    chooseSku(index) {
      if (this.readOnly) {
        this.$refs.selectSkudtos.dialog = false
      } else {
        this.$refs.selectSkudtos.dialog = true
        this.$refs.selectSkudtos.index = index
      }
    },
    // 插入一行规格row
    addSku(index, row) {
      this.form.productConfigItemEditDtoList.splice(index + 1, 0, { goodsUnit: '', quantity: '', specification: '', spuId: '', technology: '', goodsName: '' })
      console.log(this.form.productConfigItemEditDtoList)
    },
    // 删除一行规格row
    deleteSku(index) {
      if (this.form.productConfigItemEditDtoList.length === 1 && !this.form.productConfigItemEditDtoList[0]) {
        alert('不允许移除')
        return
      }
      this.form.productConfigItemEditDtoList.splice(index, 1)
    },
    // 返回
    goBack() {
      this.$router.go(-1)
    },
    // 重置
    resetting() {
      this.form = {
        id: '',
        goodsName: '',
        goodsUnit: '',
        spuId: '',
        skuSn: '',
        specification: '',
        productConfigItemEditDtoList: [{
          goodsUnit: '',
          quantity: '',
          specification: '',
          spuId: '',
          technology: '',
          goodsName: '',
          skuSn: ''
        }]
      }
    }
  }
}
</script>

<style scoped>
.head-container {
  display: flex;
  padding: 20px 0 0 0;
  background-color: #fff;
}
  .footer-btn {
    margin-top: 20px;
    text-align: center;
  }
</style>
