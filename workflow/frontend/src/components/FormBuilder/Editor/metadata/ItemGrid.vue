<template>
  <el-form label-position="top" label-width="80px" size="mini">
    <el-form-item label="列配置项（每行占比总和最多为24）">
      <div v-for="(item, i) in propData.cols" :key="i">
        <el-input-number v-model="item.span" :min="1" :max="24" label="列占比" size="small" />
        <i class="el-icon-circle-close" style="color: red;" @click="subOption(i)" />
      </div>

      <div style="width: 100%;">
        <i class="el-icon-circle-plus" style="color: #17B3A3;" title="增加选项" @click="addOption" />
      </div>
    </el-form-item>
  </el-form>
</template>

<script>
import itemBuilder from '@/utils/item-builder'

export default {
  name: 'ItemGrid',
  mixins: [itemBuilder],
  methods: {
    addOption() {
      this.propData.cols.push({
        span: 12,
        list: [
        ]
      })
    },
    subOption(index) {
      this.propData.cols.splice(index, 1)
    }
  }
}
</script>

<style>
</style>
