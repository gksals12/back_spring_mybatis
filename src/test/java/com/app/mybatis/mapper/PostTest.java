package com.app.mybatis.mapper;

import com.app.mybatis.domain.MemberVO;
import com.app.mybatis.domain.PostDTO;
import com.app.mybatis.domain.PostVO;
import com.app.mybatis.domain.ProductVO;
import com.app.mybatis.enums.PostStatus;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.lang.reflect.Member;

@SpringBootTest
@Slf4j
public class PostTest {

    @Autowired
    private PostMapper postMapper;
    @Autowired
    private MemberMapper memberMapper;

/*    @Test
    public void insertTest(){
        PostVO postVO = new PostVO();
        postVO.setPostTitle("오늘 뭐먹지");
        postVO.setPostContent("오늘 메뉴 추천 좀!");
        postVO.setPostStatus("PUBLIC".equals("PUBLIC") ? PostStatus.PUBLIC : PostStatus.PRIVATE);
        postVO.setMemberId(1L);
        postMapper.insert(postVO);
    }*/

/*    @Test
    public void insertTest(){
        PostVO postVO = new PostVO();
        postVO.setPostTitle("나만의 비밀");
        postVO.setPostContent("오늘 사실 안 아픔!");
        postVO.setPostStatus("PRIVATE".equals("PUBLIC") ? PostStatus.PUBLIC : PostStatus.PRIVATE);
        postVO.setMemberId(1L);
        postMapper.insert(postVO);
    }*/

    @Test
    public void insertTest(){
        MemberVO memberVO = new MemberVO();
        memberVO.setMemberEmail("test456@gmail.com");
        memberVO.setMemberPassword("1234");
        memberMapper.select(memberVO)
                .map(MemberVO::getId)
                .ifPresent( memberId -> {
                    PostVO postVO = new PostVO();
                    postVO.setPostTitle("test");
                    postVO.setPostContent("test");
                    postVO.setPostStatus("PRIVATE".equals("PUBLIC") ? PostStatus.PUBLIC : PostStatus.PRIVATE);
                    postVO.setMemberId(memberId);
                    postMapper.insert(postVO);
                });
    }

    @Test
    public void selectAll(){
        log.info("게시물 전체 조회 {}", postMapper.selectAll());
    }

    @Test
    public void select(){
        postMapper.updateReadCount(1L);
        postMapper.select(1L).map(PostDTO::toString).ifPresent(log::info);
    }

    @Test
    public void update (){
        MemberVO memberVO = new MemberVO();
        memberVO.setMemberEmail("test456@gmail.com");
        memberVO.setMemberPassword("1234");
        memberMapper.select(memberVO).map(MemberVO::getId).ifPresent(memberId-> {
           postMapper.select(7L).ifPresent(postDTO -> {
               PostVO postVO = new PostVO();
               postVO.setId(postDTO.getId());
               postVO.setPostTitle("업데이트");
               postVO.setPostContent("업데이트완");
               postVO.setPostStatus(postDTO.getPostStatus());
               postMapper.update(postVO);
           });
        });

    }

    @Test
    public void delete(){
        postMapper.delete(1L);
    }


}
