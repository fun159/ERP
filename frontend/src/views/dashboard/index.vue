<template>
  <div class="dashboard-container">
    <el-row :gutter="10" class="topTab">
      <el-col :xs="8" :sm="8" :md="8" :lg="5" :xl="5">
        <div class="grid-content grid-active1">
          <div style="display: flex;">
            <span style="margin-right: 10px">本月销售笔数</span>
            <el-tooltip class="item" effect="dark" content="本月销售订单总数" placement="bottom"><el-button size="mini" class="rule-tap"/></el-tooltip>
          </div>
          <span v-if="checkPermission(['ADMIN','SALESORDER_SELECT']) || checkPermission(['ADMIN','SALESORDER_PAY']) " style="margin-top: 30px;font-size: 30px;">{{ salesSummaryData.salesOrderCount }}</span>
          <span v-else style="margin-top: 30px;font-size: 30px;">***</span>
        </div>
      </el-col>
      <el-col :xs="8" :sm="8" :md="8" :lg="5" :xl="5">
        <div class="grid-content grid-active2">
          <div style="display: flex;">
            <span style="margin-right: 10px">本月销售收入(元)</span>
            <el-tooltip class="item" effect="dark" content="本月所有销售订单总额" placement="bottom"><el-button size="mini" class="rule-tap"/></el-tooltip>
          </div>
          <span v-if="checkPermission(['ADMIN','SALESORDER_SELECT']) || checkPermission(['ADMIN','SALESORDER_PAY'])" style="margin-top: 30px;font-size: 30px;">{{ salesSummaryData.salesIncomeAmount }}</span>
          <span v-else style="margin-top: 30px;font-size: 30px;">***</span>
        </div>
      </el-col>
      <el-col :xs="8" :sm="8" :md="8" :lg="5" :xl="5">
        <div class="grid-content grid-active3">
          <div style="display: flex;">
            <span style="margin-right: 10px">应收(元)</span>
            <el-tooltip class="item" effect="dark" content="目前为止待收入的款项总额" placement="bottom"><el-button size="mini" class="rule-tap"/></el-tooltip>
          </div>
          <span v-if="checkPermission(['ADMIN','ACCOUNTRECEIVABLE_SELECT'])" style="margin-top: 30px;font-size: 30px;">{{ salesSummaryData.accountReceivable }}</span>
          <span v-else style="margin-top: 30px;font-size: 30px;">***</span>
        </div>
      </el-col>
      <el-col :xs="8" :sm="8" :md="8" :lg="5" :xl="5">
        <div class="grid-content grid-active4">
          <div style="display: flex;">
            <span style="margin-right: 10px">应付(元)</span>
            <el-tooltip class="item" effect="dark" content="目前为止待支出的款项总额" placement="bottom"><el-button size="mini" class="rule-tap"/></el-tooltip>
          </div>
          <span v-if="checkPermission(['ADMIN','ACCOUNTPAYABLE_SELECT'])" style="margin-top: 30px;font-size: 30px;">{{ salesSummaryData.accountPayable }}</span>
          <span v-else style="margin-top: 30px;font-size: 30px;">***</span>
        </div>
      </el-col>
      <el-col :xs="8" :sm="8" :md="8" :lg="4" :xl="4">
        <div class="grid-content grid-active5">
          <div style="display: flex;">
            <span style="margin-right: 10px">当日销售额(元)</span>
            <el-tooltip class="item" effect="dark" content="当日所有销售订单总额" placement="bottom"><el-button size="mini" class="rule-tap"/></el-tooltip>
          </div>
          <span style="margin-top: 30px;font-size: 30px;">{{ salesSummaryData.currentDateSalesAmount }}</span>
        </div>
      </el-col>
    </el-row>
    <el-row :gutter="10">
      <el-col :xs="24" :sm="24" :md="24" :lg="13" :xl="14" style="background-color: #fff;">
        <el-tabs v-model="activeName" style="padding: 5px 10px 10px 10px">
          <el-tab-pane name="first" >
            <span slot="label" style="font-size: 20px;color: #1F7AFA;font-weight: 500;"><el-badge :value="total" :max="100" class="item" style="float: right;margin-left: 5px"/>待办事项</span>
            <!--审核消息-->
            <div v-loading="loading">
              <div v-for="(item, index) in taskDtoList" :key="index" class="order">
                <div class="left-main">
                  <i class="dot"/>
                  <span style="margin-left: 20px;color: #FB7E50;width: 64px">【审核】</span>
                  <a :href="`${item.url}&isReadOnly=true&taskInstanceId=${item.taskInstanceId}`" class="orderName">{{ item.processInstanceName }}</a>
                </div>
                <div class="right-main">
                  <span class="arriveTime">{{ item.arriveTime }}</span>
                  <el-button size="mini" type="primary" plain style="margin-left: 10px;border-radius: 20px;background-color: #F5F5F5; border: none;" @click="goTaskTodoInfo(item)">处理</el-button>
                </div>
              </div>
            </div>
            <el-pagination
              :total="total"
              :current-page="page"
              style="margin-top: 8px;"
              layout="total, prev, pager, next, sizes, jumper"
              @size-change="sizeChange"
              @current-change="pageChange"/>
          </el-tab-pane>
          <el-tab-pane name="second">
            <span slot="label" style="font-size: 20px;">已办事项</span>
            <div v-loading="loading">
              <div v-for="(item, index) in taskDoneList" :key="index" class="order">
                <div class="left-main">
                  <i class="dot"/>
                  <span style="margin-left: 20px;color: #FB7E50;width: 78px">【已审核】</span>
                  <a :href="item.url + '&isReadOnly=true'" class="orderName">{{ item.processInstanceName }}</a>
                </div>
                <div class="right-main">
                  <span class="arriveTime">{{ item.handleTime }}</span>
                </div>
              </div>
            </div>
            <el-pagination
              :total="doneTotal"
              :current-page="donePage"
              style="margin-top: 8px;"
              layout="total, prev, pager, next, sizes "
              @size-change="doneSizeChange"
              @current-change="donePageChange"/>
          </el-tab-pane>
        </el-tabs>
      </el-col>
      <el-col :xs="24" :sm="24" :md="24" :lg="11" :xl="10" >
        <div class="common-functions">
          <div class="title" style="width: 100%;">
            <span style="font-size: 20px;color: #1F7AFA;">常用功能</span>
            <hr>
          </div>
          <div class="item-content">
            <div v-if="checkPermission(['ADMIN', 'SPU_SELECT'])" class="common-item" @click="goOpenModule(1)">
              <div class="circle-item1"/>
              <span style="color: #333333;font-weight: bold;">商品管理</span>
            </div>
            <div v-if="checkPermission(['ADMIN', 'STOCKPILE_SELECT'])" class="common-item" @click="goOpenModule(2)">
              <div class="circle-item2"/>
              <span style="color: #333333;font-weight: bold;">库存管理</span>
            </div>
            <div v-if="checkPermission(['ADMIN', 'PRODUCTCONFIG_SELECT'])" class="common-item" @click="goOpenModule(3)">
              <div class="circle-item3"/>
              <span style="color: #333333;font-weight: bold;">配方管理</span>
            </div>
            <div v-if="checkPermission(['ADMIN', 'PRODUCTPLAN_SELECT'])" class="common-item" @click="goOpenModule(4)">
              <div class="circle-item4"/>
              <span style="color: #333333;font-weight: bold;">生产计划</span>
            </div>
            <div v-if="checkPermission(['ADMIN', 'CUSTOMER_SELECT'])" class="common-item" @click="goOpenModule(5)">
              <div class="circle-item5"/>
              <span style="color: #333333;font-weight: bold;">客户管理</span>
            </div>
            <div v-if="checkPermission(['ADMIN', 'SUPPLIER_SELECT'])" class="common-item" @click="goOpenModule(6)">
              <div class="circle-item6"/>
              <span style="color: #333333;font-weight: bold;">供应商管理</span>
            </div>
            <div v-if="checkPermission(['ADMIN', 'SALESORDER_SELECT'])" class="common-item" @click="goOpenModule(7)">
              <div class="circle-item7"/>
              <span style="color: #333333;font-weight: bold;">销售管理</span>
            </div>
            <div v-if="checkPermission(['ADMIN', 'PURCHASEORDER_SELECT'])" class="common-item" @click="goOpenModule(8)">
              <div class="circle-item8"/>
              <span style="color: #333333;font-weight: bold;">采购管理</span>
            </div>
            <div v-if="checkPermission(['ADMIN', 'CONTRACT_SELECT'])" class="common-item" @click="goOpenModule(9)">
              <div class="circle-item9"/>
              <span style="color: #333333;font-weight: bold;">合同管理</span>
            </div>
            <div v-if="checkPermission(['ADMIN', 'BRAND_SELECT'])" class="common-item" @click="goOpenModule(10)">
              <div class="circle-item10"/>
              <span style="color: #333333;font-weight: bold;">品牌管理</span>
            </div>
            <div v-if="checkPermission(['ADMIN', 'STOREHOUSE_SELECT'])" class="common-item" @click="goOpenModule(11)">
              <div class="circle-item11"/>
              <span style="color: #333333;font-weight: bold;">仓库管理</span>
            </div>
          </div>
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import checkPermission from '@/utils/permission'
import { mapGetters } from 'vuex'
import { list } from '@/api/tasktodo/tasktodo'
import { list as taskdoneList } from '@/api/taskdone/taskdone'
import { salesSummary } from '@/api/report/report'
// import { count } from '@/api/visits'

