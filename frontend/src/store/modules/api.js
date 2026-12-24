const baseUrl = process.env.BASE_API
const wfUrl = process.env.WF_BASE_API
const api = {
  state: {
    // 实时控制台
    socketApi: baseUrl + '/websocket?token=kl',
    // 图片上传
    imagesUploadApi: baseUrl + '/adminapi/sys/upload/upload',

    // 上传文件
    uploadFileApi: baseUrl + '/adminapi/sys/upload/upload',
    // 修改头像
    updateAvatarApi: baseUrl + '/adminapi/user/updateAvatar',
    // 上传文件到七牛云
    qiNiuUploadApi: baseUrl + '/api/qiNiuContent',
    // Sql 监控
    sqlApi: baseUrl + '/druid',
    // swagger
    swaggerApi: baseUrl + '/swagger-ui.html',
    // formDefApi
    formDefApi: wfUrl + '/#/form/create',
    formDefEditUrl: wfUrl + '/#/form/edit'
  }
}

export default api
