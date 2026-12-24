<template>
  <div class="caret-wrapper">
    <div v-if="salesData.companyDto && salesData.companyDto.logo" class="caret-wrapper-logo">
      <img :src="salesData.companyDto.logo" alt="">
    </div>
    <div v-if="salesData.companyDto && salesData.companyDto.name" class="title">{{ salesData.companyDto.name }}</div>
    <div v-if="!salesData.companyDto || !salesData.companyDto.name" class="title_after"/>
    <div style="text-align: center;margin-top: 25px;font-size: 20px">送貨單</div>
    <div v-if="show" class="caret-wrapper-companyinfo">
      <p>地址：{{ salesData.companyDto.address }}</p>
      <p>電話：{{ salesData.companyDto.phone }}</p>
      <p>傳真：{{ salesData.companyDto.fax }}</p>
      <p>網址：{{ salesData.companyDto.website }}</p>
      <p>Email：{{ salesData.companyDto.email }}</p>
    </div>
    <div class="table-main" style="margin-top: 35px">
      <el-row>
        <el-col :span="8">
          <span>訂單號：{{ salesData.orderSn }}</span>
        </el-col>
        <el-col :span="8">
          <span>時間：{{ salesData.occurTime }}</span>
        </el-col>
        <el-col :span="8">
          <span>聯系人：{{ salesData.contactPeople }}</span>
        </el-col>
      </el-row>
      <el-row style="margin-top: 10px">
        <el-col :span="8">
          <span>客戶名稱：{{ salesData.customerName }}</span>
        </el-col>
        <el-col :span="8">
          <span>客戶地址：{{ salesData.address }}</span>
        </el-col>
        <el-col :span="8">
          <span>聯系電話：{{ salesData.customerPhone }}</span>
        </el-col>
      </el-row>
      <table width="1000" cellpadding="0" cellspacing="0" border="1" style="height: 100px;margin-top: 10px">
        <tr>
          <th rowspan="2">序號</th>
          <th width="600" rowspan="2" >貨物名稱</th>
          <th rowspan="2">數量</th>
          <th rowspan="2">單價</th>
          <th colspan="8" >金額</th>
        </tr>
        <tr>
          <th>拾</th>
          <th>万</th>
          <th>仟</th>
          <th>佰</th>
          <th>拾</th>
          <th>元</th>
          <th>角</th>
          <th>分</th>
        </tr>
        <tr v-for="(item, index) in salesData.salesOrderDetailDtoList" :key="index">
          <th>{{ index + 1 }}</th>
          <th>{{ item.goodsName }}</th>
          <th>{{ item.quantity }}</th>
          <th>{{ item.price }}</th>
          <!--金额方面-->
          <th>{{ hundredThousanBit }}</th>
          <th>{{ tenThousandBit }}</th>
          <th>{{ thousandBit }}</th>
          <th>{{ hundredBit }}</th>
          <th>{{ tenBit }}</th>
          <th>{{ bit }}</th>
          <th>{{ jiao }}</th>
          <th>{{ fen }}</th>
        </tr>
        <tr>
          <th>总计</th>
          <th colspan="11">{{ totalPrice | chinaCost }}</th>

        </tr>
      </table>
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
    <div class="no-print" style="text-align: center;margin-top: 10px">
      <el-button type="success" @click="receiptPrint">打印</el-button>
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
      chineseNum: null, price: 63265412.55, salesData: {
        companyDto: {
          logo: ''
        }
      }, total: 0, totalPrice: 0, id: '',
      customerForm: {}
    }
  },
  computed: {
    fen() {
      // console.log(parseInt(((this.totalPrice % 1).toFixed(2) * 100) % 10))
      return parseInt(((this.totalPrice % 1).toFixed(2) * 100) % 10)
    },
    jiao() {
      return parseInt((this.totalPrice % 1).toFixed(2) * 10)
    },
    bit() {
      return parseInt(this.totalPrice % 10)
    },
    tenBit() {
      return parseInt((this.totalPrice % 100) / 10)
    },
    hundredBit() {
      return parseInt((this.totalPrice % 1000) / 100)
    },
    thousandBit() {
      return parseInt((this.totalPrice % 10000) / 1000)
    },
    tenThousandBit() {
      return parseInt((this.totalPrice % 100000) / 10000)
    },
    hundredThousanBit() {
      return parseInt((this.totalPrice % 1000000) / 100000)
    }
  },
  created() {
    this.id = this.$route.query.id
    this.getInfo()
  },
  methods: {
    getInfo() {
      const loading = this.$loading({
        lock: true,
        text: 'Loading',
        spinner: 'el-icon-loading',
        background: 'rgba(0, 0, 0, 0.7)'
      })
      info(this.id).then(res => {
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
    receiptPrint() {
      window.print()
    },
    goBakc() {
      this.$myUtils.closeCurrentTabAndGoTo(this)
    }
  }
}
</script>

<style lang="scss" scoped>
.caret-wrapper {
    padding: 20px 0 0 20px;
    position: relative;
    width: 1100px;
    margin: 0 auto;
    // &-title {
    //   text-align: center;
    //   margin-bottom: 40px;
    // }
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
      top: 75px;
      right: 20px;
      width: 350px;
      p {
        font-size: 14px;
        line-height: 2px;
      }
    }
  }
.title {
  font-size: 24px;
  text-align: center;
  margin-top: 30px;
  padding-bottom: 10px;
}
.title_after {
  height: 25px;
  margin-top: 30px;
  padding-bottom: 10px;
}
.table-main {
  margin: auto;
  margin-top: 20px;
  width: 1000px;
}
/*  控制打印*/
@media print {
  .no-print {
    visibility:hidden;
    height: 0;
  }
}
</style>
