<template>
  <div v-loading="loading">
    <el-upload
      :disabled="readonly"
      :before-upload="beforeUpload"
      :on-success="handleSuccess"
      :on-error="handleError"
      :on-progress="handleProgress"
      :headers="headers"
      :action="uploadFileApi"
      :show-file-list="false"
      :size="size"
      :accept="acceptTypes"
      list-type="picture-card">

      <div v-if="uploadType ==='img'" class="preview-wrapper">
        <img v-if="file" :src="file" :style="styleObject" class="preview" >
        <i v-else class="el-icon-plus"/>
      </div>
      <div v-else-if="uploadType ==='video'" class="preview-wrapper">
        <video v-if="file" :src="file" :style="styleObject" controls="controls" class="preview"/>
        <i v-else class="el-icon-plus"/>
      </div>
      <div v-else-if="uploadType ==='audio'" class="preview-wrapper">
        <audio v-if="file" :src="file" :style="styleObject" controls="controls" class="preview"/>
        <i v-else class="el-icon-plus"/>
      </div>

      <div v-if="tips" slot="tip" class="el-upload__tip" style="text-align: center; margin-top: 5px; font-size: 13px;">{{
      tips }}
      </div>
    </el-upload>
  </div>
</template>

<script>
import { getToken } from '@/utils/auth'
import { mapGetters } from 'vuex'

export default {
  name: 'MediaUpload',
  props: {
    readonly: {
      type: Boolean,
      required: false,
      default: false
    },
    file: {
      type: String,
      required: false,
      default: ''

    },
    fileSize: {
      type: [String, Number],
      required: false,
      default: null

    },
    formattedFileSize: {
      type: String,
      required: false,
      default: null

    },
    fileDuration: {
      type: [String, Number],
      required: false,
      default: null

    },
    formattedFileDuration: {
      type: String,
      required: false,
      default: null

    },
    fileName: {
      type: String,
      required: false,
      default: null

    },
    uploadType: {
      type: String,
      required: false,
      default: 'img',
      validator(val) {
        return ['img', 'video', 'audio'].indexOf(val) !== -1
      }
    },
    tips: {
      type: String,
      required: false,
      default: ''
    },

    accept: {
      type: String,
      required: false,
      default: ''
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
          width: '146px',
          height: '146px',
          overflow: 'hidden'

        }
      }
    }
  },
  data() {
    return {
      headers: {
        'token': getToken()
      },
      loading: false
    }
  },
  computed: {
    ...mapGetters([
      'uploadFileApi'
    ]),
    acceptTypes() {
      if (this.accept) {
        return this.accept
      }

      // return 'image/*,video/*,audio/*'
      return 'image/*,video/*,audio/*'
    }
  },
  methods: {
    // 上传前回调
    beforeUpload(file) {
      const fileSize = file.size / 1024 / 1024
      if (fileSize > 100) {
        this.$myErrorNotify('视频大小不能超过50MB')
        return false
      }
      let uploadType = 'img'
      if (['video/mp4', 'video/ogg', 'video/flv', 'video/avi', 'video/wmv', 'video/rmvb', 'video/mov'].indexOf(file.type) > -1) {
        uploadType = 'video'
      }
      this.uploadType = uploadType
      // this.$emit('changeUploadType', uploadType)
      this.$emit('update:uploadType', uploadType)
    },

    /**
       * 上传成功
       *
       * @param response
       * @param file
       * @param fileList
       */
    handleSuccess(response, file, fileList) {
      if (response && response.code === 200) {
        this.$emit('update:file', response.data)
        if (this.$parent.clearValidate) {
          this.$parent.clearValidate()
        }
      } else {
        console.error('上传失败', response)
        this.$myErrorNotify('上传失败')
      }
      this.loading = false
    },

    /**
       * 上传失败
       *
       * @param e
       * @param file
       */
    handleError(e, file) {
      this.$myErrorNotify(JSON.parse(e.message))
      this.loading = false
    },
    /**
     * 上传时
     * */
    handleProgress(e, file) {
      this.loading = true
      console.log(this.loading)
    }
  }
}
</script>

<style lang="scss" scoped>
  .preview-wrapper {
    display: flex;
    justify-content: center;
    align-items: center;
    width:146px !important;
    height:146px !important;
    overflow: hidden
  }
  .preview {
    width:100%;

  }

</style>
