<template>
  <div>
    <p :style="{fontSize: item.options.fontSize + 'px', color: item.options.textColor}" class="header">{{ item.title }}</p>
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
