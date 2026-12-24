package cn.weiyisoft.platform.base.exception;

import cn.weiyisoft.platform.base.core.result.R;
import cn.weiyisoft.platform.base.core.result.Result;
import cn.weiyisoft.platform.base.core.result.ResultCode;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.AuthorizationException;
import org.apache.shiro.authz.UnauthorizedException;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import java.sql.SQLException;
import java.sql.SQLSyntaxErrorException;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static cn.weiyisoft.platform.base.core.result.ResultCode.BUS_TOKEN_INVALID;


@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {



    @ExceptionHandler(BusException.class)
    @ResponseBody
    public Result busExceptionHandler(BusException e) {
        Result resultData = new Result();

        resultData.setCode(e.getResultCode());
        resultData.setMsg(e.getMessage());
        log.error("统一处理业务异常：", e);
        return resultData;
    }

    // 需要单独处理Hibernate validator 中的异常信息
    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseBody
    public Result handleConstraintViolationException(ConstraintViolationException cve){
        log.error("转换错误", cve);
        Set<ConstraintViolation<?>> cves = cve.getConstraintViolations();
        String messages = cves.stream().map(ConstraintViolation::getMessage).collect(Collectors.joining(";"));
        return R.fail(ResultCode.PARAM_INVALID, messages);

    }
    // 需要单独处理Hibernate validator 中的异常信息
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseBody
    public Result handleMethodArgumentNotValidException(MethodArgumentNotValidException cve){
        log.error("转换错误", cve);
        List<ObjectError> allErrors = cve.getBindingResult().getAllErrors();
        String messages = allErrors.stream().map(ObjectError::getDefaultMessage).collect(Collectors.joining(";"));
        return R.fail(ResultCode.PARAM_INVALID, messages);

    }

    @ExceptionHandler(BindException.class)
    @ResponseBody
    public Result handleConstraintViolationException(BindException be) {
        log.error("绑定参数异常", be);
        BindingResult bindingResult = be.getBindingResult();
        List<ObjectError> allErrors = bindingResult.getAllErrors();

        List<BindErrorMsg> bindErrorMsgs = new Gson().fromJson(new Gson().toJson(allErrors), new TypeToken<List<BindErrorMsg>>() {}.getType());

        String errorMsg = bindErrorMsgs.stream().map(e -> String.join(":", e.getField() , e.getDefaultMessage())).collect(Collectors.joining(";"));
        return R.fail(ResultCode.PARAM_INVALID, errorMsg);

    }

    @ExceptionHandler(UnauthorizedException.class)
    @ResponseBody
    public Result handleUnauthorizedException(UnauthorizedException cve){
        log.error("没有权限", cve);

        return R.fail(ResultCode.UNAUTHORIZATION, "您好，您还没有权限");

    }
    @ExceptionHandler(AuthorizationException.class)
    @ResponseBody
    public Result handleAuthorizationException(AuthorizationException cve){
        log.error("没有权限", cve);

        return R.fail(ResultCode.UNAUTHORIZATION, "您好，您还没有权限");

    }

    /**
     * 数据库异常
     *
     * @param cve
     * @return
     */
    @ExceptionHandler(SQLSyntaxErrorException.class)
    @ResponseBody
    public Result handleSQLSyntaxErrorException(SQLSyntaxErrorException cve){
        log.error("数据库异常", cve);

        return R.fail(ResultCode.INTERNAL_SERVER_ERROR, "您好，请联系系统管理员");

    }


    @ExceptionHandler(Exception.class)
    @ResponseBody
    public Result exceptionHandler(Exception e) {
        log.error("统一处理系统异常：", e);

        if (e.toString().contains("SQL")) {
            return R.fail(ResultCode.PARAM_INVALID, "您好，请联系系统管理员");
        }
        return R.fail(ResultCode.INTERNAL_SERVER_ERROR, e.getMessage());
    }



}
