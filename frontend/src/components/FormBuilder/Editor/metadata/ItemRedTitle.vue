<template>
  <el-form label-position="top" label-width="80px" size="mini">
    <el-form-item label="标题">
      <el-input v-model="propData.title" size="small" />
    </el-form-item>
    <el-form-item label="标题字体大小">
      <el-input-number v-model="propData.options.fontSize" :min="1" :max="50" />
    </el-form-item>
    <el-form-item label="标题颜色">
      <el-color-picker v-model="propData.options.textColor" />
    </el-form-item>
  </el-form>
</template>

<script>
import itemBuilder from '@/utils/item-builder'

export default {
  name: 'ItemRedTitle',
  mixins: [itemBuilder],
  mounted() {},
  methods: {}
}
</script>

<style>
</style>
