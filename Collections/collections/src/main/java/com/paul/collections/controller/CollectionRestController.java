package com.paul.collections.controller;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("collections")

public class CollectionRestController {

    @GetMapping("home")
    public String home(){
        return "Welcome home";
    }
    @GetMapping("arr")
    public List<Integer> Arr(){
        List<Integer> list = new ArrayList<Integer>();

        list.add(1);
        list.add(120);
        list.add(110);

        return list;
    }

    @PostMapping("randomarr")
    public List<Integer> RandomArray(@RequestParam int bound){

        Random ran = new Random();

        List<Integer> list = new ArrayList<>();

        for(int i=0;i<100;i++)
            list.add(ran.nextInt(bound));

        return list;
    }

    @PostMapping("streamMax")
    public int StreamMax(@RequestParam int bound, @RequestParam int countOfNums){

        Random ran = new Random();

        List<Integer> list = new ArrayList<>();

        for(int i=0;i<countOfNums;i++)
            list.add(ran.nextInt(bound));



        System.out.println(list);
        return list.stream()
                .mapToInt(n -> n)
                .max()
                .orElse(0);

    }

    @PostMapping("streamsum")
    public int StreamSum(@RequestParam int bound, @RequestParam int countOfNums) {

        Random ran = new Random();

        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < countOfNums; i++)
            list.add(ran.nextInt(bound));


        System.out.println(list);
        return list.stream()
               .map(n -> {
                   try{
                       Thread.sleep(1);
                   }
                   catch(Exception e){}
                    return n;
                })
                .mapToInt(n -> n)
                .sum();

    }

    @PostMapping("parallalstreamsum")
    public int ParallalStreamSum(@RequestParam int bound, @RequestParam int countOfNums) {

        Random ran = new Random();
        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < countOfNums; i++)
            list.add(ran.nextInt(bound));

        System.out.println(list);
        return list.parallelStream()
                .map(n -> {
                    try{
                        Thread.sleep(1);
                    }
                    catch(Exception e){}
                    return n;
                })
                .mapToInt(n -> n)
                .sum();

    }

    @PostMapping("getset")
    public Collection<Integer> GetSet(){

        Collection<Integer> set = new HashSet<>();
        set.add(38);
        set.add(18);
        set.add(25);
        set.add(82);
        set.add(13);
        set.add(38);
        set.add(38);
        set.add(38);

        return set;
    }

    @PostMapping("getmap")
    public Map<String, Integer> GetMap(){

        Map<String, Integer> item = new HashMap<>();

        item.put("76015", 20);
        item.put("76016", 25);


        return item;
    }

    @PostMapping("getmapvalue")
    public Integer GetMapValue(@RequestBody String key){

        HashMap<String, Integer> item = new HashMap<>();

        item.put("76015", 20);
        item.put("76016", 25);

        return item.get(key);
    }
}
