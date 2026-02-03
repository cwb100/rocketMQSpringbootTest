package org.bilu.springbootmqrocket.config;

import jakarta.annotation.Resource;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

@Component
public class DelayProducer {

    @Resource
    private RocketMQTemplate rocketMQTemplate;


    //延时消息很简单，直接加上时间就可以
    public void sendDelayTimeMillis(String msg){
        rocketMQTemplate.syncSendDelayTimeMills("springbootTest", msg, 5000);
    }


    //针对演示消息，传递参数都需要是Message<T>
    public void sendDelayLevel(String msg){
        rocketMQTemplate.syncSend("springbootTest", MessageBuilder.withPayload(msg).build(), 3000, 3);
    }

}
