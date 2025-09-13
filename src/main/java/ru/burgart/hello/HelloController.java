package ru.burgart.hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;

@RestController
public class HelloController {

    private ArrayList<String> arrayList;
    private HashMap<Integer, String> hashMap;

    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
        return String.format("Hello %s!", name);
    }

    @GetMapping("/update-array")
    public String updateArrayList(@RequestParam(name = "s") String s) {
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(s);
        return "Value '" + s + "' was added to ArrayList.";
    }

    @GetMapping("/show-array")
    public ArrayList<String> showArrayList() {
        if (arrayList == null) {
            return new ArrayList<>();
        }
        return arrayList;
    }

    @GetMapping("/update-map")
    public String updateHashMap(@RequestParam(name = "s") String s) {
        if (hashMap == null) {
            hashMap = new HashMap<>();
        }
        int key = hashMap.size();
        hashMap.put(key, s);
        return "Value '" + s + "' was added to HashMap with key " + key + ".";
    }

    @GetMapping("/show-map")
    public HashMap<Integer, String> showHashMap() {
        if (hashMap == null) {
            return new HashMap<>();
        }
        return hashMap;
    }

    @GetMapping("/show-all-lenght")
    public String showAllLenght() {
        int arrayListSize = (arrayList == null) ? 0 : arrayList.size();
        int hashMapSize = (hashMap == null) ? 0 : hashMap.size();
        return String.format("Elements in ArrayList: %d, Elements in HashMap: %d", arrayListSize, hashMapSize);
    }
}