<template>
  <div>
    <el-upload
      :action="imagesUploadApi"
      :show-file-list="false"
      :on-success="uploadSuccess"
      :headers="headers"
      class="avatar-uploader quill-img"
    />
    <quill-editor
      ref="myQuillEditor"
      v-model="content"
      :options="editorOption"
      style="min-height: 200px;"
      @blur="onEditorBlur($event)"
      @focus="onEditorFocus($event)"
      @change="onEditorChange($event)"
    />
  </div>
</template>
<script>
import { quillEditor } from 'vue-quill-editor'
import 'quill/dist/quill.core.css'
import 'quill/dist/quill.snow.css'
import 'quill/dist/quill.bubble.css'

import { mapGetters } from 'vuex'
import { getToken } from '@/utils/auth'

import * as Quill from 'quill' // 引入编辑器
// quill编辑器的字体
var fonts = ['SimSun', 'SimHei', 'Microsoft-YaHei', 'KaiTi', 'FangSong', 'Arial', 'Times-New-Roman', 'sans-serif']
var Font = Quill.import('formats/font')
Font.whitelist = fonts // 将字体加入到白名单
Quill.register(Font, true)

export default {
  components: {
    quillEditor
  },
  props: {
    editorContent: {
      type: String,
      required: false,
      default: ''
    }
  },
  data() {
    return {
      headers: {
        'token': getToken()
      },
      content: this.editorContent,
      editorOption: {
        placeholder: '请在这里输入内容',
        theme: 'snow',
        modules: {
          toolbar: {
            container: [
              ['bold', 'italic', 'underline', 'strike'],
              [{ 'list': 'ordered' }, { 'list': 'bullet' }],
              [{ 'indent': '-1' }, { 'indent': '+1' }],
              [{ 'direction': 'rtl' }],
              [{ 'color': [] }, { 'background': [] }],
              [{ 'align': [] }],
              ['image'],
              [{ 'size': ['small', false, 'large', 'huge'] }],
              [{ 'header': [1, 2, 3, 4, 5, 6, false] }],
              [{ 'font': fonts }]
            ],
            handlers: {
              'image': function(value) {
                if (value) {
                  // 触发input框选择图片文件
                  document.querySelector('.quill-img input').click()
                } else {
                  this.quill.format('image', false)
                }
              }
            }
          }
        }
      }
    }
  },
  computed: {
    ...mapGetters([
      'imagesUploadApi'
    ])
  },
  methods: {
    // 把已经上传的图片显示回富文本编辑框中
    uploadSuccess(res) {
      // res返回的格式是{url:"图片的路径"}，这个是后台接口返回的
      const quill = this.$refs.myQuillEditor.quill
      quill.focus()
      quill.insertEmbed(quill.getSelection().index, 'image', res.data)
    },
    onEditorReady(editor) {
      // 准备编辑器
    },
    onEditorBlur() {
      // 失去焦点事件
    },
    onEditorFocus() {
      // 获得焦点事件
    },
    onEditorChange({ editor, html, text }) {
      // 内容改变事件
      console.log('>>>>html>', html)
      console.log('>>>>>text>', text)
      this.$emit('contentChange', html)
    }
  }
}
</script>

<style>
  .ql-editor {
    height: 400px;
  }

</style>
