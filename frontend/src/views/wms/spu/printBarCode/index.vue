<template>
  <div class="container">
    <el-button type="success" class="np-print" @click="doPrint">打印标签</el-button>
    <div v-for="(item, index) in barCodeArr" :key="index" class="barcode-container">
      <span style="margin-right: 50px">商品名称：{{ item.goodsName }}</span>
      <span>商品编号：{{ item.barcode }}</span>
      <div class="imgbottom"><img class="barcode"></div>
    </div>
  </div>
</template>

<script>
import JsBarcode from 'jsbarcode'
export default {
  name: 'Index',
  data() {
    return {
      form: {
        goodsName: '',
        barcode: ''
      },
      barCodeArr: [],
      printTotal: 1
    }
  },
  created() {
    this.printTotal = this.$route.query.printTotal
    this.form.goodsName = this.$route.query.goodsName
    this.form.barcode = this.$route.query.barcode
    for (let i = 0; i < this.printTotal; i++) {
      this.barCodeArr.push(this.form)
    }
  },
  mounted() {
    this.getJsBarcode()
  },
  methods: {
    getJsBarcode() {
      JsBarcode(`.barcode`, `${this.form.barcode}`, { format: 'code128', fontSize: '30' })
    },
    doPrint() {
      window.print()
    }
  }
}
</script>

<style scoped lang="scss">
 .container {
 }
  .barcode-container {
    margin-top: 10px;
    padding: 5px 0 0 5px;
    display: flex;
    justify-content: flex-start;
    align-items: flex-start;
    flex-wrap: wrap;
    font-size: 12px;
    width: 180px;
    border: 1px solid black;
  }
 .imgbottom {
 img {
   width: 40mm;
   height: 20mm;
 }
 }
 .print {
   border: 1px solid red;
   float: right;
   margin-right: 1600px;
 }
  @media print {
    .np-print {
      visibility: hidden;
      height: 0;
    }
  }
</style>
