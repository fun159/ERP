# 短信文档

## API开发指南
>  https://cloud.tencent.com/document/product/382/13297

## SDK文档
> https://qcloudsms.github.io/qcloudsms_java/

## 错误码

> https://cloud.tencent.com/document/product/382/3771

## 发送短信响应
> https://cloud.tencent.com/document/product/382/5976

参数	必选	类型	描述
result	是	number	错误码，0表示成功（计费依据），非0表示失败，更多详情请参见 错误码
errmsg	是	string	错误消息，result 非0时的具体错误信息
ext	否	string	用户的 session 内容，腾讯 server 回包中会原样返回
fee	否	number	短信计费的条数，计费规则请参考 国内短信内容长度计算规则 或 国际短信内容长度计算规则
sid	否	string	本次发送标识 ID，标识一次短信下发记录
