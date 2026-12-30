<template>
  <div class="container">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="100px">
      <!--新增商品数据-->
      <div style="background-color: #fff;">
        <el-row style="margin-left: 20px;">
          <el-col v-if="form.id && isReadOnly" :span="22">
            <div v-if="form.inboundStatus === 1 && checkPermission(['ADMIN', 'PURCHASEORDER_INBOUND'])" class="is-warehousing">已入库</div>
            <div v-else-if="form.status === 30 && checkPermission(['ADMIN', 'PURCHASEORDER_INBOUND'])" class="warehousing" @click="intoWarehous">入库</div>
            <el-button v-if="paymentStatus !== 1 && checkPermission(['ADMIN', 'PURCHASEORDER_PAY'])" size="mini" type="warning" style="margin-left: 10px" @click="payDialog = true">付款</el-button>
            <el-button v-else-if="paymentStatus !== 0 && checkPermission(['ADMIN', 'PURCHASEORDER_PAY'])" size="mini" type="success" style="margin-left: 10px">已付款</el-button>
            <el-button size="mini" type="primary" style="margin-left: 10px" @click="goPrint(form.id)">打印入库单</el-button>
            <el-button v-if="checkPermission(['ADMIN', 'PURCHASEORDER_AUDIT']) && form.status === 10" size="mini" type="primary" style="margin-left: 10px" @click="openAudit(form.id)">审核</el-button>
            <el-button v-if="checkPermission(['ADMIN', 'PURCHASEORDER_CHECK']) && form.status === 20" size="mini" type="primary" style="margin-left: 10px" @click="openTesting(form.id)">检测原料</el-button>
          </el-col>
          <el-button v-if="!isReadOnly" type="success" size="mini" @click="doSubmit()">提交</el-button>
          <el-button v-if="!form.id && !isReadOnly" :loading="loading" size="mini" @click="doSubmit(true)">保存审批草稿</el-button>
          <el-button v-if="form.id && form.status === 0 && isReadOnly && checkPermission(['ADMIN', 'PURCHASEORDER_EDIT', 'PURCHASEORDER_ADD'])" :loading="approvalSubmitting" type="primary" size="mini" @click="submitPurchaseApproval">提交主管审批</el-button>
          <el-button type="info" size="mini" @click="goBack">返回</el-button>
        </el-row>
        <el-row style="margin-top: 20px">
          <el-col :span="8">
            <el-form-item label="采购单号" prop="orderSn">
              <el-input :disabled="true" v-model="form.orderSn" placeholder="采购单号" maxlength="20" style="width: 200px"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="采购员" prop="userId" required>
              <el-select v-model="form.userId" :disabled="isReadOnly" placeholder="请选择" @change="selectBuyer">
                <el-option v-for="item in userData" :key="item.id" :label="item.realName" :value="item.id"/>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="采购时间" prop="occurTime">
              <el-date-picker
                :disabled="isReadOnly"
                v-model="form.occurTime"
                type="date"
                placeholder="采购时间"
                format="yyyy-MM-dd"
                value-format="yyyy-MM-dd HH:mm:ss"
                style="width: 200px;"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="8">
            <el-form-item label="供应商" prop="supplierName">
              <!-- <el-select v-model="form.supplierName" :disabled="isReadOnly" placeholder="请选择" @change="getSupplierId">
                <el-option v-for="item in supplierData" :key="item.name" :label="item.name" :value="item.name"/>
              </el-select> -->

              <el-autocomplete
                v-model="form.supplierName"
                :fetch-suggestions="querySearch"
                clearable
                class="inline-input"
                placeholder="请输入内容"
                @select="handleSelect">
                <template slot-scope="{ item }">
                  <div class="name">{{ item.name }}</div>
                </template>
              </el-autocomplete>

            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="批次号" prop="supplierId">
              <el-input v-model="form.batchSn" :min="1" :max="99999" :readonly="isReadOnly" label="批次号" controls-position="right" style="width: 200px;" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="采购备注" prop="remark">
              <el-input v-model="form.remark" :readonly="isReadOnly" type="textarea" placeholder="备注" maxlength="50" style="width: 200px"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="8">
            <el-form-item label="币种" prop="currencyTypeId" style="width: 280px;">
              <el-select v-model="form.currencyTypeId" :disabled="isReadOnly" placeholder="请选择" style="width: 150px" @change="selectCurrentyType">
                <el-option
                  v-for="item in currencyTypeList"
                  :key="item.id"
                  :label="item.name"
                  :value="parseInt(item.id)"/>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="状态" prop="status">
              <span v-if="form.status === 0" style="color: black;font-weight: 800;">草稿</span>
              <span v-else-if="form.status === 10" style="color: turquoise;font-weight: 800;">待采购经理审核</span>
              <span v-else-if="form.status === 20" style="color: blue;font-weight: 800;">待检测员检测原材料</span>
              <span v-else-if="form.status === 30" style="color: purple;font-weight: 800;">待仓管入库</span>
              <span v-else-if="form.status === 90" style="color: green;font-weight: 800;">完成</span>
              <span v-else-if="form.status === -1" style="color: red;font-weight: 800;">审核失败</span>
              <span v-else>暂无状态</span>
            </el-form-item>
          </el-col>
        </el-row>
        <div v-if="!isReadOnly">
          <el-row>
            <el-col :span="8">
              <el-form-item label="商品名称" prop="supplierName">
                <el-input v-model="goodsName" placeholder="商品名称" maxlength="20" style="width: 200px" @focus="chooseStore"/>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="单位" prop="supplierId">
                <el-input v-model="goodsUnit" :min="1" :max="99999" label="型号" controls-position="right" style="width: 200px;" />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="规格" prop="remark">
                <el-select v-model="specification" placeholder="请选择" @change="getSku">
                  <el-option v-for="item in specsData" :key="item.skuSn" :label="item.specification" :value="item.specification"/>
                </el-select>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row>
            <el-col :span="8">
              <el-form-item v-show="selectCurrencyType && form.currencyTypeId" label="汇率" prop="exchangerate">
                <el-input v-model="form.exchangerate" :disabled="isReadOnly" placeholder="汇率" style="width: 185px" @input="inputRate"/>
              </el-form-item>
            </el-col>
            <el-col v-if="selectCurrencyType && form.currencyTypeId" :span="8">
              <el-form-item :label="`价格(${currencyTypeName})`" prop="price">
                <el-input v-model="foreignPrice" onkeyup="this.value = this.value.replace(/[^\d.]/g,'');" placeholder="价格" maxlength="20" style="width: 200px" @input="computedCurrencyTypePrice"/>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="价格" prop="supplierName">
                <el-input v-model="price" placeholder="价格" maxlength="20" onkeyup="this.value = this.value.replace(/[^\d.]/g,'');" style="width: 200px"/>
              </el-form-item>
            </el-col>
            <el-col :span="16">
              <el-form-item label="数量" prop="quantity">
                <el-input v-model="quantity" :min="1" :max="99999" label="供应商id" controls-position="right" style="width: 200px;" oninput ="value=value.replace(/[^-0-9.]/g,'')" @keyup.enter.native="addList"/>
                <el-button type="success" size="mini" @click="addList">回车添加</el-button>
              </el-form-item>
            </el-col>
          </el-row>
        </div>
      </div>
      <el-table :data="form.purchaseDetailEditDtoList" size="small" border style="width: 100%;margin-top: 20px">
        <el-table-column type="index" label="序号" align="center" />
        <el-table-column prop="goodsName" label="商品名称"/>
        <el-table-column prop="goodsUnit" label="单位"/>
        <el-table-column prop="specification" label="规格"/>
        <el-table-column v-if="selectCurrencyType && form.currencyTypeId" :label="`价格(${currencyTypeName})`" prop="foreignPrice"/>
        <el-table-column v-if="selectCurrencyType && form.currencyTypeId" prop="exchangerate" label="汇率"/>
        <el-table-column prop="price" label="价格"/>
        <el-table-column prop="quantity" label="采购数量"/>
        <el-table-column v-if="!isReadOnly" prop="model" label="操作">
          <template slot-scope="scope">
            <el-button
              size="mini"
              type="info"
              style="margin-left: 0;"
              icon="el-icon-minus"
              circle
              @click.native.prevent="deleteSku(scope.$index)"/>
          </template>
        </el-table-column>
      </el-table>
    </el-form>
    <div class="process">
      <el-button v-if="isReadOnly" size="mini" type="success" @click="$refs.process.dialog = true">审核流程图</el-button>
      <span>总金额：{{ Number(total).toFixed(2) }}</span>
    </div>
    <div class="footer-btn"/>
    <approvalOpinion v-show="isReadOnly" ref="approvalOpinion"/>
    <!--商品弹框-->
    <el-dialog :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" title="商品" width="900px">
      <el-form :inline="true">
        <el-form-item>
          <treeselect ref="treeselect" v-model="categoryId" :options.sync="categoryTreeData" style="width: 200px;" placeholder="请选择类目" no-options-text="暂无选项" @input="toQuery"/>
        </el-form-item>
        <el-form-item>
          <el-input v-model="storeName" type="text" style="width: 400px" clearable @clear="toQuery">
            <el-button slot="append" type="info" icon="el-icon-search" @click="toQuery">搜索</el-button>
          </el-input>
        </el-form-item>
      </el-form>
      <el-table v-loading="loading" ref="multipleTable" :data="storeData" size="small" border style="width: 100%;margin-top: 5px" @cell-click="clickCell">
        <el-table-column prop="model" label="商品图片">
          <template slot-scope="scope">
            <img :src="scope.row.imgUrl" alt="" style="width: 50px;height: 50px">
          </template>
        </el-table-column>
        <el-table-column prop="name" label="商品名称"/>
        <el-table-column prop="categoryName" label="类目"/>
        <el-table-column prop="model" label="型号"/>
        <el-table-column prop="model" label="价格"/>
        <el-table-column prop="name" label="规格">
          <template slot-scope="scope">
            <el-tag v-for="(item, index) in scope.row.skudtos" :key="index">{{ item.specification }}</el-tag>
          </template>
        </el-table-column>
      </el-table>
      <!--分页组件-->
      <el-pagination
        :total="totalnum"
        :current-page="page"
        style="margin-top: 8px;"
        background
        layout="total, prev, pager, next, sizes"
        @size-change="sizeChange"
        @current-change="pageChange"/>
    </el-dialog>

    <!--付款弹框-->
    <el-dialog :append-to-body="true" :visible.sync="payDialog" :close-on-click-modal="false" title="付款" width="500px">
      <el-form ref="payForm" :model="payFrom" label-width="120px">
        <el-form-item label="资金账户">
          <el-select v-model="capitalName" placeholder="请选择" style="margin-right: 10px" @change="getCapitalId">
            <el-option v-for="(item, index) in capitalData" :key="index" :label="item.name" :value="item.name"/>
          </el-select>
        </el-form-item>
        <el-form-item label="本次付款时间">
          <el-date-picker v-model="payFrom.payTime" type="date" placeholder="入库时间" format="yyyy-MM-dd" value-format="yyyy-MM-dd HH:mm:ss" style="width: 200px;"/>
        </el-form-item>
        <el-form-item label="本次付款金额">
          <el-input v-model="payFrom.payAmount" onkeyup="this.value = this.value.replace(/[^\d.]/g,'');" style="width: 200px;"/>
        </el-form-item>
        <el-form-item label="剩余未付金额">
          <el-input :value="balancePrice" :readonly="true" style="width:200px;"/>
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="payFrom.remark" type="textarea" style="width:200px;"/>
        </el-form-item>
      </el-form>
      <div class="footer-intoWare">
        <el-button type="success" size="mini" @click="goPay">确定</el-button>
        <el-button type="info" size="mini" @click="payDialog = false">取消</el-button>
      </div>
    </el-dialog>

    <!--入库弹框-->
    <el-dialog :append-to-body="true" :visible.sync="intoDialog" :close-on-click-modal="false" title="入库" width="1000px">
      <div>
        <span>仓库：</span>
        <el-select v-model="houseName" placeholder="请选择" style="margin-right: 10px" @change="getHouseId">
          <el-option v-for="item in houserData" :key="item.name" :label="item.name" :value="item.name"/>
        </el-select>
        <span>入库时间：</span>
        <el-date-picker
          v-model="intoTime"
          type="date"
          placeholder="入库时间"
          format="yyyy-MM-dd"
          value-format="yyyy-MM-dd HH:mm:ss"
          style="width: 200px;"/>
      </div>
      <el-table v-loading="loading" ref="multipleTable" :data="pendingHouseData" size="small" border style="width: 100%;margin-top: 5px">
        <el-table-column prop="goodsName" label="商品名称"/>
        <el-table-column prop="orderSn" label="货号"/>
        <el-table-column prop="specification" label="规格"/>
        <el-table-column prop="goodsUnit" label="单位"/>
        <el-table-column prop="stock" label="可用库存">
          <template slot-scope="scope">
            <span v-if="scope.row.stock">{{ scope.row.stock }}</span>
            <span v-else>0</span>
          </template>
        </el-table-column>
        <el-table-column prop="quantity" label="数量"/>
        <el-table-column prop="inboundQuantity" label="已入库数"/>
        <el-table-column prop="waitInboundQuantity" label="本次入库数">
          <template slot-scope="scope">
            <el-input v-model="scope.row.waitInboundQuantity" size="mini" style="width: 100px"/>
          </template>
        </el-table-column>
      </el-table>
      <div class="footer-intoWare">
        <el-button :loading="inboundSubmitting" :disabled="loading" type="success" size="mini" @click="confilrm">确定</el-button>
        <el-button type="info" size="mini" @click="intoDialog = false">取消</el-button>
      </div>
    </el-dialog>
    <audit ref="audit" :sup_this="this" :purchase-approval="$route.query.purchaseApproval === 'true'"/>
    <testing ref="testing" :sup_this="this"/>
    <!--审核流程弹框-->
    <process ref="process"/>
  </div>
