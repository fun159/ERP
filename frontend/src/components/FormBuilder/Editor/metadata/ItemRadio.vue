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
    <el-form-item label="数据绑定key">
      <el-input v-model="propData.key" :disabled="true" size="small" />
    </el-form-item>

    <el-form-item label="选项">
      <el-radio-group>
        <div v-for="(item, i) in propData.options.option" :key="i">
          <el-checkbox :label="item.value" :disabled="true" style="float: left">
            <el-input v-model="item.label" size="small" style="width:80px!important;" title="删除选项" />
            <el-input v-model="item.value" size="small" style="width:80px!important;" title="删除选项" />
            <i class="el-icon-circle-close" style="color: red;" @click="subOption(i)" />
          </el-checkbox>
        </div>
      </el-radio-group>

      <div>
        <i class="el-icon-circle-plus" style="color: #17B3A3;" title="增加选项" @click="addOption" />
      </div>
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
    <el-form-item v-if="businessBuilder" label="是否作为查询条件">
      <el-switch v-model="propData.options.query.enabled" active-color="#13ce66" inactive-color="#EEEEEE" />
    </el-form-item>
    <el-form-item v-if="businessBuilder" label="查询限制">
      <el-select v-model="propData.options.query.con" :disabled="!propData.options.query.enabled" placeholder="请选择">
        <el-option
          v-for="item in propData.options.query.cons"
          :key="item.value"
          :label="item.label"
          :value="item.value"
        />
      </el-select>
    </el-form-item>
  </el-form>
</template>

<script>
import itemBuilder from '@/utils/item-builder'

export default {
  name: 'ItemRadio',
  mixins: [itemBuilder],
  methods: {
    addOption() {
      this.propData.options.option.push({
        value: `值${this.propData.options.option.length + 1}`,
        label: `选项${this.propData.options.option.length + 1}`
      })
    },
    subOption(index) {
      this.propData.options.option.splice(index, 1)
    }
  }
}
</script>

<style>
</style>
