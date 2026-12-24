<template>
  <!--出库弹框-->
  <el-dialog :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" title="出库" width="1000px">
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
          <span v-if="scope.row.realStock">{{ scope.row.realStock }}</span>
          <span v-else>0</span>
        </template>
      </el-table-column>
      <el-table-column prop="addQuantity" label="数量"/>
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
      <el-button type="success" size="mini" @click="confilrm">确定</el-button>
      <el-button type="info" size="mini" @click="dialog = false">取消</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { list as hourseList } from '@/api/maindata/storehouse'
import { waitForOutboundList, outbound } from '@/api/wms/productPlan'
export default {
  name: 'Index',
  props: {
    sup_this: {
      type: Object,
      default: null
    }
  },
  data() {
    return {
      id: '', loading: false, dialog: false, houseName: '', houserData: [], hourseId: '', pendingHouseData: [], outTime: this.nowCreated()
    }
  },
  created() {
    this.getStoreHourseList()
  },
  methods: {
    // 获取仓库
    getStoreHourseList() {
      hourseList({ page: 1, size: 1000 }).then(res => {
        this.houserData = res.list
        console.log(this.sup_this.form.status)
        if (this.houserData.length === 1 && this.sup_this.form.status === 30) {
          this.houseName = this.houserData[0].name
          this.hourseId = this.houserData[0].id
          this.getWaitForOutboundList(this.hourseId)
        }
      })
    },
    // 获取仓库id
    getHouseId(data) {
      const selectHouseId = this.houserData.find(item => item.name === data)
      if (selectHouseId) {
        this.hourseId = selectHouseId.id
      }
      this.getWaitForOutboundList(this.hourseId)
    },
    // 获取待出库列表
    getWaitForOutboundList(houseId) {
      this.loading = true
      waitForOutboundList({ id: this.id, storehouseId: houseId }).then(res => {
        this.pendingHouseData = res
        this.loading = false
      }).catch(err => {
        console.log(err)
        this.loading = false
      })
    },
    // 出库
    outoutbound() {
      const SalesOutboundDto = {}
      SalesOutboundDto.storehouseId = this.hourseId
      SalesOutboundDto.orderId = this.id
      SalesOutboundDto.outboundTime = this.outTime
      SalesOutboundDto.outboundDetailList = this.pendingHouseData.map(item => ({ outboundQuantity: item.waitOutboundQuantity, productPlanMaterialId: item.id }))
      console.log(SalesOutboundDto)
      outbound(SalesOutboundDto).then(res => {
        this.$mySuccessNotify('成功')
        this.dialog = false
        this.hourseId = ''
        this.houseName = ''
        this.pendingHouseData = []
      }).catch(err => {
        console.log(err)
        this.$myErrorNotify('错误')
      })
    },
    // 确定出库
    confilrm() {
      const _this = this
      if (this.hourseId && this.outTime) {
        this.outoutbound()
        setTimeout(() => {
          _this.sup_this.getinfo()
        }, 1000)
        this.dialog = false
      } else {
        this.$myWarningNotify('请选择仓库')
      }
    },
    // 获取当前时间
    nowCreated() {
      const aData = new Date()
      const nowDate = aData.getFullYear() + '-' + (aData.getMonth() + 1) + '-' + aData.getDate() + ' ' + (aData.getHours() + 1) + ':' + (aData.getMinutes() + 1) + ':' + (aData.getSeconds() + 1)
      return nowDate
    }

  }
}
</script>

<style scoped>
  .footer-intoWare {
    text-align: center;
    margin-top: 10px;
  }
</style>
