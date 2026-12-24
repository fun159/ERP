package cn.weiyisoft.platform.wms.service;

import cn.weiyisoft.platform.BaseTest;
import cn.weiyisoft.platform.domain.wms.entity.Spu;
import cn.weiyisoft.platform.domain.wms.dto.spu.SpuDto;
import cn.weiyisoft.platform.domain.wms.dto.spu.SpuQueryDto;
import cn.weiyisoft.platform.domain.wms.service.SpuService;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.compress.utils.Lists;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.*;
import java.util.stream.Collectors;

@Slf4j
public class SpuServiceTest extends BaseTest {
    @Autowired
    private SpuService spuService;

    @Test
    public void testFindAll() {
        List<Spu> all = this.spuService.findAll();
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void testList() {

        SpuQueryDto spuQueryDto = SpuQueryDto.builder().searchTxt("1").build();
        List<SpuDto> all = this.spuService.list(spuQueryDto);
        log.info(">>>>{}", new Gson().toJson(all));
    }


    @Test
    public void foreach() {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        List<Integer> oddlist = list.stream().filter(item -> item % 2 == 1)
                .collect(Collectors.toList());

//        oddlist.forEach(System.out::println);
        oddlist.forEach(System.out::println);


        Integer sum = list.stream().map(item -> item * 2).reduce(0, Integer::sum);
        System.out.println(sum);
    }


    @Test
    public void foreach2() {
        List<List<Integer>> list = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5, 6), Arrays.asList(7, 8, 9));
        List<Integer> collect = list.stream().flatMap(Collection::stream).collect(Collectors.toList());

        collect.forEach(System.out::println);

    }


    @Test
    public void map() {
        List<People> peopleList = Lists.newArrayList();
        peopleList.add(new People(10001L, "张三", 0));
        peopleList.add(new People(10002L, "李四", 1));
        peopleList.add(new People(10003L, "王五", 0));


        List<PeopleDto> peopleDtoList = peopleList.stream().map(item -> {
            PeopleDto peopleDto = new PeopleDto();
            peopleDto.setId(item.getId());
            peopleDto.setName(item.getName());
            peopleDto.setGenderLabel(Objects.equals(item.getGender(), 1) ? "男" : "女");
            return peopleDto;
        }).collect(Collectors.toList());

        peopleDtoList.forEach(System.out::println);


        Map<Integer, List<People>> genderGroup = peopleList.stream().collect(Collectors.groupingBy(People::getGender));


        genderGroup.forEach((k, v)->{
            System.out.println("gender:"+ k);
            System.out.println("value:" + new Gson().toJson(v));
        });


    }

}
