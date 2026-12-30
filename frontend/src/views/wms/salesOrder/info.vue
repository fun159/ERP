<template>
  <div class="container">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="100px">
      <!--新增商品数据-->
      <div style="background-color: #fff;">
        <el-row style="margin-left: 20px;">
          <el-col :span="24">
            <div v-if="form.id && isReadOnly" style="display:inline-block;">
              <div v-if="form.outboundStatus === 1 && checkPermission(['ADMIN', 'SALESORDER_OUTBOUND'])" class="is-warehousing">已出库</div>
              <div v-else-if="(form.status === 20 || form.status === 30) && checkPermission(['ADMIN', 'SALESORDER_OUTBOUND'])" class="warehousing" @click="outWarehous">出库</div>
              <el-button v-if="paymentStatus !== 1 && checkPermission(['ADMIN', 'SALESORDER_PAY'])" type="warning" size="mini" style="margin-left: 10px" @click="payDialog = true">收款</el-button>
              <el-button v-else-if="paymentStatus === 1 && checkPermission(['ADMIN', 'SALESORDER_PAY'])" type="warning" size="mini" style="margin-left: 10px">已收款</el-button>
              <el-button type="primary" size="mini" style="margin-left: 10px" @click="goPrint(form.id)">打印销售单</el-button>
              <el-button type="primary" size="mini" style="margin-left: 10px" @click="goReceiptPrint(form.id)">打印送货单</el-button>
              <el-button v-if="(form.status === 20 || form.status === 30) && form.outboundStatus === 1 && checkPermission(['ADMIN', 'SALESORDER_SELECT'])" type="success" size="mini" style="margin-left: 10px" @click="doSign">签收结单</el-button>
              <el-button v-if="(checkPermission(['ADMIN', 'SALESORDER_AUDIT']) && form.status === 10) || (checkPermission(['ADMIN', 'SALESORDER_FINANCE_AUDIT']) && form.status === 11)" type="primary" size="mini" @click="openAudit(form.id)">审核</el-button>
            </div>
            <div style="display:inline-block;margin-left: 10px">
              <el-button v-if="!isReadOnly" type="success" size="mini" @click="doSubmit">提交</el-button>
              <el-button type="info" size="mini" @click="goBack">返回</el-button>
            </div>
          </el-col>

        </el-row>
        <el-row style="margin-top: 20px">
          <el-col :span="8">
            <el-form-item label="销售单号" prop="orderSn">
              <el-input :readonly="true" v-model="form.orderSn" placeholder="单号" maxlength="20" style="width: 200px"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="销售员" prop="userName">
              <el-select v-model="form.userName" :disabled="isReadOnly" placeholder="请选择" @change="getUserId">
                <el-option v-for="(item, index) in userData" :key="index" :label="item.realName" :value="item.realName"/>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="销售时间" prop="occurTime">
              <el-date-picker
                :disabled="isReadOnly"
                v-model="form.occurTime"
                type="datetime"
                placeholder="选择日期时间"
                format="yyyy-MM-dd HH:mm:ss"
                value-format="yyyy-MM-dd HH:mm:ss"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="8">
            <el-form-item label="关联合同" prop="relateContractName">
              <el-select v-model="form.relateContractName" :disabled="isReadOnly" clearable placeholder="请选择" @change="getContractId">
                <el-option v-for="(item, index) in contractData" :key="index" :label="item.name" :value="item.name"/>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="客户名称" prop="customerName">
              <el-autocomplete
                v-model="form.customerName"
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
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" :readonly="isReadOnly" type="textarea" placeholder="备注" maxlength="50" show-word-limit style="width: 220px"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="8">
            <el-form-item label="付款天数" prop="payDay">
              <el-input-number v-model="form.payDay" :readonly="isReadOnly" :min="1" placeholder="付款天数" show-word-limit style="width: 200px"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="包装数量" prop="packNumber">
              <el-input-number v-model="form.packNumber" :readonly="isReadOnly" :min="1" placeholder="包装数量" show-word-limit style="width: 200px"/>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="8">
            <el-form-item label="币种" prop="currencyTypeId" style="width: 270px;">
              <el-select v-model="form.currencyTypeId" :disabled="isReadOnly" clearable placeholder="请选择" style="width: 150px" @change="selectCurrentyType">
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
              <span v-else-if="form.status === 10" style="color: turquoise;font-weight: 800;">待经理审核</span>
              <span v-else-if="form.status === 11" style="color: turquoise;font-weight: 800;">待财务审核</span>
              <span v-else-if="form.status === 20" style="color: blue;font-weight: 800;">待仓管出库</span>
              <span v-else-if="form.status === 30" style="color: purple;font-weight: 800;">待仓库主管生产派单</span>
              <span v-else-if="form.status === 90" style="color: green;font-weight: 800;">完成</span>
              <span v-else-if="form.status === -1" style="color: red;font-weight: 800;">审核失败</span>
              <span v-else>暂无状态</span>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="仓库" prop="storehouseId">
              <el-select v-model="form.storehouseId" :disabled="isReadOnly" placeholder="请选择" clearable >
                <el-option v-for="item in houserData" :key="item.id" :label="item.name" :value="item.id"/>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider content-position="left">公司信息</el-divider>
        <el-row>
          <el-col :span="8">
            <el-form-item label="公司名称" >
              <el-select v-model="form.companyId" :disabled="isReadOnly" clearable placeholder="请选择" @change="getCompanyId">
                <el-option v-for="(item, index) in companyList" :key="index" :label="item.name" :value="item.id"/>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="公司电话" >
              <el-input v-model="form.companyDto.phone" :readonly="true" placeholder="电话" maxlength="20" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="传真" prop="fax">
              <el-input v-model="form.companyDto.fax" :readonly="isReadOnly" placeholder="传真" maxlength="20" />
            </el-form-item>
          </el-col>

        </el-row>
        <el-row>
          <el-col :span="8">
            <el-form-item label="邮箱" >
              <el-input v-model="form.companyDto.email" :readonly="true" placeholder="邮箱" maxlength="20" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="网址" >
              <el-input v-model="form.companyDto.website" :readonly="isReadOnly" placeholder="网址" maxlength="20" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="地址" >
              <el-input v-model="form.companyDto.address" :readonly="isReadOnly" type="textarea" placeholder="地址" maxlength="50" show-word-limit />
            </el-form-item>
          </el-col>
        </el-row>
        <el-divider content-position="left">商品信息</el-divider>
        <div v-if="!isReadOnly">
          <el-row>
            <el-col :span="8">
              <el-form-item label="商品名称" prop="goodsName">
                <el-input v-model="goodsName" placeholder="商品名称" maxlength="20" style="width: 200px" @focus="chooseStore"/>
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="单位" prop="goodsUnit">
                <el-input v-model="goodsUnit" :min="1" :max="99999" label="型号" controls-position="right" style="width: 200px;" />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="规格" prop="specification">
                <el-select v-model="specification" placeholder="请选择" style="width: 220px" @change="getSku">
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
              <el-form-item label="价格" prop="price">
                <el-input v-model="price" placeholder="价格" onkeyup="this.value = this.value.replace(/[^\d.]/g,'');" maxlength="20" style="width: 200px"/>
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
      <!--表格渲染-->
      <el-table :data="form.salesOrderDetailEditDtoList" size="small" border style="width: 100%;margin-top: 20px">
        <el-table-column type="index" label="序号" align="center" />
        <el-table-column prop="goodsName" label="商品名称"/>
        <el-table-column prop="goodsUnit" label="单位"/>
        <el-table-column prop="specification" label="规格"/>
        <el-table-column v-if="selectCurrencyType && form.currencyTypeId" :label="`价格(${currencyTypeName})`" prop="foreignPrice"/>
        <el-table-column v-if="selectCurrencyType && form.currencyTypeId" prop="exchangerate" label="汇率"/>
        <el-table-column prop="price" label="价格"/>
        <el-table-column prop="quantity" label="销售数量"/>
        <el-table-column prop="quantity" label="客户商品名称" width="180">
          <template slot-scope="scope">
            <el-input :readonly="isReadOnly" v-model="scope.row.displayGoodsName" size="mini" style="width: 150px;"/>
          </template>
        </el-table-column>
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

      <!-- A：关联单据（生产计划、销售出库单） -->
      <div v-if="form.id" style="margin-top: 20px;">
        <div style="font-weight: 600; margin-bottom: 8px;">关联单据</div>
        <el-table :data="relatedBills" size="small" border style="width: 100%" empty-text="暂无关联单据">
          <el-table-column type="index" label="序号" align="center" width="60"/>
          <el-table-column label="单据类型" width="120">
            <template slot-scope="scope">
              <span v-if="scope.row.billType === 'PLAN'">生产计划</span>
              <span v-else-if="scope.row.billType === 'OUTBOUND'">销售出库单</span>
              <span v-else>{{ scope.row.billType }}</span>
            </template>
          </el-table-column>
          <el-table-column prop="orderSn" label="单据编号"/>
          <el-table-column label="状态/数量" width="160">
            <template slot-scope="scope">
              <span v-if="scope.row.billType === 'PLAN'">状态：{{ planStatusLabel(scope.row.status) }}</span>
              <span v-else>出库数量：{{ scope.row.quantity }}</span>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="180"/>
        </el-table>
      </div>
      <span>总金额：{{ Number(total).toFixed(2) }}</span>
    </div>
    <approvalOpinion v-if="isReadOnly" ref="approvalOpinion"/>
    <!--商品弹框-->
    <el-dialog :append-to-body="true" :visible.sync="dialog" title="商品" width="900px">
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

    <!--收款弹框-->
    <el-dialog :append-to-body="true" :visible.sync="payDialog" :close-on-click-modal="false" title="付款" width="500px">
      <el-form ref="payForm" :model="receivablesFrom" label-width="120px">
        <el-form-item label="资金账户">
          <el-select v-model="capitalName" placeholder="请选择" style="margin-right: 10px" @change="getCapitalId">
            <el-option v-for="(item, index) in capitalData" :key="index" :label="item.name" :value="item.name"/>
          </el-select>
        </el-form-item>
        <el-form-item label="本次收款时间">
          <el-date-picker v-model="receivablesFrom.payTime" type="date" placeholder="入库时间" format="yyyy-MM-dd" value-format="yyyy-MM-dd HH:mm:ss" style="width: 200px;"/>
        </el-form-item>
        <el-form-item label="本次收款金额">
          <el-input v-model="receivablesFrom.payAmount" onkeyup="this.value = this.value.replace(/[^\d.]/g,'');" style="width: 200px;"/>
        </el-form-item>
        <el-form-item label="剩余未收金额">
          <el-input :value="balancePrice" :readonly="true" style="width:200px;"/>
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="receivablesFrom.remark" type="textarea" style="width:200px;"/>
        </el-form-item>
      </el-form>
      <div class="footer-intoWare">
        <el-button type="success" size="mini" @click="goPay">确定</el-button>
        <el-button type="info" size="mini" @click="payDialog = false">取消</el-button>
      </div>
    </el-dialog>

    <!--出库弹框-->
    <el-dialog :append-to-body="true" :visible.sync="outDialog" :close-on-click-modal="false" title="出库" width="1000px">
      <div>
        <span>仓库：</span>
        <el-select v-model="hourseId" placeholder="请选择" style="margin-right: 10px" @change="getHouseId">
          <el-option v-for="item in houserData" :key="item.id" :label="item.name" :value="item.id"/>
        </el-select>
        <span>出库时间：</span>
        <el-date-picker
          v-model="outTime"
          type="date"
          placeholder="出库时间"
          format="yyyy-MM-dd"
          value-format="yyyy-MM-dd HH:mm:ss"
          style="width: 200px;"/>
      </div>
      <el-table v-loading="loading" ref="multipleTable" :data="pendingHouseData" size="small" border style="width: 100%;margin-top: 5px">
        <el-table-column prop="goodsName" label="商品名称"/>
        <el-table-column prop="orderSn" label="货号" width="150"/>
        <el-table-column prop="specification" label="规格"/>
        <el-table-column prop="goodsUnit" label="单位"/>
        <el-table-column prop="stock" label="可用库存">
          <template slot-scope="scope">
            <span v-if="scope.row.stock">{{ scope.row.stock }}</span>
            <span v-else>0</span>
          </template>
        </el-table-column>
        <el-table-column prop="quantity" label="数量"/>
        <el-table-column prop="outboundQuantity" label="已出库数">
          <template slot-scope="scope">
            <span v-if="scope.row.outboundQuantity">{{ scope.row.outboundQuantity }}</span>
            <span v-else>0</span>
          </template>
        </el-table-column>
        <el-table-column prop="waitOutboundQuantity" label="本次出库数" width="140">
          <template slot-scope="scope">
            <el-input v-model="scope.row.waitOutboundQuantity" size="mini" style="width: 100px"/>
          </template>
        </el-table-column>
      </el-table>
      <div class="footer-intoWare">
        <el-button :loading="outboundSubmitting" :disabled="loading" type="success" size="mini" @click="confilrm">确定</el-button>
        <el-button type="info" size="mini" @click="outDialog = false">取消</el-button>
      </div>
    </el-dialog>

    <!--审核弹框-->
    <audit ref="audit" :spu_this="this"/>
    <!--审核流程弹框-->
    <process ref="process"/>
  </div>
