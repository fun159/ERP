<template>
  <div class="container">
    <div style="text-align: center;margin-top: 10px">领料单</div>
    <div class="table-main">
      <el-row style="margin-top: 30px">
        <el-col :span="8">
          <span>生产单号：{{ form.orderSn }}</span>
        </el-col>
        <el-col :span="8">
          <span>生产员：{{ form.producer }}</span>
        </el-col>
        <el-col :span="8">
          <span>生产时间：{{ form.planTime }}</span>
        </el-col>
      </el-row>
      <el-row style="margin-top: 30px">
        <el-col :span="8">
          <span>备注: {{ form.remark }}</span>
        </el-col>
        <el-col :span="8">
          <span v-if="form.status === 0" >状态：草稿</span>
          <span v-else-if="form.status === 10" >状态：待采购员采购原料</span>
          <span v-else-if="form.status === 20" >状态：待仓管领料</span>
          <span v-else-if="form.status === 30" >状态：待仓管入库</span>
          <span v-else-if="form.status === 90" >状态：完成</span>
          <span v-else-if="form.status === -1" >状态：审核失败</span>
          <span v-else>状态：暂无状态</span>
        </el-col>
      </el-row>
      <table :width="1000" height="100" border="1" cellspacing="0" cellpadding="0" style="margin: auto;margin-top: 20px;text-align: center">
        <tr style="background-color: rgb(243,243,243);">
          <td width="60">序号</td>
          <td width="100">商品名称</td>
          <td width="100">型号</td>
          <td width="60">规格</td>
          <td width="60">价格</td>
          <td width="60">数量</td>
        </tr>
        <tr v-for="(item, index) in form.productPlanMaterialDtoList" :key="index">
          <td>{{ index + 1 }}</td>
          <td>{{ item.goodsName }}</td>
          <td>{{ item.model }}</td>
          <td>{{ item.specification }}</td>
          <td>{{ item.price }}</td>
          <td>{{ item.addQuantity }}</td>
        </tr>
      </table>
      <div style="height: 50px;padding: 30px 0 0 10px;color: black">
        <el-row>
          <el-col :span="12">
            <span>领料人：</span>
          </el-col>
          <el-col :span="12">
            <span>发料人：</span>
          </el-col>
        </el-row>
      </div>
    </div>
    <div class="no-print" style="text-align: center;margin-top: 10px">
      <el-button type="success" @click="print">打印</el-button>
      <el-button type="info" @click="goBakc">返回</el-button>
    </div>
  </div>
</template>

<script>
import { printInfo } from '@/api/wms/productPlan'
export default {
  name: 'Index',
  data() {
    return {
      id: '', total: 0, totalPrice: 0, companyName: '',
      form: {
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
    }
  },
  created() {
    this.id = this.$route.query.id
    this.getInfo()
  },
  methods: {
    print() {
      window.print()
    },
    getInfo() {
      const loading = this.$loading({
        lock: true,
        text: 'Loading',
        spinner: 'el-icon-loading',
        background: 'rgba(0, 0, 0, 0.7)'
      })
      printInfo({ id: this.id }).then(res => {
        this.form.id = res.id
        this.form.orderSn = res.orderSn
        this.form.producer = res.producer
        this.form.planTime = res.planTime
        this.form.remark = res.remark
        this.form.producerId = res.producerId
        this.form.status = res.status
        this.form.productPlanMaterialDtoList = res.productPlanMaterialDtoList
        loading.close()
      }).catch(err => {
        console.log(err)
        loading.close()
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
    goBakc() {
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
    justify-content:flex-start;
    padding: 15px 10px 0 10px ;
    height: 50px;
    border: 2px solid rgb(128,128,128);
    border-top: none;
  }
  .name-date {
    padding: 10px 0 0 10px;
    height:70px;
    border: 2px solid rgb(128,128,128);
    border-top: none;
    text-align: left;
  }
  .line {
    display: inline-block;
    padding-bottom: 3px;
    border-bottom: 2px solid rgb(128,128,128);
    width: 150px;
    margin-top: 20px;
    margin-right: 30px;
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
