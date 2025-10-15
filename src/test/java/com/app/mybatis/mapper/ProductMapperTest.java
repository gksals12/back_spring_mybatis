package com.app.mybatis.mapper;

import com.app.mybatis.domain.MemberVO;
import com.app.mybatis.domain.ProductVO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
public class ProductMapperTest {

    @Autowired
    private ProductMapper productMapper;

    @Test
    public void insertTest(){
        ProductVO productVO = new ProductVO();
        productVO.setProductName("모니터v3");
        productVO.setProductPrice(3000);
        productVO.setProductStock(20);
        productMapper.insert(productVO);
    }

    @Test
    public void selectAllTest(){
        productMapper.selectAll().stream().map(ProductVO::toString).forEach(log::info);
    }

    @Test
    public void selectOneTest(){
        ProductVO productVO = new ProductVO();
        productMapper.selectOne(1L).map(ProductVO::toString).ifPresent(log::info);
    }

    @Test
    public void updateTest(){
        ProductVO productVO = new ProductVO();
        productVO.setId(3L);
        productVO.setProductName("모니터v3");
        productVO.setProductPrice(3000);
        productVO.setProductStock(30);
        productMapper.update(productVO);
    }

    @Test
    public void deleteTest(){
        productMapper.delete(4L);
    }
}
