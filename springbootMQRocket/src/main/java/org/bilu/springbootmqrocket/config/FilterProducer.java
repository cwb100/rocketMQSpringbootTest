package org.bilu.springbootmqrocket.config;

import jakarta.annotation.Resource;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Objects;

@Component
public class FilterProducer {


    @Resource
    private RocketMQTemplate rocketMQTemplate;

    public void sendTag(String topic, String tag, String msg){
        rocketMQTemplate.convertAndSend(topic + ":" + tag, msg);
    }

    //发送属性消息，事实上，应该是可以带入很多个键值对，通过数组来做
    public void sendProperty(String topic, String tag, Map.Entry<String, Object> property, String msg){
        Message<String> message = MessageBuilder.withPayload(msg)
                .setHeader(property.getKey(), property.getValue())
                .build();
        rocketMQTemplate.send(topic+ ":" + tag, message);
    }

}
