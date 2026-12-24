<template>
  <div class="container">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="120px">
      <el-row :gutter="10">
        <el-col :span="8">
          <el-form-item label="年月份" prop="monthAndYearStr">
            <el-date-picker v-if="!readOnly" v-model="form.monthAndYearStr" type="month" format="yyyy-MM" value-format="yyyy-MM" placeholder="选择日期"/>
            <span v-else>{{ form.monthAndYearStr }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="名称" prop="name">
            <el-input v-if="!readOnly" v-model="form.name"/>
            <span v-else>{{ form.name }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="合同" prop="contractName">
            <el-input v-if="!readOnly" v-model="form.contractName" @focus="openRentContractDialog"/>
            <span v-else>{{ form.contractName }}</span>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row :gutter="10">
        <el-col :span="8">
          <el-form-item label="租金" prop="rentAmount">
            <el-input v-if="!readOnly" v-model="form.rentAmount" onkeyup="this.value = this.value.replace(/[^\d.]/g,'');"/>
            <span v-else>{{ form.rentAmount }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="水费" prop="warterFee">
            <el-input v-if="!readOnly" v-model="form.warterFee" onkeyup="this.value = this.value.replace(/[^\d.]/g,'');"/>
            <span v-else>{{ form.warterFee }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="电费" prop="electricityFee">
            <el-input v-if="!readOnly" v-model="form.electricityFee" onkeyup="this.value = this.value.replace(/[^\d.]/g,'');"/>
            <span v-else>{{ form.electricityFee }}</span>
          </el-form-item>
        </el-col>

        <el-col :span="8">
          <el-form-item label="热水费" prop="hotWaterFee">
            <el-input v-if="!readOnly" v-model="form.hotWaterFee" onkeyup="this.value = this.value.replace(/[^\d.]/g,'');"/>
            <span v-else>{{ form.hotWaterFee }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="税金" prop="taxFee">
            <el-input v-if="!readOnly" v-model="form.taxFee" onkeyup="this.value = this.value.replace(/[^\d.]/g,'');"/>
            <span v-else>{{ form.taxFee }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="物业管理费" prop="managerFee">
            <el-input v-if="!readOnly" v-model="form.managerFee" onkeyup="this.value = this.value.replace(/[^\d.]/g,'');"/>
            <span v-else>{{ form.managerFee }}</span>
          </el-form-item>
        </el-col>

      </el-row>
      <el-row :gutter="10">
        <el-col :span="8">
          <el-form-item label="缴费日期" prop="payTime">
            <el-date-picker v-if="!readOnly" v-model="form.payTime" type="datetime" format="yyyy-MM-dd HH:mm:ss" value-format="yyyy-MM-dd HH:mm:ss" placeholder="选择日期"/>
            <span v-else>{{ form.payTime }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="其他费用" prop="otherFee">
            <el-input v-if="!readOnly" v-model="form.otherFee" class="textarea-remark" />
            <span v-else>{{ form.otherFee }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="合计" prop="total">
            <el-input v-if="!readOnly" v-model="ctotal" disabled class="textarea-remark" />
            <span v-else>{{ ctotal }}</span>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="8">
          <el-form-item label="备注" prop="remark">
            <el-input v-if="!readOnly" v-model="form.remark" class="textarea-remark" type="textarea"/>
            <span v-else>{{ form.remark }}</span>
          </el-form-item>
        </el-col>
        <el-col :span="16">
          <el-form-item label="附件">
            <multipleMediaUpload :files.sync="imgs" :upload-type="['video','img']" :readonly="readOnly"/>
          </el-form-item>
        </el-col>
      </el-row>
      <div class="footer">
        <el-button v-if="!readOnly" type="primary" size="mini" @click="sumit">保存</el-button>
        <el-button type="info" size="mini" @click="goBack">返回</el-button>
      </div>
    </el-form>
    <!--弹框-->
    <rentContractDialog ref="rentContractDialog" :sup_this="this"/>
  </div>
</template>

<script>
import multipleMediaUpload from '@/components/Upload/MultipleMediaUpload'
import rentContractDialog from './rentContractDialog'

import { add, edit, info } from '@/api/contract/contractRent'
import { checkNumPot2 } from '@/utils/rules.js'
export default {
  name: 'Info',
  components: { multipleMediaUpload, rentContractDialog },
  data() {
    return {
      imgs: [],
      readOnly: false,
      form: {
        id: '',
        year: 0,
        month: 0,
        monthAndYearStr: '',
        name: '',
        contractName: '',
        contractId: '',
        rentAmount: 0,
        warterFee: 0,
        electricityFee: 0,
        managerFee: 0,
        hotWaterFee: 0,
        taxFee: 0,
        payTime: '',
        remark: '',
        attachmentList: [],
        otherFee: 0,
        total: 0
      },
      rules: {
        contractName: [
          { required: true, message: '请选择合同', trigger: 'change' }
        ],
        name: [
          { required: true, message: '请输入名称', trigger: 'blur' }
        ],
        rentAmount: [
          { required: true, message: '请输入租金', trigger: 'blur' }
        ],
        monthAndYearStr: [
          { required: true, message: '请选择年月份', trigger: 'change' }
        ],
        otherFee: [
          { validator: checkNumPot2, trigger: 'change' }
        ],
        total: [
          { validator: checkNumPot2, trigger: 'change' }
        ]
      }
    }
  },
  computed: {
    ctotal: function(val) {
      return Number(this.form.rentAmount) + Number(this.form.warterFee) + Number(this.form.electricityFee) + Number(this.form.hotWaterFee) + Number(this.form.taxFee) + Number(this.form.managerFee) + Number(this.form.otherFee)
    }
  },
  created() {
    this.form.id = this.$route.query.id
    if (this.$route.query.readOnly) {
      this.readOnly = true
    }
    if (this.form.id) {
      this.getInfo()
    }
  },
  methods: {
    getInfo() {
      info(this.form.id).then(res => {
        this.form.name = res.name
        this.form.contractName = res.contractName
        this.form.contractId = res.contractId
        this.form.rentAmount = res.rentAmount
        this.form.warterFee = res.warterFee
        this.form.electricityFee = res.electricityFee
        this.form.payTime = res.payTime
        this.form.managerFee = res.managerFee
        this.form.hotWaterFee = res.hotWaterFee
        this.form.taxFee = res.taxFee
        this.form.remark = res.remark
        this.form.otherFee = res.otherFee
        this.form.total = res.total
        this.imgs = res.attachmentDtoList.map(item => {
          const imgsObj = {}
          imgsObj.mediaType = 'img'
          imgsObj.url = item.url
          imgsObj.name = item.name
          return imgsObj
        })
        console.log(this.imgs)
        this.form.monthAndYearStr += (res.year + '-' + res.month + ' ' + '00:00:00')
      }).catch(err => {
        console.log('获取租金管理详情失败')
      })
    },
    openRentContractDialog() {
      this.$refs['rentContractDialog'].getContractList()
      this.$refs['rentContractDialog'].dialog = true
    },
    doAdd() {
      this.separateMonthAndYear()
      this.galleryListMap()
      this.form.total = this.ctotal
      add(this.form).then(res => {
        console.log(res)
        this.$mySuccessNotify('新增成功')
        this.goBack()
      }).catch(err => {
        this.$myErrorNotify('新增失败')
        console.log(err)
      })
    },
    doEdit() {
      this.separateMonthAndYear()
      this.galleryListMap()
      this.form.total = this.ctotal
      edit(this.form).then(res => {
        console.log(res)
        this.$mySuccessNotify('编辑成功')
        this.goBack()
      }).catch(err => {
        this.$myErrorNotify('编辑失败')
        console.log(err)
      })
    },
    galleryListMap() {
      this.form.attachmentList = this.imgs.map(item => {
        const imgsObj = {}
        imgsObj.mediaType = 'img'
        imgsObj.url = item.url
        imgsObj.name = item.name
        return imgsObj
      })
    },
    separateMonthAndYear() {
      this.form.year = parseInt(this.form.monthAndYearStr.slice(0, 4))
      this.form.month = parseInt(this.form.monthAndYearStr.slice(5, 7))
    },
    sumit() {
      this.$refs['form'].validate((valid) => {
        if (valid) {
          if (!this.form.id) {
            this.doAdd()
          } else {
            this.doEdit()
          }
        } else {
          return false
        }
      })
    },
    goBack() {
      this.$myUtils.closeCurrentTabAndGoTo(this)
    }
  }
}
</script>

<style lang="scss" scoped>
 .container {
   padding: 20px 20px 0 20px;
   .textarea-remark {
     width: 223px;
   }
   .footer {
     margin-top: 10px;
     text-align: center;
   }
 }
  /deep/ .el-input {
    width: 223px;
  }
</style>
