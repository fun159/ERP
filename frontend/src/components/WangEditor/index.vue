<template>
  <div>
    <div ref="editor" style="text-align:left" />
  </div>
</template>

<script>
import E from 'wangeditor'

export default {
  name: 'Editor',
  props: {
    editorContent: {
      type: String,
      default: ''
    }
  },
  data() {
    return {
      editor: null
    }
  },
  watch: {
    editorContent(val) {
      this.editor.txt.html(val)
    }
  },
  mounted() {
    this.editor = new E(this.$refs.editor)
    // editor.customConfig.html(this.editorContent)
    this.editor.customConfig.onchange = (html) => {
      this.$emit('changeContent', html)
    }
    this.editor.create()
    this.editor.txt.html(this.editorContent)
  }
}
</script>

<style scoped>
</style>
