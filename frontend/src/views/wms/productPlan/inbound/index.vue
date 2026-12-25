<template>
  <el-dialog :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" title="仓库确认入库" width="1000px">
    <div>
      <span>仓库：</span>
      <el-select v-model="houseName" placeholder="请选择" style="margin-right: 10px" @change="getHouseId">
        <el-option v-for="item in houserData" :key="item.name" :label="item.name" :value="item.name"/>
      </el-select>
      <span>入库时间：</span>
      <el-date-picker
        v-model="outTime"
        type="date"
        placeholder="入库时间"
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
      <el-table-column prop="inboundQuantity" label="已入库数">
        <template slot-scope="scope">
          <span v-if="scope.row.inboundQuantity">{{ scope.row.inboundQuantity }}</span>
          <span v-else>0</span>
        </template>
      </el-table-column>
      <el-table-column prop="waitOutboundQuantity" label="本次入库数" width="140">
        <template slot-scope="scope">
          <el-input v-model="scope.row.waitInboundQuantity" :readonly="scope.row.inspected" size="mini" style="width: 100px"/>
        </template>
      </el-table-column>
    </el-table>
    <div class="footer-intoWare">
      <el-button type="success" size="mini" :loading="loading" @click="confirmInbound">确定</el-button>
      <el-button type="info" size="mini" @click="dialog = false">取消</el-button>
    </div>
  </el-dialog>
</template>

<script>
import { list as hourseList } from '@/api/maindata/storehouse'
import { waitForInboundList, inbound } from '@/api/wms/productPlan'
import { parseTime } from '@/utils/index'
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
        if (this.houserData.length === 1 && this.id && this.dialog) {
          this.houseName = this.houserData[0].name
          this.hourseId = this.houserData[0].id
          this.getWaitForOutboundList(this.hourseId)
        } else if (this.hourseId && this.id && this.dialog) {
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
    // 获取待入库列表
    getWaitForOutboundList(houseId) {
      this.loading = true
      waitForInboundList({ id: this.id, storehouseId: houseId }).then(res => {
        this.pendingHouseData = res.filter(row => row.waitInboundQuantity > 0)
        this.loading = false
      }).catch(err => {
        console.log(err)
        this.loading = false
      })
    },
    async confirmInbound() {
      if (!this.hourseId || !this.outTime) {
        this.$myWarningNotify('请选择仓库和入库时间')
        return
      }
      const details = this.pendingHouseData.filter(row => Number(row.waitInboundQuantity) > 0)
      if (!details.length) {
        this.$myWarningNotify('没有可确认的入库明细')
        return
      }
      this.loading = true
      try {
        await inbound({
          storehouseId: this.hourseId,
          orderId: this.id,
          inboundTime: this.outTime,
          inboundDetailList: details.map(row => ({
            inboundQuantity: row.waitInboundQuantity,
            productPlanItemId: row.id,
            inboundRequestId: row.inboundRequestId
          }))
        })
        this.$mySuccessNotify('入库成功')
        this.dialog = false
        this.pendingHouseData = []
        this.sup_this.getinfo()
      } catch (error) {
        // 请求拦截器已显示错误信息。
      } finally {
        this.loading = false
      }
    },
    // 获取当前时间
    nowCreated() {
      return parseTime(new Date())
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
