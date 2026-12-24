<template lang="html">
  <div>
    <el-dialog v-dialogDrag :visible.sync="dialogVisible" :close-on-click-modal="false" title="位置详情" width="400px" append-to-body>
      <baidu-map
        :center="center"
        :zoom="zoom"
        :scroll-wheel-zoom="true"
        class="map"
        @ready="handler">
        <bm-scale anchor="BMAP_ANCHOR_BOTTOM_RIGHT"/>
        <bm-geolocation :show-address-bar="true" :auto-location="true" anchor="BMAP_ANCHOR_BOTTOM_RIGHT"/>
        <bm-marker :position="marker" :z-index="999" :dragging="true" animation="BMAP_ANIMATION_DROP" />
      </baidu-map>
    </el-dialog>
  </div>
</template>
<script>

export default {
  props: {},
  data() {
    return {
      lng: 0, lat: 0,
      dialogVisible: false,
      center: { lng: 0, lat: 0 }, // 经纬度
      zoom: 3, // 地图展示级别
      marker: { lng: 0, lat: 0 }
    }
  },
  computed: {},
  watch: {
    dialogVisible() {
      if (this.dialogVisible === true) {
        this.center = { lng: this.lng, lat: this.lat }
        this.marker = this.center
        this.zoom = 17
      }
    }
  },
  created() {},
  mounted() {},
  methods: {
    // 监听地图加载完成{ BMap, map }
    handler() {}
  }
}

</script>
<style lang="scss" scoped>
.map {
    width: 100%;
    height: 300px;
    /deep/.anchorBL {
        display: none;
    }
}
</style>
