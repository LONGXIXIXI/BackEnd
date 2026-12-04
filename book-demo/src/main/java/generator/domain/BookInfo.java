package generator.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName book_info
 */
@TableName(value ="book_info")
@Data
public class BookInfo {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private int id;

    /**
     * 
     */
    private String bookName;

    /**
     * 
     */
    private String author;

    /**
     * 
     */
    private int count;

    /**
     * 
     */
    private BigDecimal price;

    /**
     * 
     */
    private String publish;

    /**
     * 0-无效, 1-正常, 2-不允许借阅
     */
    private Integer status;

    /**
     * 
     */
    private Date createTime;

    /**
     * 
     */
    private Date updateTime;
}