/**
 * 记录访问，只有页面刷新或者第一次加载才会记录
 */
// count().then(res => {})

export default {
  name: 'Dashboard',
  data() {
    return {
      activeName: 'first', plectData: ['123', '506', '161', '1556'], page: 1, size: 10, total: 0, taskDtoList: [],
      loading: false, taskDoneList: [], doneTotal: 0, donePage: 1, doneSize: 10, salesSummaryData: {}
    }
  },
  computed: {
    ...mapGetters([
      'roles'
    ])
  },
  created() {
    this.getTaskDotoList()
    this.getTaskDoneList()
    this.getSalesSummary()
  },
  methods: {
    checkPermission,
    delItem(index) {
      this.$myErrorNotify('已删除该功能')
      this.plectData.splice(index, 1)
    },
    getSalesSummary() {
      salesSummary().then(res => {
        this.salesSummaryData = res
      }).catch(err => {
        console.log(err)
        console.log('获取失败首页金额数据')
      })
    },
    add() {
      this.plectData.push('1')
    },
    getTaskDotoList() {
      this.loading = true
      list({ page: this.page, size: this.size }).then(res => {
        this.total = res.total
        this.taskDtoList = res.list
        this.loading = false
      }).catch(err => {
        console.log(err)
        this.loading = false
      })
    },
    getTaskDoneList() {
      taskdoneList({ page: this.donePage, size: this.doneSize }).then(res => {
        this.doneTotal = res.total
        this.taskDoneList = res.list
      }).catch(err => {
        console.log(err)
      })
    },
    pageChange(e) {
      this.page = e
      this.getTaskDotoList()
    },
    sizeChange(e) {
      this.page = 1
      this.size = e
      this.getTaskDotoList()
    },
    donePageChange(e) {
      this.donePage = e
      this.getTaskDoneList()
    },
    doneSizeChange(e) {
      this.donePage = 1
      this.doneSize = e
      this.getTaskDoneList()
    },
    goTaskTodoInfo(task) {
      const url = `${task.url}&isReadOnly=true&taskInstanceId=${task.taskInstanceId}`
      this.$router.push(url)
    },
    goOpenModule(valKey) {
      if (valKey === 1) {
        this.$router.push('/stock/spu')
      } else if (valKey === 2) {
        this.$router.push('/stock/stockpile')
      } else if (valKey === 3) {
        this.$router.push('/stock/productConfig')
      } else if (valKey === 4) {
        this.$router.push('/productPlanMan/productPlan')
      } else if (valKey === 5) {
        this.$router.push('/maindata/customer')
      } else if (valKey === 6) {
        this.$router.push('/maindata/supplier')
      } else if (valKey === 7) {
        this.$router.push('/salesOrderSelf/salesOrderInfo')
      } else if (valKey === 8) {
        this.$router.push('/purchaseMan/purchaseOrder')
      } else if (valKey === 9) {
        this.$router.push('/contractManager/contract')
      } else if (valKey === 10) {
        this.$router.push('/maindata/brand')
      } else if (valKey === 11) {
        this.$router.push('/maindata/storehouse')
      }
    }
  }
}
</script>

