package org.bilu.springbootmqrocket.controller;

import org.bilu.springbootmqrocket.config.*;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;


//每一条消息都会分发给每一个消费组；
@RestController
public class MQTestController {

    private static final String TOPIC = "springbootTest";

    @Autowired
    private ExtNormalProducer extNormalProducer;

    @Autowired
    private NormalProducer normalProducer;

    @Autowired
    private FilterProducer filterProducer;

    @Autowired
    private OrderlyProducer orderlyProducer;

    @Autowired
    private DelayProducer delayProducer;

    @Autowired
    private BatchProducer batchProducer;

    @Autowired
    private TransactionProducer transactionProducer;

    @RequestMapping("/sendNormal")
    public String send(@RequestParam("message") String message) {
        normalProducer.send(TOPIC, message);
        extNormalProducer.send(TOPIC, message);
        return "success";
    }

    @RequestMapping("/sendAsyncNormal")
    public String sendAsync(@RequestParam("message") String message) {
        normalProducer.sendAsync(TOPIC, message);
        return "success";
    }

    @RequestMapping("/sendSyncNormal")
    public String sendSync(@RequestParam("message") String message) {
        normalProducer.sendSync(TOPIC, message);
        return "success";
    }

    //事实上，这个不用写也行，因为对于广播模式的consumer来说，所有的消息broker都会发送一遍
    //同时，broker也会给集群模式的consumer发送一遍，但是只被集群中的一个消费者执行一次
    @RequestMapping("/sendBroadcast")
    public String sendBroadcast(@RequestParam("message") String message) {
        normalProducer.send(TOPIC, message);
        return "success";
    }

    @RequestMapping("/sendFilterTag")
    public String sendFilterTag(@RequestParam("message") String message) {
        filterProducer.sendTag(TOPIC, "tag1", message);
        filterProducer.sendTag(TOPIC, "tag2", message);
        filterProducer.sendTag(TOPIC, "tag3", message);
        return "success";
    }

    @RequestMapping("/sendFilterProperty")
    public String sendFilterProperty(@RequestParam("message") String message) {
        filterProducer.sendProperty(TOPIC, "tag1", Map.entry("a", 3), message);
        filterProducer.sendProperty(TOPIC, "tag2", Map.entry("a", 4), message);
        filterProducer.sendProperty(TOPIC, "tag1", Map.entry("a", 4), message);
        return "success";
    }

    @RequestMapping("/sendOrderly")
    public String sendOrderly(@RequestParam("message") String message) {
        orderlyProducer.send(message);
        return "success";
    }

    @RequestMapping("/sendDelay")
    public String sendDelay(@RequestParam("message") String message) {
        delayProducer.sendDelayTimeMillis(message);
        delayProducer.sendDelayLevel(message);
        return "success";
    }

    @RequestMapping("/sendBatch")
    public String sendBatch(@RequestParam("message") String message) {
        batchProducer.sendBatch(TOPIC, message);
        return "success";
    }

    @RequestMapping("/sendTransaction")
    public String sendTransaction(@RequestParam("message") String message) {
        transactionProducer.send(message);
        return "success";
    }

}
