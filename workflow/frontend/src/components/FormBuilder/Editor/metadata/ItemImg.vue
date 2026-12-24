<template>
  <el-form label-position="top" label-width="80px" size="mini">
    <el-form-item label="标题">
      <el-input v-model="propData.title" size="small" />
    </el-form-item>
    <el-form-item label="表字段code">
      <el-input v-model="propData.code" size="small" />
    </el-form-item>
    <el-form-item label="宽度">
      <el-input v-model="propData.options.width" size="small" />
    </el-form-item>
    <el-form-item label="标题宽度">
      <el-checkbox v-model="propData.options.isLabelWidth">自定义</el-checkbox>
      <el-input-number v-model="propData.options.labelWidth" :disabled="!propData.options.isLabelWidth" :min="1" :max="200" />
    </el-form-item>
    <el-form-item label="最大上传数">
      <el-input-number v-model="propData.options.limit" :min="1" :max="10" />
    </el-form-item>
    <el-form-item label="提示说明文字">
      <el-input v-model="propData.options.tip" size="small" />
    </el-form-item>
    <el-form-item label="数据绑定key">
      <el-input v-model="propData.key" size="small" :disabled="true" />
    </el-form-item>
    <el-form-item label="是否必填">
      <el-switch v-model="propData.options.required" active-color="#13ce66" inactive-color="#EEEEEE" />
    </el-form-item>
    <el-form-item label="是否禁用">
      <el-switch v-model="propData.options.disabled" active-color="#13ce66" inactive-color="#EEEEEE" />
    </el-form-item>
    <el-form-item v-if="businessBuilder" label="是否在列表中显示">
      <el-switch v-model="propData.options.isShowInRow" active-color="#13ce66" inactive-color="#EEEEEE" />
    </el-form-item>
  </el-form>
</template>

<script>
import itemBuilder from '@/utils/item-builder'

export default {
  name: 'ItemImg',
  mixins: [itemBuilder],
  mounted() {},
  methods: {}
}
</script>

<style>
</style>