<style scoped lang="scss">
  a {
    cursor:pointe;
  }
  a:focus {
    color: #00CD00;
  }
  a:active {
    color: blue;
  }
.app-main {
    background-color: red;
 }
  .dashboard-container {
    padding: 20px 20px 0 20px;
  }
  .topTab {
    margin-bottom: 20px;
  }
  .grid-content {
    padding-left: 20px;
    display: flex;
    flex-direction: column;
    align-items: flex-start;
    justify-content: center;
    margin-bottom: 10px;
    height: 118px;
    font-size: 16px;
    border-radius: 23px;
    color: white;
    font-weight: bold;
    .rule-tap {
      border-radius: 10%;
      width: 20px ;
      height: 20px;
      border: none;
      background:url("~@/assets/workbench/icon_help_sel@2x.png") no-repeat center;
    }
  }
  .grid-active1 {
    background: url("~@/assets/workbench/banner_a@2x.png")no-repeat;
    background-size: 100% 100%;
  }
  .grid-active2 {
    background: url("~@/assets/workbench/banner_b@2x.png")no-repeat;
    background-size: 100% 100%;
  }
  .grid-active3 {
    background: url("~@/assets/workbench/banner_c@2x.png")no-repeat;
    background-size: 100% 100%;
  }
  .grid-active4 {
    background: url("~@/assets/workbench/banner_d@2x.png")no-repeat;
    background-size: 100% 100%;
  }
  .grid-active5 {
    background: url("~@/assets/workbench/banner_e@2x.png")no-repeat;
    background-size: 100% 100%;
  }
  .order {
    display: flex;
    justify-content: space-between;
    align-items: center;
    height: 70px;
    border-bottom: 1px dashed #DDDDDD;
    .orderName {
      white-space:nowrap;
      text-overflow:ellipsis;
      overflow: hidden;
    }
  }
  .left-main {
   display: flex;
   align-items: center;
    white-space:nowrap;
    text-overflow:ellipsis;
    overflow: hidden;
    .dot {
      margin-left: 10px;
      background-color: #BBBBBB;
    }
  }
