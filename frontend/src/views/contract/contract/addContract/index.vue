<template>
  <div class="container">
    <el-tabs v-model="tab" type="border-card">
      <el-tab-pane label="合同信息" name="info" style="width: 100%;">
        <el-form ref="form" :model="form" :rules="rules" :inline="true" size="small" label-width="120px">
          <el-row>
            <el-col :span="8">
              <el-form-item label="合同编号" prop="contractSn">
                <el-input :readonly="readOnly" v-model="form.contractSn" placeholder="合同编号" maxlength="20" style="width: 200px" clearable/>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="合同名称" prop="name">
                <el-input :readonly="readOnly" v-model="form.name" placeholder="合同名称" maxlength="20" style="width: 200px" clearable/>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="合同类别" prop="type">
                <el-select v-model="form.type" :disabled="readOnly" placeholder="请选择">
                  <el-option
                    v-for="item in dict['contract_type']"
                    :key="item.label"
                    :label="item.label"
                    :value="parseInt(item.value)"/>
                </el-select>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="8">
              <el-form-item label="合同总金额" prop="totalAmount">
                <el-input :readonly="readOnly" v-model="form.totalAmount" oninput="this.value = this.value.replace(/[^\d.]/g,'');" placeholder="合同总金额" maxlength="20" style="width: 200px" clearable/>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="已收款金额" prop="payedAmount">
                <el-input :readonly="readOnly" v-model="form.payedAmount" oninput="this.value = this.value.replace(/[^\d.]/g,'');" placeholder="已收款金额" maxlength="20" style="width: 200px" clearable/>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="未收款金额">
                <span>{{ unpidNumber }}</span>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="8">
              <el-form-item label="负责部门" prop="deptIds">
                <el-cascader v-model="form.deptIds" :options="departData" :props="setProps" :disabled="readOnly" clearable filterable/>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="负责人" prop="userName">
                <el-select v-model="form.userName" :disabled="readOnly" placeholder="请选择" @change="getUserId">
                  <el-option v-for="item in userData" :key="item.realName" :label="item.realName" :value="item.realName"/>
                </el-select>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="联系电话" prop="phone">
                <el-input :readonly="readOnly" v-model="form.phone" placeholder="联系电话" maxlength="20" style="width: 200px" clearable/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="8">
              <el-form-item label="合同甲方" prop="partya">
                <el-input :readonly="readOnly" v-model="form.partya" placeholder="合同甲方" maxlength="20" style="width: 200px" clearable/>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="甲方负责人" prop="partyaManager">
                <el-input :readonly="readOnly" v-model="form.partyaManager" placeholder="甲方负责人" maxlength="20" style="width: 200px" clearable/>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="联系电话" prop="partyaPhone">
                <el-input :readonly="readOnly" v-model="form.partyaPhone" placeholder="联系电话" maxlength="20" style="width: 200px" clearable/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="8">
              <el-form-item label="合同乙方" prop="partyb">
                <el-input :readonly="readOnly" v-model="form.partyb" placeholder="合同乙方" maxlength="20" style="width: 200px" clearable/>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="乙方负责人" prop="partybManager">
                <el-input :readonly="readOnly" v-model="form.partybManager" placeholder="乙方负责人" maxlength="20" style="width: 200px" clearable/>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="联系电话" prop="partybPhome">
                <el-input :readonly="readOnly" v-model="form.partybPhome" placeholder="联系电话" maxlength="20" style="width: 200px" clearable/>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="8">
              <el-form-item label="收款期限" prop="receiveDeadline">
                <el-input :readonly="readOnly" v-model="form.receiveDeadline" placeholder="收款期限" maxlength="20" style="width: 200px" clearable/>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="签订时间" prop="signTime">
                <el-date-picker v-model="form.signTime" :disabled="readOnly" type="date" placeholder="选择日期" format="yyyy 年 MM 月 dd 日" value-format="yyyy-MM-dd HH:mm:ss" style="width:200px"/>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="状态" prop="status">
                <el-switch :readonly="readOnly" v-model="form.status" :disabled="readOnly" active-color="#13ce66" inactive-color="#ff4949" active-value="1" inactive-value="0"/>
              </el-form-item>
            </el-col>
            <el-col>
              <el-form-item v-if="!readOnly">
                <el-upload
                  ref="my-upload"
                  :file-list="fileList"
                  :on-change="uploadChange"
                  :on-remove="handleRemove"
                  :auto-upload="false"
                  class="upload-demo1"
                  action
                >
                  <el-button size="small" type="primary">上传附件</el-button>
                </el-upload>
                <p v-for="(item,index) in form.attachmentList" :key="item.id" style="font-size:14px"> {{ item.name }} | <a style="color:blue" @click="look(item)">预览</a> | <i class="el-icon-delete" @click="deleteOther(index)"/></p>

                <!-- <el-button style="margin-left: 10px;" size="small" type="success" @click="submitUpload">上传到服务器</el-button> -->
              </el-form-item>
            </el-col>
            <el-form-item v-if="readOnly" label="附件：">
              <div class="fileBox">
                <p v-for="(item,index) in form.attachmentList" :key=" item.index ">
                  {{ index+1 }}. {{ item.name }}
                  <a @click="look(item)">预览</a> |
                  <a @click="dowlond(item)">下载</a>
                </p>
              </div>
            </el-form-item>
          </el-row>

          <!--合同计算计划-->
          <el-table :data="form.contractPayPlanEditDtos" :header-cell-style="tableHeaderColor" size="small" border style="width: 100%;margin-top: 20px">
            <el-table-column type="selection" align="center" />
            <el-table-column type="index" label="序号" align="center" />
            <el-table-column label="计划名称">
              <template slot-scope="scope">
                <el-form-item :prop="`contractPayPlanEditDtos.${scope.$index}.name`" :rules="rules.planName">
                  <el-input :readonly="readOnly" v-model="scope.row.name" placeholder="计划名称" maxlength="20" clearable/>
                </el-form-item>
              </template>
            </el-table-column>
            <el-table-column prop="barcode" label="预结算比例(%)">
              <template slot-scope="scope">
                <el-form-item>
                  <el-input :readonly="readOnly" v-model="scope.row.settlementRate" placeholder="预结算比例" maxlength="20" clearable oninput="value=value.replace(/[^-0-9.]/g,'')"/>
                </el-form-item>
              </template>
            </el-table-column>
            <el-table-column label="预结算金额(元)">
              <template slot-scope="scope">
                <el-form-item>
                  <el-input :readonly="readOnly" v-model="scope.row.settlementAmount	" placeholder="预结算金额" maxlength="20" clearable oninput="value=value.replace(/[^-0-9.]/g,'')"/>
                </el-form-item>
              </template>
            </el-table-column>
            <el-table-column label="预结算日期" width="200">
              <template slot-scope="scope">
                <el-form-item>
                  <el-date-picker v-model="scope.row.settlementTime" :disabled="readOnly" type="date" placeholder="选择日期" format="yyyy 年 MM 月 dd 日" value-format="yyyy-MM-dd HH:mm:ss" style="width: 170px" clearable/>
                </el-form-item>
              </template>
            </el-table-column>
            <el-table-column label="收付方式">
              <template slot-scope="scope">
                <el-form-item :prop="`contractPayPlanEditDtos.${scope.$index}.payType`" :rules="rules.payType">
                  <el-select v-model="scope.row.payType" :disabled="readOnly" placeholder="请选择" size="mini">
                    <el-option v-for="item in payOptions" :key="item.value" :label="item.label" :value="item.value"/>
                  </el-select>
                </el-form-item>
              </template>
            </el-table-column>
            <el-table-column label="结算方式">
              <template slot-scope="scope">
                <el-form-item>
                  <el-select v-model="scope.row.settlementType" :disabled="readOnly" placeholder="请选择" size="mini">
                    <el-option v-for="item in settleOptions" :key="item.value" :label="item.label" :value="item.value"/>
                  </el-select>
                </el-form-item>
              </template>
            </el-table-column>
            <el-table-column v-if="!readOnly" prop="price" label="操作" width="120">
              <template slot-scope="scope" style="border: 1px solid red">
                <el-form-item>
                  <el-button
                    size="mini"
                    type="primary"
                    icon="el-icon-plus"
                    circle
                    @click.native.prevent="addSku(scope.$index, scope.row)"/>
                  <el-button
                    v-if="form.contractPayPlanEditDtos.length != 1"
                    size="mini"
                    type="info"
                    style="margin-left: 0;"
                    icon="el-icon-minus"
                    circle
                    @click.native.prevent="deleteSku(scope.$index)"/>
                </el-form-item>
              </template>
            </el-table-column>
          </el-table>
        </el-form>
        <div class="footer-btn">
          <!--<el-button v-if="readOnly" type="danger" @click="goReceit">收款</el-button>-->
          <el-button v-if="!readOnly" type="success" @click="submit">提交</el-button>
          <el-button type="info" @click="goBack">返回</el-button>
          <el-button v-if="!readOnly" type="info" @click="resetting">重置</el-button>
        </div>
        <el-dialog :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" title="收款" width="500px">
          <el-form :model="receivablesform" :inline="true" size="small" label-width="150px">
            <el-form-item label="合同编号" prop="contractSn">
              <el-input v-model="receivablesform.contractSn" placeholder="本次收款金额" maxlength="20" />
            </el-form-item>
            <el-form-item label="本次收款金额" prop="contractSn">
              <el-input v-model="receivablesform.receiveAmount" placeholder="本次收款金额" maxlength="20" />
            </el-form-item>
            <div style="text-align: center;margin-top: 10px">
              <el-button type="success" @click="goReceipt">确定</el-button>
              <el-button type="info" @click="dialog = false">取消</el-button>
            </div>
          </el-form>
        </el-dialog>
      </el-tab-pane>
      <el-tab-pane label="合同文案" name="content" style="width: 100%;">
        <div ref="editor" style="text-align:left;margin: 5px; min-height: 370px;" />
      </el-tab-pane>
    </el-tabs>
  </div>
