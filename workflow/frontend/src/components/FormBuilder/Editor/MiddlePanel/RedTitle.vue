<template>
  <div>
    <p class="header" :style="{fontSize: item.options.fontSize + 'px', color: item.options.textColor}">{{ item.title }}</p>
    <div class="red-line" />
  </div>
</template>

<script>
export default {
  name: 'RedTitle',
  props: {
    item: {
      type: Object,
      required: true
    }
  },
  data: function() {
    return {
    }
  }
}
</script>

<style scoped>
  .header {
    text-align: center;
  }

  .red-line {
    border-bottom: 2px solid red;
  }
</style>
