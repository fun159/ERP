<template>
  <div class="container">
    <div v-if="salesData.companyDto && salesData.companyDto.logo" class="container-logo">
      <img :src="salesData.companyDto.logo " alt="">
    </div>
    <h2 v-if="salesData.companyDto && salesData.companyDto.name" class="container-title">{{ salesData.companyDto.name }}</h2>
    <h2 v-if="!salesData.companyDto || !salesData.companyDto.name" class="container-title_after"/>
    <h3 style="text-align: center;margin-bottom: 30px">銷售單</h3>
    <div v-if="show" class="container-companyinfo">
      <p>地址：{{ salesData.companyDto.address }}</p>
      <p>電話：{{ salesData.companyDto.phone }}</p>
      <p>傳真：{{ salesData.companyDto.fax }}</p>
      <p>網址：{{ salesData.companyDto.website }}</p>
      <p>Email：{{ salesData.companyDto.email }}</p>
    </div>
    <div class="table-main">
      <el-row>
        <el-col :span="7">
          <span>訂單號：{{ salesData.orderSn }}</span>
        </el-col>
        <el-col :span="6">
          <span>客戶：{{ salesData.customerName }}</span>
        </el-col>
        <el-col :span="6">
          <span>聯系電話：{{ salesData.customerPhone }}</span>
        </el-col>
        <el-col :span="5">
          <span>開單人：{{ salesData.userName }}</span>
        </el-col>
      </el-row>
      <el-row style="margin-top: 30px">
        <el-col :span="7" style="margin-right: 3px">
          <span>時間：{{ salesData.occurTime }}</span>
        </el-col>
        <el-col :span="5">
          <span>備注：{{ salesData.remark }}</span>
        </el-col>
      </el-row>
      <table :width="1000" height="100" border="1" cellspacing="0" cellpadding="0" style="margin: auto;margin-top: 20px;text-align: center">
        <tr style="background-color: rgb(243,243,243);">
          <td width="60">序號</td>
          <td width="100">訂單號</td>
          <td width="100">商品名稱</td>
          <td width="60">包装数量</td>
          <td width="60">數量</td>
          <td width="60">單位</td>
          <td width="60">價格</td>
          <td width="80">金額</td>
          <td width="120">生産批號</td>
        </tr>
        <tr v-for="(item, index) in salesData.salesOrderDetailDtoList" :key="index">
          <td>{{ index + 1 }}</td>
          <td>{{ item.orderSn }}</td>
          <td>{{ item.displayGoodsName ? `${item.displayGoodsName}` : `${item.goodsName}` }}</td>
          <td>{{ salesData.packNumber }}</td>
          <td>{{ item.quantity }}</td>
          <td>{{ item.goodsUnit }}</td>
          <td>{{ item.price }}</td>
          <td>{{ Number(item.quantity * item.price).toFixed(2) }}</td>
          <td/>
        </tr>
      </table>
      <div class="user-name">
        <span style="margin-right: 100px">總計：{{ total }}</span>
        <span style="margin-right: 110px">金額：{{ Number(totalPrice).toFixed(2) }}</span>
        <span style="margin-right: 110px">已收：{{ salesData.payedAmount }}</span>
        <span>幣種：{{ salesData.currencyTypeName }}</span>
      </div>
      <div class="name-date">
        <span>制表人：<div class="line">{{ salesData.userName }}</div></span>
        <span>日期：<div class="line">{{ nowTime() }}</div></span>
      </div>
      <div style="height: 50px;padding: 30px 0 0 10px;color: black">
        <el-row>
          <el-col :span="6">
            <span>送貨人：</span>
          </el-col>
          <el-col :span="6">
            <span>審核人：</span>
          </el-col>
          <el-col :span="6">
            <span>制單人：</span>
          </el-col>
          <el-col :span="6">
            <span>收貨人：</span>
          </el-col>
        </el-row>
      </div>
    </div>
    <div style="width: 1000px; margin: 0 auto; font-size: 14px">
      <p>合同：從收貨日開始 {{ salesData.payDay }} 天內付清貨款，否則承擔其貨款總額月息4%直至付清爲止。</p>
      <p>本公司建議：因承印物材料變化大，使用印花材料時，印花前請先試其效果，合適時方可使用，否則因使用疏忽而發生問題，本公司概不負責，在此特別提醒使用者注意。</p>
    </div>
    <div class="no-print" style="text-align: center;margin-top: 10px">
      <el-button type="success" @click="print">打印</el-button>
      <el-button type="info" @click="goBakc">返回</el-button>
    </div>
  </div>
</template>

<script>
import { info } from '@/api/wms/salesOrder'
export default {
  name: 'Index',
  data() {
    return {
      show: false,
      salesData: {
        companyDto: {
          logo: ''
        }
      }, id: '', total: 0, totalPrice: 0, companyName: ''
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
      info(this.id).then(res => {
        // debugger
        this.salesData = res
        if (this.salesData.companyDto) {
          this.show = true
        }
        for (var item of this.salesData.salesOrderDetailDtoList) {
          this.total += item.quantity
          this.totalPrice += item.quantity * item.price
        }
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

<style lang="scss" scoped>
  .container {
    padding: 20px 0 0 20px;
    position: relative;
    width: 1100px;
    margin: 0 auto;
    &-title {
      text-align: center;
      margin-bottom: 40px;
    }
    &-title_after {
      height: 25px;
      margin-bottom: 40px;
    }
    &-logo {
      position: absolute;
      top: 10px;
      left: 70px;
      width: 200px;
      height: 100px;
      img {
        width: 100%;
        height: 100%;
      }
    }
    &-companyinfo {
      position: absolute;
      top: 65px;
      right: 20px;
      width: 350px;
      p {
        font-size: 14px;
        line-height: 2px;
      }
    }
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