</template>

<script>
import { tree } from '@/api/sys/dept'
import { list } from '@/api/user'
import { upload } from '@/api/upload'
import initData from '@/mixins/initData'
import initDict from '@/mixins/initDict'
import E from 'wangeditor'
import { add, edit, info } from '@/api/contract/contract'
import { add as addReceipt } from '@/api/contract/contractReceipt'
import download from 'downloadjs'
export default {
  name: 'Index',
  mixins: [initData, initDict],
  data() {
    return {
      tab: 'info', departData: [], userData: [], unpaidMount: '', readOnly: false, dialog: false, fileList: [],
      setProps: {// 类目子选择
        value: 'id',
        label: 'name',
        children: 'children'
      },
      // 收款方式
      payOptions: [{
        value: 0,
        label: '收款'
      }, {
        value: 1,
        label: '付款'
      }],
      // 结算方式
      settleOptions: [{
        value: 0,
        label: '现金'
      }, {
        value: 1,
        label: '银行卡'
      }],
      form: {
        contractContent: '',
        id: '',
        contractSn: '',
        name: '',
        type: '',
        totalAmount: '',
        payedAmount: '',
        deptName: '',
        deptId: '',
        deptIds: '',
        userName: '',
        userId: '',
        phone: '',
        partya: '',
        partyaManager: '',
        partyaPhone: '',
        partyb: '',
        partybManager: '',
        partybPhome: '',
        receiveDeadline: '',
        signTime: '',
        status: '1',
        attachmentList: [],
        contractPayPlanEditDtos: [{
          name: '',
          payType: '',
          settlementAmount: '',
          settlementRate: '',
          settlementTime: '',
          settlementType: ''
        }]
      },
      receivablesform: {
        receiveAmount: '',
        contractSn: ''
      },
      rules: {
        contractSn: [
          { required: true, message: '请输入合同编号', trigger: 'blur' }
        ],
        name: [
          { required: true, message: '请输入合同名称', trigger: 'blur' }
        ],
        partya: [
          { required: true, message: '请输入合同甲方', trigger: 'blur' }
        ],
        partyb: [
          { required: true, message: '请输入合同乙方', trigger: 'blur' }
        ],
        signTime: [
          { required: true, message: '请选择签定时间', trigger: 'change' }
        ],
        totalAmount: [
          { required: true, message: '请输入合同总金额', trigger: 'blur' }
        ],
        type: [
          { required: true, message: '请选择合同类别', trigger: 'change' }
        ],
        payType: [
          { required: true, message: '请选择收付方式', trigger: 'change' }
        ],
        planName: [
          { required: true, message: '请输入计划名称', trigger: 'blur' }
        ],
        deptIds: [
          { required: true, message: '请选择负责部门', trigger: 'blur' }
        ],
        userName: [
          { required: true, message: '请选择负责人', trigger: 'blur' }
        ]
      }
    }
  },
  computed: {
    unpidNumber() {
      return this.unpaid()
    }
  },
  mounted() {
    this.initEditor()
  },
  created() {
    this.form.id = this.$route.query.id
    if (this.$route.query.constractReadOnly) {
      this.readOnly = true
    }
    if (this.form.id) {
      this.getInfo()
    }
    this.getdeptsTree()
    this.getUserList()
    this.$nextTick(() => {
      // 加载数据字典
      this.getDict('contract_type')
    })
  },
  methods: {
    // 合同详情
    getInfo() {
      info({ page: 1, size: 10, id: this.form.id }).then(res => {
        this.form.contractContent = res.contractContent
        if (this.editor) {
          this.editor.txt.html(this.form.contractContent || '')
        }
        this.receivablesform.contractSn = res.contractSn
        this.form.contractSn = res.contractSn
        this.form.name = res.name
        this.form.totalAmount = res.totalAmount
        this.form.type = res.type
        this.form.payedAmount = res.payedAmount
        this.form.deptName = res.deptName
        this.form.userName = res.userName
        this.form.phone = res.phone
        this.form.partya = res.partya
        this.form.partyaManager = res.partyaManager
        this.form.partyaPhone = res.partyaPhone
        this.form.partyb = res.partyb
        this.form.partybManager = res.partybManager
        this.form.partybPhome = res.partybPhome
        this.form.receiveDeadline = res.receiveDeadline
        this.form.signTime = res.signTime
        this.form.deptIds = res.deptIds
        this.form.userId = res.userId
        this.form.contractPayPlanEditDtos = res.contractPayPlanDtoList
        this.form.attachmentList = res.attachmentDtoList
      })
    },
    // table售价单元格样式
    tableHeaderColor({ row, column, rowIndex, columnIndex }) {
      if (columnIndex === 2 || columnIndex === 6) {
        return 'color:red'
      }
    },
    uploadChange(file, fileList) {
      console.log(file, fileList)
      this.fileList = fileList
      this.submitUpload(fileList)
    }, // 文件状态改变
    handleRemove(file, fileList) {
      // this.fileList = fileList
      this.form.attachmentList = fileList
    }, // 文件删除
    deleteOther(index) {
      this.form.attachmentList.splice(index, 1)
    }, // 删除其他文件
    submitUpload(fileList) {
      console.log(this.form.attachmentList)
      // const fileList = this.fileList
      const that = this
      const forArry = []
      function uploadTxt(param, raw) {
        return new Promise((resolve, reject) => {
          upload(param).then((res) => {
            resolve({
              url: res,
              name: raw.name,
              mediaType: 'file'
            })
          })
        })
      }
      fileList.map((item, index) => {
        const formData = new FormData()
        formData.append('file', item.raw)
        const forUpload = uploadTxt(formData, item.raw)
        forArry.push(forUpload)
      })

      // uploadFile.then((res) => {
      //   {
      //     url: res.url
      //   }
      //   that.form.attachmentList.push(obj)
      //   this.$refs['my-upload'].clearFiles()
      //   this.$mySuccessNotify('上传成功')
      // })

      Promise.all(forArry).then((res) => {
        console.log(res)
        res.forEach(item => {
          const obj = {
            url: item.url,
            name: item.name,
            mediaType: item.mediaType
          }
          // debugger
          that.form.attachmentList.push(obj)
        })
        this.$refs['my-upload'].clearFiles()
        this.$mySuccessNotify('上传成功')
      })
    }, // 上传文件到服务器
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
    // 编辑
    goEdit() {
      console.log(this.form)
      edit(this.form).then(res => {
        this.$message({
          message: '编辑成功',
          type: 'success'
        })
        this.$myUtils.closeCurrentTabAndGoTo(this)
      }).catch(err => {
        this.$message.error('编辑失败')
        console.log(err)
      })
    },
    // 新增合同
    goAdd() {
      add(this.form).then(res => {
        this.$message({
          message: '新增成功',
          type: 'success'
        })
        this.resetting()
        this.$myUtils.closeCurrentTabAndGoTo(this)
      }).catch(err => {
        this.$message.error('新增失败')
        console.log(err)
      })
    },
    // 新增合同收款
    goReceipt() {
      addReceipt(this.receivablesform).then(res => {
        this.$message({
          message: '收款成功',
          type: 'success'
        })
        this.dialog = false
      }).catch(err => {
        this.$message.error('收款失败')
      })
    },
    // 未付款金额计算
    unpaid() {
      this.unpaidMount = this.form.totalAmount - this.form.payedAmount
      return this.unpaidMount
    },
    // 获取负责人
    getUserList() {
      list({ page: 1, size: 10 }).then(res => {
        this.userData = res.list
      })
    },
    // 获取部门树
    getdeptsTree() {
      tree({ page: 1, size: 10 }).then(res => {
        this.departData = res.list
      })
    },
    // 负责人选择
    getUserId(data) {
      const selectId = this.userData.find(item => item.realName === data)
      if (selectId) {
        this.form.userId = selectId.id
      }
    },
    // 插入一行规格row
    addSku(index, row) {
      this.form.contractPayPlanEditDtos.splice(index + 1, 0, { name: '', payType: '', settlementAmount: '', settlementRate: '', settlementTime: '', settlementType: '' })
    },
    // 删除一行规格row
    deleteSku(index) {
      if (this.form.contractPayPlanEditDtos.length === 1 && !this.form.contractPayPlanEditDtos[0]) {
        alert('不允许移除')
        return
      }
      this.form.contractPayPlanEditDtos.splice(index, 1)
    },
    // 收款
    goReceit() {
      this.dialog = true
    },
    // 返回
    goBack() {
      this.$router.go(-1)
    },
    // 重置
    resetting() {
      this.form = {
        contractContent: '',
        contractSn: '',
        name: '',
        type: '',
        totalAmount: '',
        payedAmount: '',
        deptName: '',
        deptId: '',
        deptIds: '',
        userName: '',
        userId: '',
        phone: '',
        partya: '',
        partyaManager: '',
        partyaPhone: '',
        partyb: '',
        partybManager: '',
        partybPhome: '',
        receiveDeadline: '',
        signTime: '',
        status: '1',
        attachmentList: [],
        contractPayPlanEditDtos: [{
          name: '',
          payType: '',
          settlementAmount: '',
          settlementRate: '',
          settlementTime: '',
          settlementType: ''
        }]
      }
    },
    // 富文本
    initEditor() {
      const editor = new E(this.$refs.editor)
      // editor.customConfig.uploadImgShowBase64 = false // 使用 base64 保存图片
      // 不可修改
      editor.customConfig.uploadImgHeaders = this.headers
      // 自定义文件名，不可修改，修改后会上传失败
      editor.customConfig.uploadFileName = 'file'
      editor.customConfig.uploadImgServer = this.imagesUploadApi // 上传图片到服务器
      // 获取editor内容
      editor.customConfig.onchange = (html) => {
        this.form.contractContent = html
      }
      editor.customConfig.uploadImgHooks = {
        // 如果服务器端返回的不是 {errno:0, data: [...]} 这种格式，可使用该配置
        // （但是，服务器端返回的必须是一个 JSON 格式字符串！！！否则会报错）
        customInsert: (insertImg, result, editor) => {
          // 图片上传并返回结果，自定义插入图片的事件（而不是编辑器自动插入图片！！！）
          // insertImg 是插入图片的函数，editor 是编辑器对象，result 是服务器端返回的结果
          // 举例：假如上传图片成功后，服务器端返回的是 {url:'....'} 这种格式，即可这样插入图片：
          if (result.code === 200) {
            insertImg(result.data)
          } else {
            this.$notify({
              title: result.msg || '上传失败',
              type: 'error',
              duration: 2500
            })
          }

          // result 必须是一个 JSON 格式字符串！！！否则报错
        }
      }
      // let that = this
      editor.customConfig.customAlert = (info) => {
        this.$notify({
          title: info || '提示信息',
          type: 'error',
          duration: 2500
        })
      }
      editor.create()
      editor.txt.html(this.form.contractContent || '')
      this.editor = editor
    },

    look(item) {
      window.open(item.url)
    }, // 预览
    //  附件下载---
    dowlond(item) {
      const type = this.matchType(item.url)
      if (type === 'pdf') {
        download(item.url)
      }
      if (type === 'image') {
        this.downloadIamge(item.url, item.name)
      }
    },
    downloadIamge(imgsrc, name) { // 下载图片地址和图片名
      var image = new Image()
      // 解决跨域 Canvas 污染问题
      image.setAttribute('crossOrigin', 'anonymous')
      image.onload = function() {
        var canvas = document.createElement('canvas')
        canvas.width = image.width
        canvas.height = image.height
        var context = canvas.getContext('2d')
        context.drawImage(image, 0, 0, image.width, image.height)
        var url = canvas.toDataURL('image/png') // 得到图片的base64编码数据

        var a = document.createElement('a') // 生成一个a元素
        var event = new MouseEvent('click') // 创建一个单击事件
        a.download = name || 'photo' // 设置图片名称
        a.href = url // 将生成的URL设置为a.href属性
        a.dispatchEvent(event) // 触发a的单击事件
      }
      image.src = imgsrc
    },
    matchType(fileName) {
      // 后缀获取
      var suffix = ''
      // 获取类型结果
      var result = ''
      try {
        var flieArr = fileName.split('.')
        suffix = flieArr[flieArr.length - 1]
      } catch (err) {
        suffix = ''
      }
      // fileName无后缀返回 false
      if (!suffix) {
        result = false
        return result
      }
      // 图片格式
      var imglist = ['png', 'jpg', 'jpeg', 'bmp', 'gif']
      // 进行图片匹配
      result = imglist.some(function(item) {
        return item === suffix
      })
      if (result) {
        result = 'image'
        return result
      }
      // 匹配txt
      var txtlist = ['txt']
      result = txtlist.some(function(item) {
        return item === suffix
      })
      if (result) {
        result = 'txt'
        return result
      }
      // 匹配 excel
      var excelist = ['xls', 'xlsx']
      result = excelist.some(function(item) {
        return item === suffix
      })
      if (result) {
        result = 'excel'
        return result
      }
      // 匹配 word
      var wordlist = ['doc', 'docx']
      result = wordlist.some(function(item) {
        return item === suffix
      })
      if (result) {
        result = 'word'
        return result
      }
      // 匹配 pdf
      var pdflist = ['pdf']
      result = pdflist.some(function(item) {
        return item === suffix
      })
      if (result) {
        result = 'pdf'
        return result
      }
      // 匹配 ppt
      var pptlist = ['ppt']
      result = pptlist.some(function(item) {
        return item === suffix
      })
      if (result) {
        result = 'ppt'
        return result
      }
      // 匹配 视频
      var videolist = ['mp4', 'm2v', 'mkv']
      result = videolist.some(function(item) {
        return item === suffix
      })
      if (result) {
        result = 'video'
        return result
      }
      // 匹配 音频
      var radiolist = ['mp3', 'wav', 'wmv']
      result = radiolist.some(function(item) {
        return item === suffix
      })
      if (result) {
        result = 'radio'
        return result
      }
      // 其他 文件类型
      result = 'other'
      return result
    }
    // goBack() {
    //   this.$myUtils.closeCurrentTabAndGoTo(this)
    // }
  }
}
</script>

<style scoped>
 .container {
   padding: 20px 0 0 20px;
 }
 .footer-btn {
   margin-top: 20px;
   text-align: center;
 }
 .fileBox a {
  font-size: 12px;
  color: blue;
}
</style>
