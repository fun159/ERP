<template>
  <div>
    <span v-if="item.type === 'input' || item.type === 'textarea' || item.type === 'number' || item.type === 'datetime'">
      {{ itemValue }}
    </span>
    <el-rate
      v-if="item.type === 'rate'"
      v-model="itemValue"
      :readonly="true"
    />
    <el-color-picker
      v-if="item.type === 'colorPicker'"
      v-model="itemValue"
      :readonly="true"
    />
    <el-slider
      v-if="item.type === 'slider'"
      :readonly="true"
    />
    <span v-if="item.type === 'itemText'">
      {{ item.options.defaultValue }}
    </span>
    <span v-if="item.type === 'radio' || item.type === 'checkbox' || item.type === 'select'">
      {{ getRadioTypeValueLabel() }}
    </span>
    <el-switch
      v-if="item.type === 'switch'"
      v-model="itemValue"
      active-color="#13ce66"
      inactive-color="#EEEEEE"
      :readonly="true"
    />
    <div v-if="item.type === 'html'" v-html="itemValue" />
    <div v-if="item.type === 'img' && itemValue">
      <img
        v-for="(img, i) in itemValue"
        :key="i"
        style="width: 100px; height: 100px"
        :src="img.url"
      >
    </div>
    <div v-if="item.type === 'file' && itemValue">
      <a v-for="(file, i) in itemValue" :key="i" :href="'/api/file/download/' + file.id"> {{ file.name }} </a>
    </div>
    <div v-if="item.type === 'user' && itemValue">
      {{ itemValue.map(i => i.label).join(' ') }}
    </div>
    <div v-if="item.type === 'role' && itemValue">
      {{ itemValue.map(i => i.label).join(' ') }}
    </div>
    <div v-if="item.type === 'organization' && itemValue">
      {{ itemValue.map(i => i.label).join(' ') }}
    </div>
  </div>
</template>

<script>
export default {
  name: 'FormInputItemView',
  props: {
    item: {
      type: Object,
      required: true
    },
    // eslint-disable-next-line vue/require-prop-types
    itemValue: {
      required: true
    }
  },
  methods: {
    getRadioTypeValueLabel() {
      if (this.itemValue) {
        return this.item.options.option.filter(o => this.itemValue.indexOf(o.value) >= 0).map(o => o.label).join(',')
      }
      return ''
    }
  }
}
</script>

<style scoped>

</style>
