package de.jonashackt.springbootvuejs.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name = "users")
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(description = "用户类")
public class User extends LongIdEntity {
    @Column(length = 100, nullable = false)
    @ApiModelProperty(value = "登录名", example = "admin")
    private String username;

    @Column(length = 100, nullable = false)
    @ApiModelProperty(value = "密码", example = "123456")
    private String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }
}
