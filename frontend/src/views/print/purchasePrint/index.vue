<template>
  <div class="container">
    <div class="title">佛山市南海新艺贸易有限公司</div>
    <div style="text-align: center;margin-top: 10px">入库单</div>
    <div class="table-main">
      <el-row>
        <el-col :span="8">
          <span>供应商：{{ purchaseData.supplierName }}</span>
        </el-col>
        <el-col :span="8">
          <span>时间：{{ this.$myUtils.nowCreated() }}</span>
        </el-col>
        <el-col :span="8">
          <span>Mo：{{ purchaseData.orderSn }}</span>
        </el-col>
      </el-row>
      <table :width="1000" height="100" border="1" cellspacing="0" cellpadding="0" style="margin: auto;margin-top: 20px;text-align: center">
        <tr>
          <td width="60">编号</td>
          <td width="100">商品名称</td>
          <td width="60">规格</td>
          <td width="80">单位</td>
          <td width="60">数量</td>
          <td width="60">单价</td>
          <td width="60">金额</td>
          <td width="100">备注</td>
        </tr>
        <tr v-for="(item, index) in purchaseData.purchaseDetailDtoList" :key="index">
          <td>{{ index + 1 }}</td>
          <td>{{ item.goodsName }}</td>
          <td>{{ item.specification }}</td>
          <td>{{ item.goodsUnit }}</td>
          <td>{{ item.quantity }}</td>
          <td>{{ item.price }}</td>
          <td>{{ Number(item.quantity * item.price).toFixed(2) }}</td>
          <td>{{ item.remark }}</td>
        </tr>
        <tr>
          <td colspan="5"/>
          <td>合计</td>
          <td >{{ Number(numTotal).toFixed(2) }}</td>
          <td/>
        </tr>
      </table>
      <div class="user-name">
        <span>制单人：{{ purchaseData.createUserName }}</span>
        <span>收货人：</span>
        <span style="margin-right: 120px;">审核人：</span>
      </div>
      <!--      <div class="user-name">-->
      <!--        <span>第一联：张敏</span>-->
      <!--        <span>第三联：张敏</span>-->
      <!--      </div>-->
    </div>
    <div class="no-print" style="text-align: center;margin-top: 10px">
      <el-button type="success" @click="print">打印</el-button>
      <el-button type="info" @click="goBack">返回</el-button>
    </div>
  </div>
</template>

<script>
import { tree } from '@/api/sys/dept'
import { info } from '@/api/wms/purchaseOrder'
export default {
  name: 'Index',
  data() {
    return {
      id: '', purchaseData: {}, loading: false, numTotal: 0, companyName: ''
    }
  },
  created() {
    this.id = this.$route.query.id
    this.getInfo()
    this.getTree()
  },
  methods: {
    print() {
      window.print()
    },
    getTree() {
      tree().then(res => {
        this.companyName = res.list[0].name
      })
    },
    nowTime() {
      const date = new Date()
      if (date.getMinutes() < 10) {
        return date.getFullYear() + '-' + (date.getMonth() + 1) + '-' + date.getDate() + ' ' + date.getHours() + ':' + '0' + date.getMinutes()
      } else {
        return date.getFullYear() + '-' + (date.getMonth() + 1) + '-' + date.getDate() + ' ' + date.getHours() + ':' + date.getMinutes()
      }
    },
    getInfo() {
      const loading = this.$loading({
        lock: true,
        text: 'Loading',
        spinner: 'el-icon-loading',
        background: 'rgba(0, 0, 0, 0.7)'
      })
      info(this.id).then(res => {
        this.purchaseData = res
        for (const item of this.purchaseData.purchaseDetailDtoList) {
          this.numTotal += item.quantity * item.price
        }
        loading.close()
      }).catch(err => {
        console.log(err)
        loading.close()
      })
    },
    goBack() {
      this.$myUtils.closeCurrentTabAndGoTo(this)
    }
  }
}
</script>

<style scoped>
  .container {
    padding: 20px 0 0 20px;
  }
.title {
  text-align: center;
  font-size: 24px;
}
  .table-main {
    margin: auto;
    margin-top: 20px;
    width: 1000px;
    text-align: left;
  }
  .user-name {
    display: flex;
    justify-content: space-between;
    padding: 10px 10px 0 10px ;
    height: 50px;
    border: 2px solid rgb(128,128,128);
    border-top: none;
  }
/*  控制打印*/
  @media print {
    .no-print {
      visibility:hidden;
      height: 0;
    }
  }
  td {
    height: 40px;
  }
</style>
