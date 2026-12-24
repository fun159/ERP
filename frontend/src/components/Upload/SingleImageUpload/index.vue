<template>
  <div>
    <el-upload
      :disabled="readonly"
      :on-success="handleSuccess"
      :on-error="handleError"
      :headers="headers"
      :action="imagesUploadApi"
      :show-file-list="false"
      :accept="accept"
      :size="size"
      list-type="picture-card">

      <img v-if="img" :src="img" :style="styleObject">
      <i v-else class="el-icon-plus"/>
      <div v-if="tips" slot="tip" class="el-upload__tip" style="padding-left: 10px;margin-top: 5px; font-size: 13px;">{{ tips }}</div>
  </el-upload></div>
</template>

<script>
import { getToken } from '@/utils/auth'
import { mapGetters } from 'vuex'

export default {
  name: 'ImageUpload',
  props: {
    readonly: {
      type: Boolean,
      required: false,
      default: false
    },
    img: {
      type: String,
      required: false,
      default: ''

    },
    tips: {
      type: String,
      required: false,
      default: ''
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
    },
    styleObject: {
      type: Object,
      required: false,
      default() {
        return {
          width: '100%',
          height: '100%'
        }
      }
    }
  },
  data() {
    return {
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
    // /**
    //    * 删除图片
    //    *
    //    * @param file
    //    * @param fileList
    //    */
    // handleRemove(file, fileList) {
    //   this.picUrl = null
    //   this.$emit('update:picUrl', null)
    // },
    // /**
    //    * 显示图片大图
    //    *
    //    * @param file
    //    */
    // handlePictureCardPreview(file) {
    //   this.picUrl = file.url
    //   this.dialogVisible = true
    // },

    /**
       * 图片上传成功
       *
       * @param response
       * @param file
       * @param fileList
       */
    handleSuccess(response, file, fileList) {
      if (response && response.code === 200) {
        // this.img = response.data
        this.$emit('update:img', response.data)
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
