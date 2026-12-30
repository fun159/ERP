<template>
  <div class="container">
    <el-form ref="form" :model="form" :inline="true" :rules="rules" size="small" label-width="90px">
      <el-row style="margin-bottom: 20px;">
        <el-button v-if="(inboundStatus === 0 && form.status === 30 )&& checkPermission(['ADMIN', 'PRODUCTPLAN_INBOUND'])" size="mini" type="primary" style="margin-left: 20px;margin-bottom: 10px" @click="inBoundState(form.id)">入库</el-button>
        <el-button v-else-if="inboundStatus === 1 && checkPermission(['ADMIN', 'PRODUCTPLAN_INBOUND'])" size="mini" type="success" style="margin-left: 20px;margin-bottom: 10px">已入库</el-button>
        <el-button v-if="!readOnly" type="success" size="mini" @click="submit">提交</el-button>
        <el-button v-if="readOnly && form.status === 20 && checkPermission(['ADMIN', 'PRODUCTPLAN_PICK_MATERIAL'])" type="success" size="mini" @click="goPlan">生成生产计划</el-button>
        <!--(form.status !== 30 && form.status !== 90 && form.status !== 0)-->
        <el-button type="info" size="mini" @click="goBack">返回</el-button>
        <el-button v-if="form.status >= 20" type="success" size="mini" @click="goPrint(form.id)">打印领料单</el-button>
        <div v-if="form.outboundStatus === 1" class="is-warehousing">领料已出库</div>
        <el-tag v-else-if="form.status === 25" type="warning" size="small">领料待仓库确认</el-tag>
        <el-button v-if="form.status === 25 && checkPermission(['ADMIN', 'PRODUCTPLAN_OUTBOUND'])" size="mini" type="success" @click="goOutWarehous(form.id)">领料出库</el-button>
      </el-row>
      <el-row>
        <el-col :span="8">
          <el-form-item label="生产单号" prop="orderSn">
            <el-input :readonly="true" v-model="form.orderSn" placeholder="生产单号" maxlength="20" style="width: 220px"/>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="生产员" prop="producer">
            <el-select v-model="form.producer" :disabled="readOnly" placeholder="请选择" @change="getUserId">
              <el-option v-for="item in userData" :key="item.realName" :label="item.realName" :value="item.realName"/>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="生产时间" prop="planTime">
            <el-date-picker v-model="form.planTime" :disabled="readOnly" type="date" placeholder="选择日期" format="yyyy 年 MM 月 dd 日" value-format="yyyy-MM-dd HH:mm:ss" style="width:220px"/>
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="8">
          <el-form-item label="备注" prop="remark">
            <el-input :readonly="readOnly" v-model="form.remark" type="textarea" placeholder="请输入备注" maxlength="20" style="width: 220px"/>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="状态" prop="status">
            <span v-if="form.status === 0" style="color: black;font-weight: 800;">草稿</span>
            <span v-else-if="form.status === 10" style="color: turquoise;font-weight: 800;">待采购员采购原料</span>
            <span v-else-if="form.status === 20" style="color: blue;font-weight: 800;">待仓管领料</span>
            <span v-else-if="form.status === 30" style="color: purple;font-weight: 800;">待仓管入库</span>
            <span v-else-if="form.status === 90" style="color: green;font-weight: 800;">完成</span>
            <span v-else-if="form.status === -1" style="color: red;font-weight: 800;">审核失败</span>
            <span v-else>暂无状态</span>
          </el-form-item>
        </el-col>
      </el-row>
      <div v-if="!readOnly">
        <el-row>
          <el-col :span="8">
            <el-form-item label="商品名称" prop="spuId">
              <el-input :readonly="readOnly" v-model="goodsName" placeholder="商品名称" maxlength="20" style="width: 220px;" @focus="chooseStore"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="型号" prop="model">
              <el-input :readonly="readOnly" v-model="model" placeholder="型号" maxlength="20" style="width: 220px;"/>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="规格" prop="specification">
              <el-select v-model="specification" placeholder="请选择" @change="getSku">
                <el-option v-for="item in specsData" :key="item.skuSn" :label="item.specification" :value="item.specification"/>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="8">
            <el-form-item label="价格" prop="price">
              <el-input :readonly="readOnly" v-model="price" onkeyup="this.value = this.value.replace(/[^\d.]/g,'');" placeholder="价格" maxlength="20" style="width: 220px;"/>
            </el-form-item>
          </el-col>
          <el-col :span="16">
            <el-form-item label="数量" prop="quantity">
              <el-input :readonly="readOnly" v-model="quantity" placeholder="数量" maxlength="20" style="width: 220px;" oninput ="value=value.replace(/[^-0-9.]/g,'')" @keyup.enter.native="addList"/>
              <el-button type="success" size="mini" @click="addList">回车添加</el-button>
            </el-form-item>
          </el-col>
        </el-row>
      </div>

      <!--表格渲染-->
      <el-table :data="form.productPlanItemEditDtoList" size="small" border style="width: 100%;margin-top: 20px">
        <el-table-column type="selection" align="center" />
        <el-table-column type="index" label="序号" align="center" />
        <el-table-column prop="goodsName" label="商品名称"/>
        <el-table-column prop="model" label="型号"/>
        <el-table-column prop="specification" label="规格"/>
        <el-table-column prop="price" label="价格"/>
        <el-table-column prop="quantity" label="数量"/>
        <el-table-column v-if="form.status === 30 || form.status === 90" label="生产质检" width="130">
          <template slot-scope="scope">
            <el-button :disabled="reportLoading" type="text" @click="openProductionResult(scope.row)">
              {{ canEditProductionResult ? '登记 / 查看' : '查看' }}
            </el-button>
          </template>
        </el-table-column>
        <el-table-column v-if="form.status === 30 || form.status === 90" label="完工入库" width="135">
          <template slot-scope="scope">
            <el-button :disabled="inboundRequestLoading" type="text" @click="openInboundRequest(scope.row)">申请 / 查看</el-button>
          </template>
        </el-table-column>
        <el-table-column v-if="!readOnly" prop="quantity" label="操作">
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
      <el-button v-if="readOnly" size="mini" type="success" @click="$refs.process.dialog = true">审核流程图</el-button>
    </div>
    <approvalOpinion v-if="readOnly" ref="approvalOpinion"/>
    <!--商品弹框-->
    <el-dialog :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" title="商品" width="900px">
      <el-input v-model="storeName" type="text" style="width: 500px" clearable @clear="toQuery">
        <el-button slot="append" type="info" icon="el-icon-search" @click="toQuery">搜索</el-button>
      </el-input>
      <el-table v-loading="loading" ref="multipleTable" :data="storeData" size="small" border style="width: 100%;margin-top: 10px" @cell-click="clickCell">
        <el-table-column prop="name" label="商品图片">
          <template slot-scope="scope">
            <img :src="scope.row.imgUrl" alt="" style="width: 50px;height: 50px">
          </template>
        </el-table-column>
        <el-table-column prop="name" label="商品名称"/>
        <el-table-column prop="model" label="型号"/>
        <el-table-column prop="name" label="规格">
          <template slot-scope="scope">
            <el-tag v-for="(item, index) in scope.row.skudtos" :key="index">{{ item.specification }}</el-tag>
          </template>
        </el-table-column>
      </el-table>
      <!--分页组件-->
      <!--分页组件-->
      <el-pagination
        :total="total"
        :current-page="page"
        style="margin-top: 8px;"
        background
        layout="total, prev, pager, next, sizes"
        @size-change="sizeChange"
        @current-change="pageChange"/>
    </el-dialog>

    <!--生成计划弹框-->
    <el-dialog v-loading="productPlanLoading" :append-to-body="true" :visible.sync="planDialog" :close-on-click-modal="false" title="商品" width="900px">
      <el-table ref="multipleTable" :data="productPlanItemDtoList" size="small" style="width: 100%;"><!--planDialog-->
        <el-table-column type="expand" class="table-item">
          <template slot-scope="props">
            <el-table :data="props.row.productPlanMaterialDtoList" border size="small" style="width: 100%;">
              <el-table-column prop="goodsName" label="原材料名称">
                <template slot-scope="scope">
                  <el-input :readonly="!readOnly" v-model="scope.row.goodsName" style="width: 120px" @focus="selectMaterial(props.$index, scope.$index)"/>
                </template>
              </el-table-column>
              <el-table-column prop="standardQuantity" label="标准数量" width="80px"/>
              <el-table-column v-if="!readOnly" prop="purchaseQuantity" label="采购量" >
                <template slot-scope="scope">
                  <el-input v-model="scope.row.purchaseQuantity" style="width: 85px" oninput ="value=value.replace(/[^0-9.]/g,'')"/>
                </template>
              </el-table-column>
              <el-table-column v-if="readOnly" prop="addQuantity" label="添加量" >
                <template slot-scope="scope">
                  <el-input v-model="scope.row.addQuantity" style="width: 85px" oninput ="value=value.replace(/[^0-9.]/g,'')"/>
                </template>
              </el-table-column>
              <el-table-column prop="technology" label="生产工艺"/>
              <el-table-column v-if="form.status !== 20" prop="stock" label="原料库存" width="80px">
                <template slot-scope="scope">
                  <span v-if="scope.row.purchaseQuantity > 0" :style="{color:'red',fontWeight:'800'}">{{ scope.row.stock }}</span>
                  <span v-else-if="scope.row.purchaseQuantity == 0" :style="{color:'#00FF00',fontWeight:'800'}">{{ scope.row.stock }}</span>
                  <span v-else :style="{fontWeight:'800'}">{{ scope.row.stock }}</span>
                </template>
              </el-table-column>
              <el-table-column v-else prop="realStock" label="原材料库存">
                <template slot-scope="scope">
                  <span v-if="parseFloat(scope.row.addQuantity || 0) > parseFloat(scope.row.realStock)" :style="{color:'red',fontWeight:'800'}">{{ scope.row.realStock }}</span>
                  <span v-else-if="parseFloat(scope.row.addQuantity || 0) <= parseFloat(scope.row.realStock)" :style="{color:'#00FF00',fontWeight:'800'}">{{ scope.row.realStock }}</span>
                  <span v-else :style="{fontWeight:'800'}">{{ scope.row.realStock }}</span>
                </template>
              </el-table-column>
              <el-table-column prop="goodsUnit" label="单位"/>
              <el-table-column prop="specification" label="规格">
                <template slot-scope="scope">
                  <el-select v-if="!scope.row.spuId" v-model="scope.row.specification" placeholder="请选择" @change="selectMaterialSpec(scope.row, props.$index, scope.$index)">
                    <el-option v-for="item in specificationData" :key="item.specification" :label="item.specification" :value="item.specification"/>
                  </el-select>
                  <span v-else>{{ scope.row.specification }}</span>
                </template>
              </el-table-column>
              <el-table-column v-if="readOnly">
                <template slot="header" slot-scope="scope">
                  <el-button size="mini" type="success" @click="addMaterial(props.$index)">新增原材料</el-button>
                </template>
                <template slot-scope="scope">
                  <el-button size="mini" type="danger" @click="deletMaterial(props.$index, scope.$index)">删除原材料</el-button>
                </template>
              </el-table-column>
            </el-table>
          </template>
        </el-table-column>
        <el-table-column prop="goodsName" label="商品名称"/>
        <el-table-column prop="model" label="型号"/>
        <el-table-column prop="quantity" label="数量"/>
        <el-table-column prop="specification" label="常规"/>
        <el-table-column prop="stock" label="库存"/>
      </el-table>
      <div style="text-align: center;margin-top: 10px">
        <el-button v-if="checkPermission(['ADMIN', 'PRODUCTPLAN_GEN']) && !readOnly" type="danger" size="mini" @click="addGenPlanDetail">派单/生成采购</el-button>
        <el-button v-if="form.status === 20 && checkPermission(['ADMIN', 'PRODUCTPLAN_PICK_MATERIAL']) && readOnly" :loading="materialRequestLoading" type="danger" size="mini" @click="pickMaterials">提交领料申请</el-button>
        <el-button type="info" size="mini" @click="planDialog = false">返回</el-button>
        <div style="display:flex;float: right;justify-content: center;align-items: center">
          <span>状态：</span>
          <div style="width: 10px;height: 10px;background: #00FF00;display: inline-block;margin-right: 5px;"/>
          <span style="margin-right: 5px;">足够</span>
          <div style="width: 10px;height: 10px;background: red;display: inline-block;margin-right: 5px;"/>
          <span style="margin-right: 5px;">不足</span>
        </div>
      </div>
    </el-dialog>
    <el-dialog
      :append-to-body="true"
      :visible.sync="reportDialog"
      :close-on-click-modal="false"
      :close-on-press-escape="!reportLoading"
      :show-close="!reportLoading"
      title="生产与质检记录"
      width="560px">
      <el-form :model="reportForm" :disabled="!canEditProductionResult || reportLoading" label-width="108px" size="small">
        <el-form-item label="商品">
          <span>{{ reportGoodsName }}</span>
        </el-form-item>
        <el-form-item label="实际产量" required>
          <el-input-number v-model="reportForm.actualQuantity" :min="0" :precision="4" :controls="false"/>
        </el-form-item>
        <el-form-item label="合格数量" required>
          <el-input-number v-model="reportForm.qualifiedQuantity" :min="0" :precision="4" :controls="false"/>
        </el-form-item>
        <el-form-item label="不合格数量" required>
          <el-input-number v-model="reportForm.rejectedQuantity" :min="0" :precision="4" :controls="false"/>
        </el-form-item>
        <el-form-item label="质检备注">
          <el-input v-model="reportForm.remark" type="textarea" maxlength="200" show-word-limit/>
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button :disabled="reportLoading" size="small" @click="reportDialog = false">关闭</el-button>
        <el-button v-if="canEditProductionResult" :loading="reportLoading" type="primary" size="small" @click="submitProductionResult">保存</el-button>
      </div>
    </el-dialog>
    <el-dialog
      :append-to-body="true"
      :visible.sync="inboundRequestDialog"
      :close-on-click-modal="false"
      title="完工入库申请"
      width="560px">
      <el-form v-if="inboundRequestRow" label-width="112px" size="small">
        <el-form-item label="生产计划">{{ form.orderSn }}</el-form-item>
        <el-form-item label="商品">{{ inboundRequestRow.goodsName }}</el-form-item>
        <el-form-item label="已保存合格数">{{ inboundRequestResult ? inboundRequestResult.qualifiedQuantity : '请先登记质检' }}</el-form-item>
        <el-form-item label="已入库数量">{{ inboundRequestRow.inboundQuantity || 0 }}</el-form-item>
        <el-form-item v-if="inboundRequest" label="最近申请">
          #{{ inboundRequest.id }}，{{ inboundRequest.quantity }} {{ inboundRequestRow.goodsUnit }}
          <el-tag :type="inboundRequest.confirmedAt ? 'success' : 'warning'" size="mini">
            {{ inboundRequest.confirmedAt ? '仓库已确认' : '待仓库确认' }}
          </el-tag>
        </el-form-item>
        <el-form-item v-if="inboundRequestResult && inboundRequestShortfall > 0" label="待补产">
          {{ inboundRequestShortfall }} {{ inboundRequestRow.goodsUnit }}
        </el-form-item>
        <el-form-item label="可申请数量">{{ inboundRequestAvailable }}</el-form-item>
        <el-form-item v-if="canEditProductionResult && inboundRequestAvailable > 0" label="申请数量">
          <el-input-number v-model="inboundRequestQuantity" :min="0" :max="inboundRequestAvailable" :precision="4" :controls="false"/>
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button size="small" @click="inboundRequestDialog = false">关闭</el-button>
        <el-button
          v-if="canEditProductionResult && inboundRequestAvailable > 0"
          :loading="inboundRequestLoading"
          size="small"
          type="primary"
          @click="submitInboundRequest">提交申请</el-button>
      </div>
    </el-dialog>
    <material ref="material" :sup_this="this"/>
    <inbound ref="inbound" :sup_this="this"/>
    <outWarehous ref="outWarehous" :sup_this="this"/>

    <!--审核流程弹框-->
    <process ref="process"/>
  </div>