.right-main {
  min-width:220px;
}
  .common-functions {
    margin-left: 20px;
    text-align: left;
    /*border: 1px solid #BBBBBB;*/
    padding: 10px 10px 30px 10px;
    background-color: #fff;

    .item-content {
      display: flex;
      justify-content: flex-start;
      flex-wrap: wrap;
      /*padding: 0 0px 0 50px;*/

      .common-item-add {
        display: flex;
        justify-content: center;
        align-items: center;
        margin: 20px 0 0 40px;
        width: 80px;
        height: 80px;
        border-radius: 50%;
        border: 1px solid #C0C0C0;
      }
      .common-item {
        /*padding: 0 70px;*/
        cursor: pointer;
        display: flex;
        flex-wrap: wrap;
        flex-direction: column;
        justify-content: space-between;
        margin: 20px 0 0 40px;
        width: 23%;
        height: 115px;
        text-align: center;

        .circle-item1 {
          width: 100%;
          height: 80px;
          border-radius: 50%;
          background:url("~@/assets/workbench/home_common_a@2x.png")no-repeat ;
          background-position: center;
          background-size: 80px 80px;
        }
        .circle-item2 {
          height: 80px;
          border-radius: 50%;
          background:url("~@/assets/workbench/home_common_b@2x.png")no-repeat;
          background-position: center;
          background-size: 80px 80px;
        }
        .circle-item3 {
          height: 80px;
          border-radius: 50%;
          background:url("~@/assets/workbench/home_common_c@2x.png")no-repeat;
          background-position: center;
          background-size: 80px 80px;
        }
        .circle-item4 {
          height: 80px;
          border-radius: 50%;
          background:url("~@/assets/workbench/home_common_d@2x.png")no-repeat;
          background-position: center;
          background-size: 80px 80px;
        }
        .circle-item5 {
          height: 80px;
          border-radius: 50%;
          background:url("~@/assets/workbench/home_common_e@2x.png")no-repeat;
          background-position: center;
          background-size: 80px 80px;
        }
        .circle-item6 {
          height: 80px;
          border-radius: 50%;
          background:url("~@/assets/workbench/home_common_f@2x.png")no-repeat;
          background-position: center;
          background-size: 80px 80px;
        }
        .circle-item7 {
          height: 80px;
          border-radius: 50%;
          background:url("~@/assets/workbench/home_common_g@2x.png")no-repeat;
          background-position: center;
          background-size: 80px 80px;
        }
        .circle-item8 {
          height: 80px;
          border-radius: 50%;
          background:url("~@/assets/workbench/home_common_h@2x.png")no-repeat;
          background-position: center;
          background-size: 80px 80px;
        }
        .circle-item9 {
          height: 80px;
          border-radius: 50%;
          background:url("~@/assets/workbench/home_common_i@2x.png")no-repeat;
          background-position: center;
          background-size: 80px 80px;
        }
        .circle-item10 {
          height: 80px;
          border-radius: 50%;
          background:url("~@/assets/workbench/home_common_j@2x.png")no-repeat;
          background-position: center;
          background-size: 80px 80px;
        }
        .circle-item11 {
          height: 80px;
          border-radius: 50%;
          background:url("~@/assets/workbench/home_common@2x.png")no-repeat;
          background-position: center;
          background-size: 80px 80px;
        }

        i {
          display: none;
          float: right;
        }
        .function-title {
          position: relative;
          font-size: 15px;
          left: 8px;
          top: 30px;

        }
      }
      .common-item:hover i {
        display: block;
      }
      .addIcon {
        font-size: 35px;
        color: #C0C0C0;
      }
    }
    .block {
      margin: auto;
      border: 1px solid red;
    }
  }
  .el-button--primary:hover{
    color: #1F7AFA;
  }
</style>
