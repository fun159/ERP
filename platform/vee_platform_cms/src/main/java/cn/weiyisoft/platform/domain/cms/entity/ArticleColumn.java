package cn.weiyisoft.platform.domain.cms.entity;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

/**
* @author lai
* @date 2020-08-13
*/
@Entity
@Data
@Table(name="cms_article_column")
public class ArticleColumn implements Serializable {

    /**
     * id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * 栏目id
     */
    @Column(name = "column_id")
    private Long columnId;

    /**
     * 文章id
     */
    @Column(name = "article_id")
    private Long articleId;

    /**
     * 租户id
     */
    @Column(name = "tenant_id")
    private Long tenantId;
}