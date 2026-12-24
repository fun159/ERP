<template>
  <div class="container">
    <div v-if="tenantId === '' && isSuperTenant()">
      <div class="my-code">点击左侧商户查看详情</div>
    </div>
    <div v-else>
      <el-tabs type="border-card">
        <!--个性化配置-->
        <el-tab-pane label="个性化配置">
          <el-form v-loading="loading" ref="form" :model="specialConfigDto" :inline="true" size="small" style="min-height:300px;" label-width="150px">
            <el-row>
              <el-col :span="8">
                <el-form-item label="是否多仓库" prop="isMultiStorehouse">
                  <el-switch v-model="specialConfigDto.isMultiStorehouse" active-color="#13ce66" inactive-color="#ff4949"/>
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="是否多规格" prop="isMultiSku">
                  <el-switch v-model="specialConfigDto.isMultiSku" active-color="#13ce66" inactive-color="#ff4949"/>
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="是否启用重量属性" prop="enableWeight">
                  <el-switch v-model="specialConfigDto.enableWeight" active-color="#13ce66" inactive-color="#ff4949"/>
                </el-form-item>
              </el-col>
            </el-row>
            <el-row>
              <el-col :span="8">
                <el-form-item label="是否启用超库存出库" prop="enableOverstockDelivery">
                  <el-switch v-model="specialConfigDto.enableOverstockDelivery" active-color="#13ce66" inactive-color="#ff4949"/>
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="启用批次号" prop="enableBatchSn">
                  <el-switch v-model="specialConfigDto.enableBatchSn" active-color="#13ce66" inactive-color="#ff4949"/>
                </el-form-item>
              </el-col>
              <el-col :span="8">
                <el-form-item label="是否多单位" prop="isMultiUnit">
                  <el-switch v-model="specialConfigDto.isMultiUnit" active-color="#13ce66" inactive-color="#ff4949"/>
                </el-form-item>
              </el-col>
            </el-row>
            <el-row>
              <el-col>
                <el-form-item label="库存成本计算方式" prop="stockCostCalType">
                  <el-select v-model="specialConfigDto.stockCostCalType" placeholder="请选择">
                    <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value"/>
                  </el-select>
                </el-form-item>
              </el-col>
            </el-row>
            <div class="footer-btn" style="text-align: center">
              <el-button v-if="checkPermission(['ADMIN', 'CONFIG_ADD', 'CONFIG_EDIT'])" type="success" @click="special()">保存</el-button>
            </div>
          </el-form>
        </el-tab-pane>
        <!--OSS配置-->
        <el-tab-pane label="oss配置">
          <el-form v-loading="loading" ref="form" :model="ossConfigDto" :inline="true" style="min-height:300px;" size="small" label-width="120px">
            <el-row>
              <el-col :span="12">
                <el-form-item label="endpoint" prop="endpoint">
                  <el-input v-model="ossConfigDto.endpoint" placeholder="endpoint" maxlength="20" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="endpoint" prop="accessKeyId">
                  <el-input v-model="ossConfigDto.accessKeyId" placeholder="accessKeyId" maxlength="20" />
                </el-form-item>
              </el-col>
            </el-row>
            <el-row>
              <el-col :span="12">
                <el-form-item label="bucket" prop="bucket">
                  <el-input v-model="ossConfigDto.bucket" placeholder="bucket" maxlength="20" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="accessKeySecret" prop="accessKeySecret">
                  <el-input v-model="ossConfigDto.accessKeySecret" placeholder="accessKeySecret" maxlength="20" />
                </el-form-item>
              </el-col>
            </el-row>
            <el-row>
              <el-col :span="12">
                <el-form-item label="domain" prop="domain">
                  <el-input v-model="ossConfigDto.domain" placeholder="domain" maxlength="20" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="储存文件夹" prop="ossPrefix">
                  <el-input v-model="ossConfigDto.ossPrefix" placeholder="ossPrefix" maxlength="20" />
                </el-form-item>
              </el-col>
            </el-row>
            <div class="footer-btn" style="text-align: center">
              <el-button type="success" @click="oss">保存</el-button>
            </div>
          </el-form>
        </el-tab-pane>
        <!--小程序配置-->
        <el-tab-pane label="小程序配置">
          <el-form v-loading="loading" ref="form" :model="mpConfigDto" :inline="true" style="min-height:300px;" size="small" label-width="120px">
            <el-row>
              <el-col :span="12">
                <el-form-item label="appId" prop="appId">
                  <el-input v-model="mpConfigDto.appId" placeholder="appId" maxlength="20" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="secret" prop="secret">
                  <el-input v-model="mpConfigDto.secret" placeholder="secret" />
                </el-form-item>
              </el-col>
            </el-row>
            <div class="footer-btn" style="text-align: center">
              <el-button type="success" @click="mp">保存</el-button>
            </div>
          </el-form>
        </el-tab-pane>
        <!--短信配置-->
        <el-tab-pane label="短信配置">
          <el-form v-loading="loading" ref="form" :model="smsConfigDto" :inline="true" size="small" style="min-height:300px;" label-width="130px">
            <el-row>
              <el-col :span="12">
                <el-form-item label="smsRegionId" prop="smsRegionId">
                  <el-input v-model="smsConfigDto.smsRegionId" placeholder="smsRegionId" maxlength="20" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="smsAccessKeyId" prop="smsAccessKeyId">
                  <el-input v-model="smsConfigDto.smsAccessKeyId" placeholder="smsAccessKeyId" maxlength="20" />
                </el-form-item>
              </el-col>
            </el-row>
            <el-row>
              <el-col :span="12">
                <el-form-item label="smsSecret" prop="smsSecret">
                  <el-input v-model="smsConfigDto.smsSecret" placeholder="smsSecret" maxlength="20" />
                </el-form-item>
              </el-col>
              <el-col :span="12">
                <el-form-item label="smsSignName" prop="smsSignName">
                  <el-input v-model="smsConfigDto.smsSignName" placeholder="smsSignName" maxlength="20" />
                </el-form-item>
              </el-col>
            </el-row>
            <el-row>
              <el-col>
                <el-form-item label="商品注册短信模板" prop="tenantRegTemplateCode">
                  <el-input v-model="smsConfigDto.tenantRegTemplateCode" type="textarea" placeholder="商品注册短信模板" maxlength="20" style="width: 525px"/>
                </el-form-item>
              </el-col>
            </el-row>
            <el-row>
              <el-col>
                <el-form-item label="忘记密码短信模板" prop="forgetPassTemplateCode">
                  <el-input v-model="smsConfigDto.forgetPassTemplateCode" type="textarea" placeholder="忘记密码短信模板" maxlength="20" style="width: 525px"/>
                </el-form-item>
              </el-col>
            </el-row>
            <div class="footer-btn" style="text-align: center">
              <el-button type="success" @click="sms">保存</el-button>
            </div>
          </el-form>
        </el-tab-pane>
        <!--商品自定义属性配置-->
        <el-tab-pane label="商品自定义属性配置">
          <div v-for="(item, index) in spuAttributeConfigList" :key="index" class="addbox">
            <el-form v-loading="loading" ref="form" :model="spuAttributeConfigList[index]" :inline="true" size="small" label-width="120px">
              <el-form-item label="属性名称" prop="attributeName">
                <el-input v-model="item.attributeName" placeholder="属性名称" maxlength="20" clearable @clear="cleanName(index)"/>
              </el-form-item>
              <el-form-item label="属性类型" prop="attributeType">
                <el-select v-model="item.attributeType" placeholder="请选择" clearable @clear="cleanType(index)">
                  <el-option v-for="item in spuOptions" :key="item.value" :label="item.label" :value="item.value" />
                </el-select>
              </el-form-item>
              <i class="el-icon-circle-plus" style="margin-top: 7px" @click="add"/>
              <i v-if="index > 0" class="el-icon-remove-outline" style="margin-top: 7px" @click="del(index)"/>
            </el-form>
          </div>
          <div class="footer-btn" style="text-align: center">
            <el-button type="success" @click="spu">保存</el-button>
          </div>
        </el-tab-pane>
      </el-tabs>
    </div>
  </div>
