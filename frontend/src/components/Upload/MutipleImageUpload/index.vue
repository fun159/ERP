<template>

  <div>
    <el-upload
      :on-preview="handlePictureCardPreview"
      :on-success="handleSuccess"
      :on-remove="handleRemove"
      :on-error="handleError"
      :headers="headers"
      :action="imagesUploadApi"
      :file-list="imgs"
      :accept="accept"
      :size="size"
      list-type="picture-card">
      <i class="el-icon-plus"/>
    </el-upload>
    <el-dialog :visible.sync="dialogVisible" :append-to-body="true" width="800px" size="small">
      <img :src="dialogImageUrl" width="100%" alt="">
    </el-dialog>
  </div>
</template>

<script>
import { getToken } from '@/utils/auth'
import { mapGetters } from 'vuex'

export default {
  name: 'MultipleImageUpload',
  props: {
    readonly: {
      type: Boolean,
      required: false,
      default: false
    },
    imgs: {
      type: Array,
      required: false,
      default() {
        return []
      }
    },
    accept: {
      type: String,
      required: false,
      default: 'image/gif,image/jpeg,image/jpg,image/bmp,image/png'
    },
    size: {
      type: String,
      required: false,
      default: 'mini'
    }
  },
  data() {
    return {
      dialogVisible: false, dialogImageUrl: '',
      headers: {
        'token': getToken()
      }
    }
  },
  computed: {
    ...mapGetters([
      'imagesUploadApi'
    ])
  },
  methods: {
    /**
     * 删除图片
     *
     * @param file
     * @param fileList
     */
    handleRemove(file, fileList) {
      this.imgs.splice(this.imgs.findIndex(item => item.uid === file.uid), 1)
    },
    /**
     * 显示图片大图
     *
     * @param file
     */
    handlePictureCardPreview(file) {
      this.dialogImageUrl = file.url
      this.dialogVisible = true
    },

    /**
     * 图片上传成功
     *
     * @param response
     * @param file
     * @param fileList
     */
    handleSuccess(response, file, fileList) {
      if (response && response.code === 200) {
        this.imgs.push({ name: file.name, url: response.data })
        // this.$emit('update:imgs', this.imgs)
      } else {
        console.error('上传失败', response)
        this.$myErrorNotify('上传失败')
      }
    },

    /**
     * 图片上传失败
     *
     * @param e
     * @param file
     */
    handleError(e, file) {
      this.$myErrorNotify(JSON.parse(e.message))
    }
  }
}
</script>

<style lang="scss" scoped>

</style>