</template>

<script>
// import globalRules from '@/utils/rules'
import { mapGetters } from 'vuex'
import checkPermission from '@/utils/permission'
import { list } from '@/api/wms/spu'
import { list as capitalList } from '@/api/maindata/capitalAccount'
import { list as contractList } from '@/api/contract/contract'
import { list as companyList } from '@/api/maindata/company'
import { list as hourseList } from '@/api/maindata/storehouse'
import { list as customerList } from '@/api/maindata/customer'
import { list as userList } from '@/api/user'
import { add, edit, info, code, waitForOutboundList, outbound, income, sign, relatedOrders } from '@/api/wms/salesOrder'
import { list as currencyTypeList } from '@/api/maindata/currencyType'

import audit from './audit'
import approvalOpinion from '@/views/wms/approvalOpinion'
import process from '@/views/wms/process'
import { tree } from '@/api/maindata/category'
import Treeselect from '@riophae/vue-treeselect'
import '@riophae/vue-treeselect/dist/vue-treeselect.css'

import initDict from '@/mixins/initDict'
export default {
  components: { audit, approvalOpinion, process, Treeselect },
  mixins: [initDict],
  data() {
    return {
      loading: false, dialog: false, isReadOnly: false, storeName: '', storeData: [], specsData: [], userData: [], contractData: [], customerData: [],
      total: 0, numPrice: 0, page: 1, size: 10, totalnum: 0, outDialog: false, houseName: '', houserData: [], pendingHouseData: [], outTime: this.nowCreated(), hourseId: '',
      payDialog: false, capitalData: [], capitalName: '', categoryId: null, categoryTreeData: [], currencyTypeList: [], rmbType: '', foreignPrice: '',
      companyList: [],
      relatedBills: [],
      outboundSubmitting: false,
      rules: {
        orderSn: [
          { required: true, message: '请输入单号', trigger: 'blur' }
        ],
        userId: [
          { required: true, message: '请输入销售员id', trigger: 'blur' }
        ],
        customerId: [
          { required: true, message: '请输入客户id', trigger: 'blur' }
        ],
        userName: [
          { required: true, message: '请选择销售员', trigger: 'change' }
        ],
        customerName: [
          { required: true, message: '请选择客户', trigger: 'change' }
        ]
      },
      receivablesFrom: {
        accountId: '',
        payAmount: 0,
        payTime: this.nowCreated(),
        remark: '',
        salesOrderId: ''
      },
      paymentStatus: 0,
      totalAmount: 0,
      payedAmount: 0,
      // 回车添加的数据
      goodsName: '',
      goodsUnit: '',
      price: '',
      quantity: '',
      skuSn: '',
      specification: '',
      spuId: '',
      technology: '',
      userList: [],
      currencyTypeName: '',
      form: {
        id: '',
        orderSn: '',
        userId: '',
        userName: '',
        occurTime: this.$myUtils.nowCreated(),
        relateContractId: '',
        relateContractName: '',
        customerId: '',
        customerName: '',
        isMiddleman: '',
        middlemanId: '',
        isForeignTradeCop: '',
        foreignTradeCopName: '',
        middlemanName: '',
        foreignTradeCopId: '',
        status: '',
        outboundStatus: '',
        paymentStatus: '',
        remark: '',
        sortBy: 99,
        updateTime: '',
        createUserName: '',
        updateUserName: '',
        exchangerate: '',
        tenantId: '',
        deptId: '',
        currencyTypeId: '',
        salesOrderDetailEditDtoList: [],
        storehouseId: '',
        companyDto: {}
      }
    }
  },
  computed: {
    ...mapGetters([
      'user'
    ]),
    balancePrice() {
      return this.totalAmount - this.payedAmount
    },
    selectCurrencyType() {
      if (this.form.currencyTypeId === this.rmbType.id) {
        return false
      }
      return true
    }
    // computedCurrencyTypePrice() {
    //   return (this.price / this.form.exchangerate).toFixed(2)
    // }
  },
  created() {
    if (this.$route.query.isReadOnly) {
      this.isReadOnly = true
    }
    this.$nextTick(() => {
      this.getDict('salesOrder_status')
      this.getDict('productPlan_status')
      this.form.id = this.$route.query.id
      this.receivablesFrom.salesOrderId = this.$route.query.id
      if (this.form.id) {
        this.getInfo()
      } else {
        this.getCode()
      }
    })
    this.getStoreList()
    if (!this.isReadOnly) {
      this.getUserList(this.$store.state.user.user.id)
    }
    this.getContractList()
    this.getCompanyList()
    this.getCustomerList()
    this.getCapitalList()
    this.getCategoryTree()
    this.getCurrencyTypeList()
    this.getStoreHourseList()
  },
  methods: {
    planStatusLabel(status) {
      const entry = (this.dict.productPlan_status || []).find(item => Number(item.value) === Number(status))
      return entry ? entry.label : '未知状态'
    },
    checkPermission,
    computedCurrencyTypePrice() {
      // return (this.price / this.form.exchangerate).toFixed(2)
      this.price = (this.foreignPrice * this.form.exchangerate).toFixed(2)
    },
    goBack() {
      this.$myUtils.closeCurrentTabAndGoTo(this)
    },
    // 加载关联单据：生产计划与销售出库单
    loadRelated(orderSn) {
      if (!orderSn) return
      relatedOrders(orderSn).then(res => {
        this.relatedBills = res || []
      }).catch(() => {
        this.relatedBills = []
      })
    },
    // 签收结单
    doSign() {
      this.$confirm('确认客户已签收，订单结单？结单后订单不可再修改。', '签收结单', {
        confirmButtonText: '确认签收',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        sign(this.form.id).then(() => {
          this.$message({ message: '签收成功，订单已完成', type: 'success' })
          this.getInfo()
        }).catch(err => {
          this.$message({ message: (err && err.message) || '签收失败', type: 'error' })
        })
      }).catch(() => {})
    },
    getInfo() {
      this.loading = true
      const _this = this
      info(this.form.id).then(res => {
        if (_this.isReadOnly) {
          _this.$refs.approvalOpinion.orderSn = res.orderSn
          _this.$refs.approvalOpinion.getApprovalCommentList()
          // _this.$refs.approvalOpinion.getTaskTodoList()
        }
        this.form.status = res.status
        this.form.orderSn = res.orderSn
        this.form.outboundStatus = res.outboundStatus
        this.form.userId = res.userId
        this.form.userName = res.userName
        this.form.occurTime = res.occurTime
        this.form.relateContractName = res.relateContractName
        this.form.relateContractId = res.relateContractId
        this.form.customerName = res.customerName
        this.form.customerId = res.customerId
        this.form.remark = res.remark
        this.form.exchangerate = res.exchangerate
        this.form.currencyTypeId = res.currencyTypeId
        this.form.storehouseId = res.storehouseId
        this.form.companyId = res.companyId
        this.form.payDay = res.payDay
        this.form.packNumber = res.packNumber
        this.form.companyDto = res.companyDto || {}

        const currency = this.currencyTypeList.find(item => item.id === res.currencyTypeId)
        this.currencyTypeName = currency ? currency.name : ''
        this.payedAmount = res.payedAmount
        this.totalAmount = res.totalAmount
        this.receivablesFrom.payAmount = (this.totalAmount - this.payedAmount) || 0
        this.paymentStatus = res.paymentStatus
        this.form.salesOrderDetailEditDtoList = res.salesOrderDetailDtoList
        if (this.form.salesOrderDetailEditDtoList.length) {
          for (const item of this.form.salesOrderDetailEditDtoList) {
            this.numPrice = item.price * item.quantity
          }
        }
        this.total = 0
        this.total += this.totalAmount
        this.loadRelated(res.orderSn)
        this.loading = false
      }).catch(err => {
        console.log(err)
        this.loading = false
      })
    },
    doSubmit() {
      if (this.loading) return
      const details = this.form.salesOrderDetailEditDtoList
      if (!details.length) {
        this.$myWarningNotify('请新增商品或配料')
        return
      }
      if (details.some(item => !this.validSalesQuantity(item.quantity))) {
        this.$myWarningNotify('销售数量必须大于0，最多保留4位小数')
        return
      }
      this.$refs['form'].validate((valid) => {
        if (valid) {
          this.loading = true
          if (!this.form.id) {
            this.doAdd()
          } else this.doEdit()
        } else {
          return false
        }
      })
    },
    doAdd() {
      // console.log(this.form)
      if (this.form.salesOrderDetailEditDtoList.length > 0) {
        add(this.form).then(res => {
          this.resetForm()
          this.$mySuccessNotify('添加成功')
          this.form.id = res.id
          this.isReadOnly = true
          this.getInfo()
        }).catch(err => {
          this.loading = false
          this.$myErrorNotify(err.message || '添加失败')
        })
      } else {
        this.$myErrorNotify('请新增商品/配料')
      }
    },
    doEdit() {
      if (this.form.salesOrderDetailEditDtoList.length > 0) {
        edit(this.form).then(res => {
          this.resetForm()
          this.$mySuccessNotify('修改成功')
          this.loading = false
        }).catch(err => {
          this.loading = false
          this.$myErrorNotify(err.message || '修改失败')
        })
      } else {
        this.$myErrorNotify('请新增商品/配料')
      }
    },
    // 获取销售单号
    getCode() {
      code().then(res => {
        this.form.orderSn = res
      }).catch(err => {
        console.log(err)
      })
    },
    // 获取客户
    getCustomerList() {
      customerList({ page: 1, size: 1000 }).then(res => {
        this.customerData = res.list
      })
    },
    // 获取客户id
    getCustomerId(data) {
      const chooseCustomerId = this.customerData.find(item => item.name === data)
      if (chooseCustomerId) {
        this.form.customerId = chooseCustomerId.id
      }
    },
    // 获取合同
    getContractList() {
      contractList({ page: 1, size: 1000 }).then(res => {
        this.contractData = res.list
      })
    },
    // 获取公司列表
    getCompanyList() {
      companyList({ page: 1, size: 1000 }).then(res => {
        this.companyList = res.list
      })
    },
    // 获取合同id
    getContractId(data) {
      const chooseId = this.contractData.find(item => item.name === data)
      if (chooseId) {
        this.form.relateContractId = chooseId.id
      }
    },
    // 获取公司id
    getCompanyId(data) {
      debugger
      const chooseCompany = this.companyList.find(item => item.id === data)
      if (chooseCompany) {
        this.form.companyId = chooseCompany.id
        this.form.companyDto = chooseCompany
      }
    },
    // 获取销售员
    getUserList(id) {
      userList({ page: 1, size: 1000 }).then(res => {
        this.userData = res.list
        const saleUser = this.userData.find(item => item.id === id)
        if (saleUser) {
          this.form.userName = saleUser.realName
          this.form.userId = saleUser.id
        }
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
    // 销售员id
    getUserId(data) {
      const selectId = this.userData.find(item => item.realName === data)
      if (selectId) {
        this.form.userId = selectId.id
      }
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
    // 分页器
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
      this.page = 1
      this.getStoreList()
    },
    // 打开选择商品
    chooseStore() {
      this.dialog = true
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
        this.price = selectPrice.retailPrice
        this.skuSn = selectPrice.skuSn
      }
    },
    // 类目树
    getCategoryTree() {
      tree({ page: 1, size: 1000 }).then(res => {
        this.categoryTreeData = res.list.map(item => (this.$myUtils.deleteNullChildren(item)))
      })
    },
    // 回车添加内容
    validSalesQuantity(value) {
      return Number(value) > 0 && /^\d+(?:\.\d{0,4})?$/.test(String(value).trim())
    },
    addList() {
      if (!this.validSalesQuantity(this.quantity)) {
        this.$myWarningNotify('销售数量必须大于0，最多保留4位小数')
        return
      }
      if (this.goodsName) {
        let foreignPrice = ''
        let exchangerate = ''
        if (this.selectCurrencyType) {
          // foreignPrice = this.computedCurrencyTypePrice()
          foreignPrice = this.foreignPrice
          exchangerate = this.form.exchangerate
        }
        this.form.salesOrderDetailEditDtoList.push({
          displayGoodsName: '',
          goodsName: this.goodsName,
          goodsUnit: this.goodsUnit,
          price: this.price,
          quantity: this.quantity,
          currencyTypeId: this.form.currencyTypeId,
          foreignPrice,
          exchangerate,
          skuSn: this.skuSn,
          spuId: this.spuId,
          specification: this.specification
        })
        if (this.form.salesOrderDetailEditDtoList.length) {
          for (const item of this.form.salesOrderDetailEditDtoList) {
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
      this.total -= this.form.salesOrderDetailEditDtoList[index].price * this.form.salesOrderDetailEditDtoList[index].quantity
      this.form.salesOrderDetailEditDtoList.splice(index, 1)
    },
    // 入库操作
    outWarehous() {
      this.outDialog = true
      this.form.storehouseId && (this.hourseId = this.form.storehouseId)
      this.getStoreHourseList()

      this.hourseId && this.getWaitForOutboundList(this.hourseId)
    },
    // 获取当前时间
    nowCreated() {
      const aData = new Date()
      const nowDate = aData.getFullYear() + '-' + (aData.getMonth() + 1) + '-' + aData.getDate() + ' ' + (aData.getHours() + 1) + ':' + (aData.getMinutes() + 1) + ':' + (aData.getSeconds() + 1)
      return nowDate
    },
    // 获取仓库
    getStoreHourseList() {
      hourseList({ page: 1, size: 1000 }).then(res => {
        this.houserData = res.list
        // if (this.houserData.length === 1 && this.form.status === 20) {
        //   this.houseName = this.houserData[0].name
        //   this.hourseId = this.houserData[0].id
        //   this.getWaitForOutboundList(this.hourseId)
        // }
      })
    },
    // 获取仓库id
    getHouseId() {
      this.getWaitForOutboundList(this.hourseId)
    },
    // 获取待入库列表
    getWaitForOutboundList(houseId) {
      this.loading = true
      waitForOutboundList({ id: this.form.id, storehouseId: houseId }).then(res => {
        this.pendingHouseData = res
        this.loading = false
      }).catch(err => {
        console.log(err)
        this.loading = false
      })
    },
    // 入库
    outInbound() {
      const SalesOutboundDto = {}
      SalesOutboundDto.storehouseId = this.hourseId
      SalesOutboundDto.orderId = this.form.id
      SalesOutboundDto.outboundTime = this.outTime
      SalesOutboundDto.outboundDetailList = this.pendingHouseData.map(item => ({ outboundQuantity: item.waitOutboundQuantity, salesDetailId: item.id }))
      this.outboundSubmitting = true
      outbound(SalesOutboundDto).then(() => {
        this.$mySuccessNotify('成功')
        this.outDialog = false
        this.hourseId = ''
        this.houseName = ''
        this.pendingHouseData = []
        this.getInfo()
      }).catch(() => {
        // 错误提示由请求拦截器处理。
      }).finally(() => {
        this.outboundSubmitting = false
      })
    },
    // 确定出库
    confilrm() {
      if (this.loading || this.outboundSubmitting) return
      if (this.hourseId && this.outTime) {
        this.outInbound()
      } else {
        this.$myWarningNotify('请选择仓库')
      }
    },
    // 打印
    goPrint(id) {
      this.$router.push(`/salesPrint?id=${id}`)
    },
    // 打印收货单
    goReceiptPrint(id) {
      this.$router.push(`/receiptPrint?id=${id}`)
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
        this.receivablesFrom.accountId = selectCapitalId.id
      }
    },
    // 付款
    goPay() {
      this.receivablesFrom.salesOrderId = this.form.id
      // console.log(this.receivablesFrom)
      income(this.receivablesFrom).then(res => {
        this.$mySuccessNotify('付款成功')
        this.resetCountpay()
        setTimeout(() => {
          this.getInfo()
        }, 1000)
        this.payDialog = false
      }).catch(err => {
        this.$myErrorNotify('付款失败')
        this.payDialog = false
      })
    },
    resetCountpay() {
      this.capitalName = ''
      this.receivablesFrom = {
        accountId: '',
        payAmount: 0,
        payTime: this.nowCreated(),
        remark: '',
        salesOrderId: this.$route.query.id
      }
    },
    openAudit(id) {
      this.$refs.audit.open(id)
    },
    querySearch(queryString, cb) {
      const restaurants = this.customerData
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
    handleSelect(item) {
      console.log(item.name)
      this.form.customerName = item.name
      this.form.customerId = item.id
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
        relateContractId: '',
        relateContractName: '',
        customerId: '',
        customerName: '',
        isMiddleman: '',
        middlemanId: '',
        isForeignTradeCop: '',
        foreignTradeCopName: '',
        middlemanName: '',
        foreignTradeCopId: '',
        status: '',
        outboundStatus: '',
        paymentStatus: '',
        remark: '',
        sortBy: 99,
        updateTime: '',
        createUserName: '',
        updateUserName: '',
        tenantId: '',
        deptId: '',
        salesOrderDetailEditDtoList: [],
        storehouseId: '',
        companyId: '',
        payDay: 0,
        packNumber: 0,
        companyDto: {}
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
  .el-table__header{
    width: 100% !important;
  }
  .el-table__body{
    width: 100% !important;
  }
  .container {
    padding: 20px 10px 10px 20px;
    background-color: #fff;
  }
  .footer-btn {
    display: inline-block;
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