</template>

<script>
// import globalRules from '@/utils/rules'
import { list } from '@/api/wms/spu'
import { list as capitalList } from '@/api/maindata/capitalAccount'
import { list as hourseList } from '@/api/maindata/storehouse'
import { list as userList } from '@/api/user'
import { list as supplierList } from '@/api/maindata/supplier'
import { add, edit, info, code, waitForInboundList, inbound, pay, startPurchaseApproval } from '@/api/wms/purchaseOrder'
import { list as currencyTypeList } from '@/api/maindata/currencyType'

import audit from './audit'
import testing from './testing'
import approvalOpinion from '@/views/wms/approvalOpinion'
import checkPermission from '@/utils/permission'
import process from '@/views/wms/process'
import { tree } from '@/api/maindata/category'
import Treeselect from '@riophae/vue-treeselect'
import '@riophae/vue-treeselect/dist/vue-treeselect.css'

import initDict from '@/mixins/initDict'
export default {
  components: { audit, testing, approvalOpinion, process, Treeselect },
  mixins: [initDict],
  data() {
    return {
      loading: false, dialog: false, orderList: [], userData: [], supplierData: [], isReadOnly: false, storeData: [], total: 0, numPrice: 0,
      specsData: [], page: 1, size: 10, totalnum: 0, storeName: '', pendingHouseData: [], intoDialog: false, houseName: '', houserData: [], hourseId: '',
      intoHourseNum: 0, intoTime: this.nowCreated(), payDialog: false, capitalData: [], capitalName: '', categoryId: null, categoryTreeData: [], currencyTypeList: [],
      rmbType: '', foreignPrice: '',
      rules: {
        orderSn: [
          { required: true, message: '请输入单号', trigger: 'blur' }
        ]
      },
      payFrom: {
        accountId: '',
        payAmount: 0,
        payTime: this.nowCreated(),
        remark: '',
        purchaseOrderId: ''
      },
      paymentStatus: 0,
      payedAmount: 0,
      totalAmount: 0,
      // 回车添加的数据
      goodsName: '',
      goodsUnit: '',
      price: '',
      quantity: '',
      skuSn: '',
      specification: '',
      spuId: '',
      technology: '',
      currencyTypeName: '',
      taskInstanceId: '',
      approvalSubmitting: false,
      inboundSubmitting: false,
      form: {
        id: '',
        inboundStatus: '',
        orderSn: '',
        userId: '',
        userName: '',
        occurTime: this.$myUtils.nowCreated(),
        supplierId: '',
        supplierName: '',
        status: 0,
        remark: '',
        sortBy: 99,
        batchSn: '',
        updateTime: '',
        createUserName: '',
        updateUserName: '',
        exchangerate: '',
        tenantId: '',
        deptId: '',
        currencyTypeId: '',
        purchaseDetailEditDtoList: []
      }
    }
  },
  computed: {
    balancePrice() {
      return this.totalAmount - this.payedAmount
    },
    selectCurrencyType() {
      if (this.form.currencyTypeId === this.rmbType.id) {
        return false
      }
      return true
    }
  },
  created() {
    this.getCapitalList()
    this.getStoreList()
    this.getUserList(this.$store.state.user.user.id)
    this.getsSupplierList()
    this.getCategoryTree()
    this.getCurrencyTypeList()
    this.$nextTick(() => {
      this.getDict('PURCHASEORDER_STATUS')
      if (this.$route.query.isReadOnly) {
        this.isReadOnly = true
      }
      if (this.$route.query.taskInstanceId) {
        this.taskInstanceId = this.$route.query.taskInstanceId
      }
      this.form.id = this.$route.query.id
      this.payFrom.purchaseOrderId = this.$route.query.id
      if (this.form.id) {
        this.getInfo()
      } else {
        this.getCode()
      }
    })
  },
  methods: {
    checkPermission,
    goBack() {
      this.$myUtils.closeCurrentTabAndGoTo(this)
    },
    computedCurrencyTypePrice() {
      // return (this.price / this.form.exchangerate).toFixed(2)
      this.price = (this.foreignPrice * this.form.exchangerate).toFixed(2)
    },
    getInfo() {
      const _this = this
      info(this.form.id).then(res => {
        _this.$refs.approvalOpinion.orderSn = res.orderSn
        _this.$refs.approvalOpinion.getApprovalCommentList()
        _this.total = 0
        this.getStoreHourseList()
        this.form.status = res.status
        this.form.batchSn = res.batchSn
        this.form.orderSn = res.orderSn
        this.form.userName = res.userName
        this.form.supplierName = res.supplierName
        this.form.occurTime = res.occurTime
        this.form.remark = res.remark
        this.form.userId = res.userId
        this.form.inboundStatus = res.inboundStatus
        this.form.supplierId = res.supplierId
        this.form.currencyTypeId = res.currencyTypeId

        const currency = this.currencyTypeList.find(item => item.id === res.currencyTypeId)
        this.currencyTypeName = currency ? currency.name : ''

        this.paymentStatus = res.paymentStatus
        this.form.exchangerate = res.exchangerate
        this.payedAmount = res.payedAmount
        this.totalAmount = res.totalAmount
        this.form.purchaseDetailEditDtoList = res.purchaseDetailDtoList
        if (this.form.purchaseDetailEditDtoList.length) {
          for (const item of this.form.purchaseDetailEditDtoList) {
            this.total += item.price * item.quantity
          }
        }
        if (res.status === 0 && checkPermission(['ADMIN', 'PURCHASEORDER_EDIT']) && (this.$route.query.isReadOnly !== 'true' || this.form.remark === '系统自动生成')) {
          this.isReadOnly = false
        } else {
          this.isReadOnly = true
        }
      })
    },
    // 供应商模糊查询
    querySearch(queryString, cb) {
      const restaurants = this.supplierData
      const results = queryString ? restaurants.filter(this.createFilter(queryString)) : restaurants
      // 调用 callback 返回建议列表的数据
      cb(results)
    },
    createFilter(queryString) {
      return (restaurant) => {
        // 字符串透查询
        // return (restaurant.name.toLowerCase().indexOf(queryString.toLowerCase()) === 0)
        // 模糊查询
        return (restaurant.name.toLowerCase().indexOf(queryString.toLowerCase()) !== -1)
      }
    },
    // 选择供应商
    handleSelect(item) {
      console.log(item.name)
      this.form.supplierName = item.name
      this.form.supplierId = item.id
    },
    doSubmit(approvalDraft = false) {
      if (this.loading) return
      if (!this.form.userId) {
        this.$myWarningNotify('请选择采购员')
        return
      }
      this.$refs['form'].validate((valid) => {
        if (valid) {
          this.loading = true
          if (!this.form.id) {
            this.doAdd(approvalDraft)
          } else this.doEdit()
        } else {
          return false
        }
      })
    },
    doAdd(approvalDraft) {
      add(this.form, approvalDraft).then(res => {
        if (approvalDraft) {
          this.form.id = res.id
          this.$router.replace({
            query: { id: res.id, isReadOnly: 'true' }
          })
          this.getInfo()
          this.$mySuccessNotify('采购草稿已保存')
        } else {
          this.resetForm()
          this.$mySuccessNotify('添加成功')
        }
        this.loading = false
      }).catch(() => {
        this.loading = false
      })
    },
    submitPurchaseApproval() {
      if (this.approvalSubmitting) return
      this.approvalSubmitting = true
      startPurchaseApproval(this.form.id).then(() => {
        this.$mySuccessNotify('已提交主管审批')
        this.getInfo()
      }).catch(() => {
        // 错误提示由请求拦截器处理。
      }).finally(() => {
        this.approvalSubmitting = false
      })
    },
    doEdit() {
      edit(this.form).then(res => {
        this.$mySuccessNotify('修改成功')
        this.getInfo()
        this.loading = false
      }).catch(() => {
        this.loading = false
      })
    },
    // 获取采购单号
    getCode() {
      code().then(res => {
        this.form.orderSn = res
      })
    },
    // 选择商品
    clickCell(row, column, cell, event) {
      this.goodsUnit = row.goodsUnit
      this.spuId = row.id
      this.goodsName = row.name
      this.specsData = row.skudtos
      this.specification = row.skudtos[0].specification
      this.getSku(this.specification)
      this.dialog = false
    },
    // 规格价格 || SKU_SN
    getSku(data) {
      const selectPrice = this.specsData.find(item => item.specification === data)
      if (selectPrice) {
        this.price = selectPrice.buyPrice == null ? 0 : selectPrice.buyPrice
        this.skuSn = selectPrice.skuSn
      }
    },
    // 打开选择商品
    chooseStore() {
      this.dialog = true
    },
    // 获取商品列表
    getStoreList() {
      this.loading = true
      list({ page: this.page, size: this.size, name: this.storeName, categoryId: this.categoryId }).then(res => {
        this.storeData = res.list
        this.totalnum = res.total
        this.loading = false
      }).catch(err => {
        console.log(err)
        this.loading = false
      })
    },
    pageChange(e) {
      this.page = e
      this.getStoreList()
    },
    sizeChange(e) {
      this.page = 1
      this.size = e
      this.getStoreList()
    },
    // 查询商品名称
    toQuery() {
      this.getStoreList()
    },
    // 获取供应商
    getsSupplierList() {
      supplierList({ page: 1, size: 1000 }).then(res => {
        this.supplierData = res.list
      })
    },
    // 获取供应商id
    getSupplierId(data) {
      const selectSupplierId = this.supplierData.find(item => item.name === data)
      if (selectSupplierId) {
        this.form.supplierId = selectSupplierId.id
      }
    },
    // 获取采购员
    getUserList(id) {
      userList({ page: 1, size: 1000 }).then(res => {
        this.userData = res.list
        const saleUser = this.userData.find(item => item.id === id)
        if (saleUser && !this.form.id) {
          this.form.userName = saleUser.realName
          this.form.userId = saleUser.id
        }
      })
    },
    // 类目树
    getCategoryTree() {
      tree({ page: 1, size: 1000 }).then(res => {
        this.categoryTreeData = res.list.map(item => (this.$myUtils.deleteNullChildren(item)))
      })
    },
    // 币种
    getCurrencyTypeList() {
      currencyTypeList({ sort: 't.sort_by asc' }).then(res => {
        this.currencyTypeList = res.list
        if (!this.form.id) {
          this.form.currencyTypeId = res.list.find(item => {
            return item.isDefault === 1
          }).id
        }
        this.rmbType = res.list.find(item => {
          return item.name === '人民币'
        })
      })
    },
    // 采购员id
    selectBuyer(id) {
      const buyer = this.userData.find(item => item.id === id)
      this.form.userName = buyer ? buyer.realName : ''
    },
    // 回车添加内容
    addList() {
      if (this.quantity && this.goodsName) {
        let foreignPrice = ''
        let exchangerate = ''
        if (this.selectCurrencyType) {
          // foreignPrice = this.computedCurrencyTypePrice()
          foreignPrice = this.foreignPrice
          exchangerate = this.form.exchangerate
        }

        this.form.purchaseDetailEditDtoList.push({
          goodsName: this.goodsName,
          goodsUnit: this.goodsUnit,
          price: this.price,
          quantity: this.quantity,
          foreignPrice,
          exchangerate,
          currencyTypeId: this.form.currencyTypeId,
          skuSn: this.skuSn,
          spuId: this.spuId,
          specification: this.specification
        })
        // console.log(this.form.purchaseDetailEditDtoList)
        if (this.form.purchaseDetailEditDtoList.length) {
          for (var item of this.form.purchaseDetailEditDtoList) {
            this.numPrice = item.price * item.quantity
          }
        }
        this.total += this.numPrice
      } else {
        this.$myErrorNotify('请添加完整信息')
      }
    },
    // 删除一行规格row
    deleteSku(index) {
      this.total -= this.form.purchaseDetailEditDtoList[index].price * this.form.purchaseDetailEditDtoList[index].quantity
      this.form.purchaseDetailEditDtoList.splice(index, 1)
    },
    // 获取资金账户
    getCapitalList() {
      capitalList({ page: 1, size: 1000 }).then(res => {
        this.capitalData = res.list
      })
    },
    // 获取账号id
    getCapitalId(data) {
      const selectCapitalId = this.capitalData.find(item => item.name === data)
      if (selectCapitalId) {
        this.payFrom.accountId = selectCapitalId.id
      }
    },
    // 付款
    goPay() {
      this.payFrom.purchaseOrderId = this.form.id
      pay(this.payFrom).then(res => {
        this.$mySuccessNotify('付款成功')
        this.payDialog = false
        this.getInfo()
      }).catch(err => {
        this.$myErrorNotify('付款失败')
        this.payDialog = false
      })
    },
    // 获取仓库
    getStoreHourseList() {
      hourseList({ page: 1, size: 1000 }).then(res => {
        this.houserData = res.list
        console.log(this.houserData)
        if (this.houserData.length === 1 && this.form.status === 30) {
          this.houseName = this.houserData[0].name
          this.hourseId = this.houserData[0].id
          this.getWaitForInboundList(this.hourseId)
        }
      })
    },
    // 获取当前时间
    nowCreated() {
      var aData = new Date()
      const nowDate = aData.getFullYear() + '-' + (aData.getMonth() + 1) + '-' + aData.getDate() + ' ' + (aData.getHours() + 1) + ':' + (aData.getMinutes() + 1) + ':' + (aData.getSeconds() + 1)
      return nowDate
    },
    // 获取仓库id
    getHouseId(data) {
      const selectHouseId = this.houserData.find(item => item.name === data)
      if (selectHouseId) {
        this.hourseId = selectHouseId.id
      }
      this.getWaitForInboundList(this.hourseId)
    },
    // 获取待入库列表
    getWaitForInboundList(houseId) {
      this.loading = true
      if (checkPermission(['ADMIN', 'PURCHASEORDER_INBOUND'])) {
        waitForInboundList({ id: this.form.id, storehouseId: houseId }).then(res => {
          this.pendingHouseData = res
          this.loading = false
        }).catch(err => {
          console.log(err)
          this.loading = false
        })
      }
    },
    // 入库操作
    intoWarehous() {
      this.intoDialog = true
    },
    // 确定入库
    confilrm() {
      if (this.loading || this.inboundSubmitting) return
      if (!this.hourseId || !this.intoTime) {
        this.$myWarningNotify('请选择仓库和入库时间')
        return
      }
      const details = []
      for (const item of this.pendingHouseData) {
        const quantity = String(item.waitInboundQuantity).trim()
        const remaining = Math.max(0, Math.round((Number(item.quantity) - Number(item.inboundQuantity || 0)) * 10000) / 10000)
        if (!/^\d+(?:\.\d{0,4})?$/.test(quantity) || Number(quantity) > remaining) {
          this.$myWarningNotify(`${item.goodsName}的入库数量须在0至${remaining}之间，最多4位小数`)
          return
        }
        if (Number(quantity) > 0) {
          details.push({ inboundQuantity: quantity, purchaseDetailId: item.id })
        }
      }
      if (!details.length) {
        this.$myWarningNotify('请填写本次入库数量')
        return
      }
      this.inboundSubmitting = true
      inbound({
        storehouseId: this.hourseId,
        orderId: this.form.id,
        inboundTime: this.intoTime,
        inboundDetailList: details
      }).then(() => {
        this.$mySuccessNotify('入库成功')
        this.intoDialog = false
        this.getInfo()
      }).catch(() => {
        // 保留表单，便于更正。
      }).finally(() => {
        this.inboundSubmitting = false
      })
    },
    openAudit(id) {
      this.$refs.audit.auditForm.id = id
      this.$refs.audit.auditDialog = true
    },
    openTesting(id) {
      this.$refs.testing.auditForm.id = id
      this.$refs.testing.testingDialog = true
    },
    // 打印
    goPrint(id) {
      this.$router.push(`/purchasePrint?id=${id}`)
    },
    selectCurrentyType(e) {
      const obj = this.currencyTypeList.find(item => {
        return item.id === e
      })
      this.currencyTypeName = obj.name
      this.form.exchangerate = obj.exchangerate
      this.computedCurrencyTypePrice()
    },
    resetForm() {
      this.dialog = false
      this.$refs['form'].resetFields()
      this.form = {
        id: '',
        orderSn: '',
        userId: '',
        userName: '',
        occurTime: this.$myUtils.nowCreated(),
        supplierId: '',
        supplierName: '',
        status: 0,
        remark: '',
        sortBy: 99,
        updateTime: '',
        createUserName: '',
        updateUserName: '',
        tenantId: '',
        deptId: '',
        currencyTypeId: '',
        purchaseDetailEditDtoList: []
      }
      this.goodsName = ''
      this.goodsUnit = ''
      this.price = ''
      this.quantity = ''
      this.skuSn = ''
      this.specification = ''
      this.spuId = ''
      this.technology = ''
      this.total = 0
      this.numPrice = 0
      this.getCode()
      this.getUserList(this.$store.state.user.user.id)
    },
    inputRate() {
      this.computedCurrencyTypePrice()
    }
  }
}
</script>

<style scoped>
  .container {
    padding: 20px 10px 10px 20px;
    background-color: #fff;
  }
  .footer-btn {
    margin-top: 20px;
    text-align: center;
  }
  .warehousing {
    display: inline-block;
    width: 50px;
    height: 50px;
    border-radius: 50%;
    font-size: 15px;
    background-color: #ffffff;
    text-align: center;
    cursor: pointer;
    border: 1px solid #C0C0C0;
    line-height: 50px;
  }
  .is-warehousing {
    display: inline-block;
    width: 50px;
    height: 50px;
    color: white;
    border-radius: 50%;
    font-size: 12px;
    background-color: #1F7AF9;
    text-align: center;
    cursor: pointer;
    border: 1px solid #C0C0C0;
    line-height: 50px;
  }
  .footer-intoWare {
    text-align: center;
    margin-top: 10px;
  }
  .process {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding-top: 20px;
    color: #1F7AF9;
  }
</style>
