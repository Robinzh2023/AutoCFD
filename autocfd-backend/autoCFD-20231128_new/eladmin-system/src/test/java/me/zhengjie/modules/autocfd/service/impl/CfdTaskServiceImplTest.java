package me.zhengjie.modules.autocfd.service.impl;

import me.zhengjie.modules.autocfd.domain.CfdResource;
import me.zhengjie.modules.autocfd.domain.CfdTask;
import me.zhengjie.modules.autocfd.repository.CfdResourceRepository;
import me.zhengjie.modules.autocfd.service.vo.CfdTaskVo;
import me.zhengjie.utils.DateUtil;
import me.zhengjie.utils.StringUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class CfdTaskServiceImplTest {

    @InjectMocks
    private CfdTaskServiceImpl cfdTaskService;

    @Mock
    CfdResourceRepository cfdResourceRepository;

//    @Test
//    void testStatic() {
//        try(MockedStatic<DateUtil> mocked = Mockito.mockStatic(DateUtil.class)) {
//            mocked.when(()->{
//               DateUtil.toLocalDateTime(any());
//            }).thenReturn(LocalDateTime.from(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").parse("2021-06-15 00:00:00")));
//            cfdTaskService.testStatic();
//        }
//    }
}