</template>

<script>
import { list } from '@/api/wms/spu'
import { list as userList } from '@/api/user'
import { getStockBySkuSn } from '@/api/wms/stockpile'
// import { list as productList } from '@/api/wms/productPlan'
import { add, edit, code, info, genPlanDetail, pickMaterial, getProductionResult, saveProductionResult, getInboundRequest, requestInbound } from '@/api/wms/productPlan'

import checkPermission from '@/utils/permission'
import material from '../material'
import inbound from '../inbound'
import outWarehous from '../outWarehous'
import approvalOpinion from '@/views/wms/approvalOpinion'
import process from '@/views/wms/process'

import initDict from '@/mixins/initDict'
export default {
  name: 'Index',
  components: { material, inbound, approvalOpinion, process, outWarehous },
  mixins: [initDict],
  data() {
    return {
      rules: {
        producer: [
          { required: true, message: '请选择生产员', trigger: 'change' }
        ],
        planTime: [
          { required: true, message: '请选择生产时间', trigger: 'change' }
        ]
      },
      page: 1, size: 10, total: 0, productPlanLoading: false, inboundStatus: '',
      specificationData: [],
      productPlanItemDtoList: [],
      materialRequestLoading: false,
      reportDialog: false,
      reportLoading: false,
      reportGoodsName: '',
      reportForm: {},
      inboundRequestDialog: false,
      inboundRequestLoading: false,
      inboundRequestRow: null,
      inboundRequestResult: null,
      inboundRequest: null,
      inboundRequestQuantity: 0,
      planIndex: '',
      planDialog: false,
      contractData: [],
      buyPrice: '',
      readOnly: false,
      loading: false,
      userData: [], // 生产员数据
      specsData: [], // 下来选择规格数据
      storeName: '', // 搜索条件商品名称
      storeData: [], // 弹框商品列表数据
      dialog: false,
      goodsUnit: '',
      price: '',
      quantity: '',
      skuSn: '',
      spuId: '',
      model: '',
      specification: '',
      goodsName: '',
      form: {
        id: '',
        orderSn: '',
        planTime: this.$myUtils.nowCreated(),
        producer: '',
        producerId: '',
        remark: '',
        sortBy: '99',
        status: '',
        productPlanItemEditDtoList: [],
        outboundStatus: 0
      }
    }
  },
  computed: {
    inboundRequestShortfall() {
      return Math.max(0, Math.round((this.inboundRequestRow.quantity - this.inboundRequestResult.qualifiedQuantity) * 10000) / 10000)
    },
    inboundRequestAvailable() {
      if (!this.inboundRequestResult || (this.inboundRequest && !this.inboundRequest.confirmedAt)) return 0
      const qualified = Math.min(this.inboundRequestResult.qualifiedQuantity, this.inboundRequestRow.quantity)
      return Math.max(0, Math.round((qualified - (this.inboundRequestRow.inboundQuantity || 0)) * 10000) / 10000)
    },
    canEditProductionResult() {
      return this.form.status === 30 && checkPermission(['ADMIN', 'PRODUCTPLAN_EDIT'])
    }
  },
  created() {
    if (this.$route.query.isReadOnly) {
      this.readOnly = true
    }
    this.form.id = this.$route.query.id
    if (this.form.id) {
      this.getinfo()
    } else {
      this.getCode()
    }
    this.getStoreList()
    this.getUserList()
    this.$nextTick(() => {
      this.getDict('productPlan_status')
    })
  },
  methods: {
    checkPermission,
    async openInboundRequest(row) {
      this.inboundRequestLoading = true
      try {
        const [result, existingRequest] = await Promise.all([getProductionResult(row.id), getInboundRequest(row.id)])
        this.inboundRequestRow = {
          ...row,
          inboundQuantity: result ? result.inboundQuantity : row.inboundQuantity
        }
        this.inboundRequestResult = result
        this.inboundRequest = existingRequest
        this.inboundRequestQuantity = this.inboundRequestAvailable
        this.inboundRequestDialog = true
      } catch (error) {
        // 请求拦截器已显示错误信息。
      } finally {
        this.inboundRequestLoading = false
      }
    },
    async submitInboundRequest() {
      if (!this.inboundRequestQuantity) {
        this.$message.warning('请输入大于零的申请数量')
        return
      }
      this.inboundRequestLoading = true
      try {
        this.inboundRequest = await requestInbound({
          productPlanItemId: this.inboundRequestRow.id,
          quantity: this.inboundRequestQuantity
        })
        this.$message.success('申请已保存，待仓库确认')
      } catch (error) {
        // 请求拦截器已显示错误信息。
      } finally {
        this.inboundRequestLoading = false
      }
    },
    async openProductionResult(row) {
      this.reportLoading = true
      try {
        const result = await getProductionResult(row.id)
        this.reportGoodsName = row.goodsName
        this.reportForm = result || { productPlanItemId: row.id, rejectedQuantity: 0 }
        this.reportDialog = true
      } catch (error) {
        // 请求拦截器已显示错误信息。
      } finally {
        this.reportLoading = false
      }
    },
    async submitProductionResult() {
      const { actualQuantity, qualifiedQuantity, rejectedQuantity } = this.reportForm
      if (![actualQuantity, qualifiedQuantity, rejectedQuantity].every(Number.isFinite)) {
        this.$message.warning('请填写实际产量、合格数量和不合格数量')
        return
      }
      this.reportLoading = true
      try {
        await saveProductionResult(this.reportForm)
        this.$message.success('生产质检记录已保存')
        this.reportDialog = false
      } catch (error) {
        // 请求拦截器已显示错误信息，保留已输入的数据。
      } finally {
        this.reportLoading = false
      }
    },
    // 获取生产计划详情
    getinfo() {
      const _this = this
      info({ page: 1, size: 10, id: this.form.id }).then(res => {
        if (_this.readOnly) {
          _this.$refs.approvalOpinion.orderSn = res.orderSn
          _this.$refs.approvalOpinion.getApprovalCommentList()
        }
        this.$refs.inbound.id = res.id
        this.$refs.inbound.getStoreHourseList()
        this.inboundStatus = res.inboundStatus
        this.form.orderSn = res.orderSn
        this.form.producer = res.producer
        this.form.planTime = res.planTime
        this.form.remark = res.remark
        this.form.producerId = res.producerId
        this.form.status = res.status
        this.form.productPlanItemEditDtoList = res.productPlanItemDtoList
        this.form.outboundStatus = res.outboundStatus

        this.productPlanItemDtoList = res.productPlanItemDtoList
        if (this.form.remark === '系统自动生成计划' && !this.form.producerId) {
          this.readOnly = false
        }
      })
    },
    // 提交
    submit() {
      if (this.form.id) {
        this.goEdit()
      } else {
        this.goAdd()
      }
    },
    // 编辑
    goEdit() {
      console.log(this.form)
      edit(this.form).then(res => {
        this.planDialog = true
        this.$message({
          message: '编辑成功',
          type: 'success'
        })
        this.productPlanItemDtoList = res.productPlanItemDtoList
      }).catch(err => {
        this.$message.error('编辑失败')
        console.log(err)
      })
    },
    // 新增
    goAdd() {
      add(this.form).then(res => {
        this.planDialog = true
        this.$message({
          message: '新增成功',
          type: 'success'
        })
        this.productPlanItemDtoList = res.productPlanItemDtoList
        this.restFrom()
        this.getCode()
      }).catch(err => {
        this.$message.error('新增失败')
        console.log(err)
      })
    },
    // 返回
    goBack() {
      this.$myUtils.closeCurrentTabAndGoTo(this)
    },
    // 回车添加内容
    addList() {
      if (this.quantity && this.goodsName) {
        this.form.productPlanItemEditDtoList.push({
          goodsName: this.goodsName,
          goodsUnit: this.goodsUnit,
          price: this.price,
          quantity: this.quantity,
          skuSn: this.skuSn,
          spuId: this.spuId,
          model: this.model,
          specification: this.specification,
          buyPrice: this.buyPrice,
          sortBy: this.sortBy
        })
      } else {
        this.$myErrorNotify('请添加完整信息')
      }
    },
    // 规格价格 || SKU_SN
    getSku(data) {
      const selectPrice = this.specsData.find(item => item.specification === data)
      if (selectPrice) {
        this.buyPrice = selectPrice.buyPrice
        this.price = selectPrice.retailPrice
        this.skuSn = selectPrice.skuSn
      }
    },
    // 选择商品
    clickCell(row, column, cell, event) {
      this.goodsUnit = row.goodsUnit
      this.spuId = row.id
      this.goodsName = row.name
      this.model = row.model
      this.specsData = row.skudtos
      this.specification = row.skudtos[0].specification
      this.getSku(this.specification)
      this.dialog = false
    },
    // 搜索商品
    toQuery() {
      this.getStoreList()
    },
    // 选择商品
    chooseStore() {
      this.dialog = true
    },
    // 获取生产单号
    getCode() {
      code({ page: 1, size: 10 }).then(res => {
        this.form.orderSn = res
      })
    },
    // 获取生产人
    getUserList(id) {
      userList({ page: 1, size: 10 }).then(res => {
        this.userData = res.list
      })
    },
    // 生产人ID选择
    getUserId(data) {
      const selectId = this.userData.find(item => item.realName === data)
      if (selectId) {
        this.form.producerId = selectId.id
      }
    },
    // 获取商品列表
    getStoreList() {
      this.loading = true
      list({ page: this.page, size: this.size, name: this.storeName }).then(res => {
        this.storeData = res.list
        this.total = res.total
        this.loading = false
      }).catch(err => {
        console.log(err)
        this.loading = false
      })
    },
    // 删除一行规格row
    deleteSku(index) {
      this.form.productPlanItemEditDtoList.splice(index, 1)
    },
    // 页数组件
    pageChange(e) {
      this.page = e
      this.getStoreList()
    },
    sizeChange(e) {
      this.page = 1
      this.size = e
      this.getStoreList()
    },
    // 打开生成计划
    goPlan() {
      this.planDialog = true
    },
    // 新增生成计划
    addGenPlanDetail() {
      console.log(this.productPlanItemDtoList)
      const planDtoData = this.productPlanItemDtoList.map(item => {
        const ObjData = {}
        ObjData.productPlanItemId = item.id
        ObjData.productPlanItemMaterialDtoList = item.productPlanMaterialDtoList.map(val => ({ purchaseQuantity: val.purchaseQuantity, productPlanItemMaterialId: val.id }))
        return ObjData
      })
      console.log(planDtoData)
      genPlanDetail(planDtoData).then(res => {
        this.$message({
          message: '生成成功',
          type: 'success'
        })
        if (this.form.id) {
          this.getinfo()
        } else {
          this.$myUtils.closeCurrentTabAndGoTo(this)
        }
        this.planDialog = false
        this.readOnly = true
      }).catch(err => {
        this.$message.error('编辑失败')
        console.log(err)
      })
    },
    // 领料
    async pickMaterials() {
      const request = this.productPlanItemDtoList
        .filter(item => item.productPlanMaterialDtoList.length > 0)
        .map(item => ({
          productPlanItemId: item.id,
          pickProductMaterialDetailDtos: item.productPlanMaterialDtoList.map(material => ({
            addQuantity: material.addQuantity,
            productPlanItemMaterialId: material.id
          }))
        }))
      this.materialRequestLoading = true
      try {
        await pickMaterial(request)
        this.$message.success('领料申请已提交，待仓库确认')
        this.planDialog = false
        this.getinfo()
      } catch (error) {
        // 请求拦截器已显示错误信息。
      } finally {
        this.materialRequestLoading = false
      }
    },
    selectMaterial(index, materidalIndex) {
      if (this.readOnly) {
        this.$refs.material.dialog = true
        this.$refs.material.index = index
        this.$refs.material.materidalIndex = materidalIndex
        console.log(index, materidalIndex)
      } else {
        return false
      }
    },
    selectMaterialSpec(data, index, materidalIndex) {
      console.log(this.specificationData)
      const materis = this.specificationData.find(item => item.specification === data.specification)
      data.skuSn = materis.skuSn
      data.goodsName = materis.goodsName
      console.log(materis)
      this.obtainGetStockBySkuSn(materis.skuSn, data.goodsUnit, index, materidalIndex)
    },
    obtainGetStockBySkuSn(skuSn, unit, index, materidalIndex) {
      getStockBySkuSn({ skuSn: skuSn, goodsUnit: unit }).then(res => {
        this.productPlanItemDtoList[index].productPlanMaterialDtoList[materidalIndex].stock = res
      }).catch(err => {
        console.log(err)
        this.$myErrorNotify('获取库存失败')
      })
    },
    addMaterial(index) {
      console.log(this.productPlanItemDtoList)
      this.productPlanItemDtoList[index].productPlanMaterialDtoList.push({
        purchaseQuantity: '',
        goodsName: '',
        standardQuantity: '',
        technology: '',
        addQuantity: 0,
        specification: '',
        spuId: '',
        goodsUnit: '',
        stock: '',
        skuSn: ''
      })
      console.log(this.productPlanItemDtoList)
    },
    deletMaterial(index, indexItem) {
      this.productPlanItemDtoList[index].productPlanMaterialDtoList.splice(indexItem, 1)
    },
    inBoundState(id) {
      this.$refs.inbound.id = id
      this.$refs.inbound.dialog = true
      this.$refs.inbound.getStoreHourseList()
    },
    restFrom() {
      this.form = {
        id: '',
        orderSn: '',
        planTime: this.$myUtils.nowCreated(),
        producer: '',
        producerId: '',
        remark: '',
        sortBy: '99',
        status: '',
        productPlanItemEditDtoList: []
      }
      this.goodsName = ''
      this.goodsUnit = ''
      this.price = ''
      this.quantity = ''
      this.skuSn = ''
      this.spuId = ''
      this.model = ''
      this.specification = ''
      this.buyPrice = ''
      this.sortBy = ''
    },
    // 打印
    goPrint(id) {
      this.$router.push(`/pickingPrint?id=${id}`)
    },
    // 入库操作
    goOutWarehous(id) {
      this.$refs.outWarehous.id = id
      this.$refs.outWarehous.dialog = true
      // this.form.storehouseId && (this.hourseId = this.form.storehouseId)
      // this.getStoreHourseList()

      // this.hourseId && this.getWaitForOutboundList(this.hourseId)
    }
  }
}
</script>

<style scoped lang="scss">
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
 .container {
  padding: 20px 0 0 20px;
 }
  .footer {
    margin-top: 20px;
    text-align: center;
  }
 .demo-table-expand {
   font-size: 0;
 }
 .demo-table-expand label {
   width: 90px;
   color: #99a9bf;
 }
 .demo-table-expand .el-form-item {
   margin-right: 0;
   margin-bottom: 0;
   width: 50%;
 }
 /deep/ .el-table__expanded-cell {
   padding: 0 ;
  }
 .process {
   display: flex;
   justify-content: space-between;
   align-items: center;
   padding-top: 20px;
   color: #1F7AF9;
 }

</style>
