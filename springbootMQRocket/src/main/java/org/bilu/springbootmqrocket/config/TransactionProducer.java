package org.bilu.springbootmqrocket.config;

import jakarta.annotation.Resource;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

@Component
public class TransactionProducer {

    @Resource
    private RocketMQTemplate rocketMQTemplate;

    //事务消息，发送多个不同的tag用来表现事务消息返回不同结果的情况
    public void send(String msg){
        String[] TAGS = {"tag1", "tag2", "tag3"};
        for(int i = 0; i < 3;i ++){
            rocketMQTemplate.sendMessageInTransaction("springbootTest:" + TAGS[i % 3],
                    MessageBuilder.withPayload(msg + TAGS[i % 3]).build(), null);
        }
    }

}
