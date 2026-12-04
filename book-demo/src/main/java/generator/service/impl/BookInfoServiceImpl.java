package generator.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import generator.domain.BookInfo;
import generator.service.BookInfoService;
import generator.mapper.BookInfoMapper;
import org.springframework.stereotype.Service;

/**
* @author 14151
* @description 针对表【book_info】的数据库操作Service实现
* @createDate 2026-12-03 10:06:31
*/
@Service
public class BookInfoServiceImpl extends ServiceImpl<BookInfoMapper, BookInfo>
    implements BookInfoService{

}