</template>

<script>
import checkPermission from '@/utils/permission'
import isSuperTenant from '@/utils/superTenant'
import { add, list, edit } from '@/api/sys/config'
export default {
  name: 'Index',
  data() {
    return {
      tenantId: '', status: 1, remark: '', configKey: '', configObj: [], loading: false,
      options: [{
        value: 0,
        label: '普通'
      }, {
        value: 1,
        label: '移动平均'
      }],
      spuOptions: [{
        value: 0,
        label: '文本'
      }, {
        value: 1,
        label: 'textarea'
      }, {
        value: 2,
        label: '日期'
      }, {
        value: 3,
        label: '金额'
      }, {
        value: 4,
        label: '数字'
      }],
      // 个性化配置
      specialConfigDto: {
        isMultiStorehouse: false,
        isMultiSku: false,
        enableWeight: false,
        isMultiUnit: false,
        enableOverstockDelivery: false,
        enableBatchSn: false,
        stockCostCalType: 0
      },
      // oss配制
      ossConfigDto: {
        accessKeyId: '',
        accessKeySecret: '',
        bucket: '',
        domain: '',
        endpoint: '',
        ossPrefix: ''
      },
      // 小程序配置
      mpConfigDto: {
        appId: '',
        secret: ''
      },
      // 短信配置
      smsConfigDto: {
        smsAccessKeyId: '',
        smsRegionId: '',
        smsSecret: '',
        smsSignName: '',
        tenantRegTemplateCode: '',
        forgetPassTemplateCode: ''
      },
      // 商品自定义属性
      spuAttributeConfigList: [{
        attributeName: '',
        attributeType: null
      }],
      rules: {
        attributeName: [
          { required: true, message: '请输入属性名称', trigger: 'blur' }
        ],
        attributeType: [
          { required: true, message: '请选择属性类型', trigger: 'change' }
        ]
      }
    }
  },
  created() {
    console.log(isSuperTenant)
    if (!isSuperTenant()) {
      this.getConfigList()
    }
  },
  methods: {
    checkPermission,
    isSuperTenant,
    // 个性化配置保存
    special() {
      this.configKey = 'SPECIAL_CONF'
      const specialValue = JSON.stringify(this.specialConfigDto)
      if (!this.specialConfigDto.id) {
        this.goAdd(specialValue)
        this.$message({
          message: '新增成功',
          type: 'success'
        })
      } else {
        this.goEdit(specialValue, this.specialConfigDto.id)
        this.$message({
          message: '修改成功',
          type: 'success'
        })
      }
      setTimeout(() => {
        this.getConfigList(this.tenantId)
      }, 400)
    },
    // OSS配置保存
    oss() {
      this.configKey = 'OSS_CONF'
      const ossValue = JSON.stringify(this.ossConfigDto)
      if (!this.ossConfigDto.id) {
        this.goAdd(ossValue)
        this.$message({
          message: '新增成功',
          type: 'success'
        })
      } else {
        this.goEdit(ossValue, this.ossConfigDto.id)
        this.$message({
          message: '修改成功',
          type: 'success'
        })
      }
      setTimeout(() => {
        this.getConfigList(this.tenantId)
      }, 400)
    },
    // 小程序配置保存
    mp() {
      this.configKey = 'MP_CONF'
      const mpValue = JSON.stringify(this.mpConfigDto)
      if (!this.mpConfigDto.id) {
        this.goAdd(mpValue)
        this.$message({
          message: '新增成功',
          type: 'success'
        })
      } else {
        this.goEdit(mpValue, this.mpConfigDto.id)
        this.$message({
          message: '修改成功',
          type: 'success'
        })
      }
      setTimeout(() => {
        this.getConfigList(this.tenantId)
      }, 400)
    },
    // 短信配置保存
    sms() {
      this.configKey = 'SMS_CONF'
      const smsValue = JSON.stringify(this.smsConfigDto)
      if (!this.smsConfigDto.id) {
        this.goAdd(smsValue)
        this.$message({
          message: '新增成功',
          type: 'success'
        })
      } else {
        this.goEdit(smsValue, this.smsConfigDto.id)
        this.$message({
          message: '修改成功',
          type: 'success'
        })
      }
      setTimeout(() => {
        this.getConfigList(this.tenantId)
      }, 400)
    },
    // 商品自定义属性
    spu() {
      this.configKey = 'SPU_ATTRIBUTE_COF'
      const configVal = this.spuAttributeConfigList.filter(item => {
        return item.attributeName && item.attributeType
      })
      console.log(configVal)
      const spuValue = JSON.stringify(configVal)
      if (!this.spuAttributeConfigList.id) {
        this.goAdd(spuValue)
        this.$message({
          message: '新增成功',
          type: 'success'
        })
      } else {
        this.goEdit(spuValue, this.spuAttributeConfigList.id)
        this.$message({
          message: '修改成功',
          type: 'success'
        })
      }
      setTimeout(() => {
        this.getConfigList(this.tenantId)
      }, 400)
    },
    cleanName(index) {
      this.spuAttributeConfigList[index].attributeName = null
    },
    cleanType(index) {
      this.spuAttributeConfigList[index].attributeType = null
    },
    getConfigList(tenantId) {
      this.loading = true
      this.clearFrom()
      list({ page: 1, size: 10, tenantId: tenantId }).then(res => {
        if (res.list && res.list.length) {
          res.list.forEach(item => {
            if (item.configKey === 'SPECIAL_CONF') {
              this.specialConfigDto = item.specialConfigDto
              this.specialConfigDto.id = item.id
            } else if (item.configKey === 'OSS_CONF') {
              this.ossConfigDto = item.ossConfigDto
              this.ossConfigDto.id = item.id
            } else if (item.configKey === 'MP_CONF') {
              this.mpConfigDto = item.mpConfigDto
              this.mpConfigDto.id = item.id
            } else if (item.configKey === 'SMS_CONF') {
              this.smsConfigDto = item.smsConfigDto
              this.smsConfigDto.id = item.id
            } else if (item.configKey === 'SPU_ATTRIBUTE_COF') {
              this.spuAttributeConfigList = item.spuAttributeConfigDtoList
              if (!this.spuAttributeConfigList.length) {
                this.spuAttributeConfigList = [{
                  attributeName: '',
                  attributeType: null
                }]
              }
              this.spuAttributeConfigList.id = item.id
            }
          })
        }
      })
      this.loading = false
    },
    // 新增
    goAdd(value) {
      add({ tenantId: this.tenantId, status: this.status, remark: this.remark, configKey: this.configKey, value: value }).then(res => {})
    },
    // 修改
    goEdit(value, id) {
      edit({ tenantId: this.tenantId, status: this.status, remark: this.remark, configKey: this.configKey, value: value, id }).then(res => {})
    },
    // 清表单
    clearFrom() {
      this.id = ''
      this.specialConfigDto.isMultiStorehouse = false
      this.specialConfigDto.isMultiSku = false
      this.specialConfigDto.enableWeight = false
      this.specialConfigDto.isMultiUnit = false
      this.specialConfigDto.enableOverstockDelivery = false
      this.specialConfigDto.enableBatchSn = false
      this.specialConfigDto.stockCostCalType = 0
      this.ossConfigDto.accessKeyId = ''
      this.ossConfigDto.accessKeySecret = ''
      this.ossConfigDto.bucket = ''
      this.ossConfigDto.domain = ''
      this.ossConfigDto.endpoint = ''
      this.ossConfigDto.ossPrefix = ''
      this.mpConfigDto.appId = ''
      this.mpConfigDto.secret = ''
      this.smsConfigDto.forgetPassTemplateCode = ''
      this.smsConfigDto.smsAccessKeyId = ''
      this.smsConfigDto.smsRegionId = ''
      this.smsConfigDto.smsSecret = ''
      this.smsConfigDto.smsSignName = ''
      this.smsConfigDto.tenantRegTemplateCode = ''
      this.spuAttributeConfigList = [{
        attributeName: '',
        attributeType: null
      }]
    },
    // 商品自定义属性新增DOM
    add() {
      this.spuAttributeConfigList.push({ attributeName: null, attributeType: null })
      console.log(this.spuAttributeConfigList)
    },
    del(index) {
      this.spuAttributeConfigList.splice(index, 1)
    }
  }
}
</script>

<style scoped>

</style>
