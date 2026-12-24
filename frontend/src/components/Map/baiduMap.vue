<template lang="html">
  <div>
    <el-dialog v-dialogDrag :close-on-click-modal="false" :visible.sync="dialogVisible" :title="'地图定位('+title+')'" :show-close="false" width="800px" append-to-body>
      <div v-if="show">
        <baidu-map
          :center="center"
          :zoom="zoom"
          :scroll-wheel-zoom="true"
          class="map"
          @ready="handler"
          @click="getClickInfo">
          <bm-overview-map :is-open="true" anchor="BMAP_ANCHOR_BOTTOM_RIGHT"/>
          <bm-navigation anchor="BMAP_ANCHOR_TOP_LEFT"/>
          <bm-scale anchor="BMAP_ANCHOR_BOTTOM_RIGHT"/>
          <bm-geolocation :show-address-bar="true" :auto-location="true" anchor="BMAP_ANCHOR_BOTTOM_RIGHT"/>
          <bm-local-search :keyword="searchAddr" :auto-viewport="true" style="width:0px;height:0px;overflow: hidden;" @searchcomplete="searchcomplete"/>
          <bm-marker :position="marker" :z-index="999" :dragging="true" animation="BMAP_ANIMATION_DROP" @dragend="dragend" >
            <bm-label :content="form.addr" :label-style="{color: 'red', fontSize : '2px'}" :offset="{width: 0, height: 30}" />
          </bm-marker>
          <bm-context-menu>
            <bm-context-menu-item :callback="domarker" text="标记"/>
          </bm-context-menu>
          <bm-control>
            <div style="margin-top: 40px;margin-left: 70px;">
              <el-input v-model="searchAddr" placeholder="搜地点" class="input-with-select" size="mini"/>
            </div>
          </bm-control>
        </baidu-map>
      </div>
      <span slot="footer" class="dialog-footer" style="text-align: left;">
        <el-form :inline="true" :model="form" class="demo-form-inline" label-width="70px" size="mini">
          <el-form-item label="经纬度：">
            <el-input v-model="form.tude" disabled/>
          </el-form-item>
          <el-form-item label="地址：">
            <el-tooltip class="item" effect="dark" content="选择位置,右键标记" placement="top">
              <el-input v-model="form.addr" style=" width:280px"/>
            </el-tooltip>
          </el-form-item>
          <el-button type="primary" size="mini" @click="okClick">确 定</el-button>
          <el-button type="danger" size="mini" @click="dialogVisible = show = false">关 闭</el-button>
        </el-form>
      </span>
    </el-dialog>
  </div>
</template>
<script>
/* eslint-disable */
  export default {
  props: {},
  data() {
    return {
      title: '', type: 0,
      lng: 0, lat: 0,
      addr: '',
      show: true,
      dialogVisible: false,
      center: { lng: 0, lat: 0 }, // 经纬度
      zoom: 3, // 地图展示级别
      form: { lng: 0, lat: 0, tude: '', addr: '' },
      marker: { lng: 0, lat: 0 },
      searchAddr: '', // 搜索地点关键词
      index: 0// 添加多行记录时,行索引
    }
  },
  computed: {},
  watch: {
    dialogVisible() {
      if (this.dialogVisible === true) {
        if (this.lng === 0) {
          this.center = { lng: 113.86704, lat: 23.29901 }
          this.zoom = 8
          this.form = { lng: 0, lat: 0, tude: '', addr: '' }
          this.marker = { lng: 0, lat: 0 }
        } else {
          this.form = { lng: this.lng, lat: this.lat, tude: this.lng + ',' + this.lat, addr: this.addr }
          this.center = { lng: this.lng, lat: this.lat }
          this.marker = this.center
          this.zoom = 13
        }
      }
    }
  },
  created() {},
  mounted() {},
  methods: {
    // 监听地图加载完成{ BMap, map }
    handler() {},
    /**
    * 右键菜单 标记事件
    */
    domarker(e) {
      console.log(e)
      this.form.lng = e.point.lng
      this.form.lat = e.point.lat
      this.form.tude = e.point.lng + ',' + e.point.lat
      this.marker = e.point
      const geocoder = new BMap.Geocoder() // 创建地址解析器的实例
      geocoder.getLocation(e.point, rs => {
        this.form.addr = rs.address
      })
    },
    /**
    * 标记拖拽结束
    */
    dragend(e) {
      this.form.lng = e.point.lng
      this.form.lat = e.point.lat
      this.form.tude = e.point.lng + ',' + e.point.lat
      const geocoder = new BMap.Geocoder() // 创建地址解析器的实例
      geocoder.getLocation(e.point, rs => {
        console.log(rs.address)
        this.form.addr = rs.address
      })
    },
    /**
     * 确定按钮点击事件
     */
    okClick() {
      console.log(this.form)
      this.$emit('ListenMap', this.form, this.type, this.index)
      this.show = this.dialogVisible = false
    },
    /**
    * 点击获取到当前经纬度
    */
    getClickInfo(e) {
      this.form.lng = e.point.lng
      this.form.lat = e.point.lat
      this.marker = e.point
      this.form.tude = e.point.lng + ',' + e.point.lat
      const geocoder = new BMap.Geocoder() // 创建地址解析器的实例
      geocoder.getLocation(e.point, rs => {
        console.log(rs.address)
        this.form.addr = rs.address
      })

      // console.log(e.point.lng, e.point.lat)
    },
    /**
    * 检索完成后的回调函数
    */
    searchcomplete(e) {}
  }
}

</script>
<style lang="scss" scoped>
.map {
    width: 100%;
    height: 400px;
    /deep/.anchorBL {
        display: none;
    }
}
</style>
