<template>
  <el-dialog :append-to-body="true" :visible.sync="dialog" :close-on-click-modal="false" title="审核流程图" class="dialog-process" width="1000px">
    <img src="@/assets/login/process.jpg" alt="" style="width: 100%;height: 600px">
  </el-dialog>
</template>

<script>
export default {
  name: 'Index',
  data() {
    return {
      dialog: false
    }
  }
}
</script>

<style scoped>
 .dialog-process {
   padding: 0;
 }
</style>
